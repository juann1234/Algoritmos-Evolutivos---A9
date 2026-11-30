package ae.plantel;

import ae.plantel.Modelo.Instancia;
import ae.plantel.Modelo.JugadorBase;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

/**
 * Exporta las instancias sintéticas (configuración y evaluación) a CSV, con el
 * mismo formato que las reales, y verifica que el archivo reproduce la
 * instancia generada.
 *
 * [Informe §IV-A instancias de configuración y de evaluación]
 *
 * Las instancias sintéticas se generan de forma determinista a partir de una
 * semilla ({@link GeneradorInstancias}); los CSV no las reemplazan, son la copia
 * en archivo que pide la entrega. La verificación carga cada CSV con
 * {@link InstanciasReales#cargar(Path)}, evalúa el statu quo y un plan al azar
 * con las mismas semillas sobre la instancia generada y sobre la leída, y exige
 * el mismo fitness bit a bit.
 *
 * Solo se exportan instancias de 25 propios: el lector asume los mínimos por
 * puesto, el cupo y el límite de cedidos de un plantel completo, que son los
 * que usa el generador en ese caso (las micro-instancias escalan los mínimos y
 * se generan en {@code GapMicroInstancias}).
 *
 * Uso:  java -cp out ae.plantel.ExportarInstancias [carpeta]   (por defecto instancias/sinteticas)
 */
public final class ExportarInstancias {

    private ExportarInstancias() {
    }

    public static void main(String[] args) throws IOException {
        Path carpeta = Path.of(args.length > 0 ? args[0] : "instancias/sinteticas");
        Files.createDirectories(carpeta);
        List<Instancia> todas = new ArrayList<>(GeneradorInstancias.configuracion());
        todas.addAll(GeneradorInstancias.evaluacion());
        Parametros p = new Parametros();
        boolean ok = true;
        for (Instancia inst : todas) {
            Path ruta = carpeta.resolve(inst.nombre + ".csv");
            Files.writeString(ruta, csv(inst), StandardCharsets.UTF_8);
            Instancia leida = InstanciasReales.cargar(ruta);
            boolean igual = mismoFitness(inst, leida, Cromosoma.statuQuo(inst), Cromosoma.statuQuo(leida), p);
            for (long s = 1; s <= 3; s++) {
                igual &= mismoFitness(inst, leida,
                        Cromosoma.aleatorio(inst, new Aleatorio(s)),
                        Cromosoma.aleatorio(leida, new Aleatorio(s)), p);
            }
            ok &= igual;
            System.out.printf("%-14s %3d jugadores -> %s  %s%n", inst.nombre, inst.jugadores.size(),
                    ruta, igual ? "OK (mismo fitness)" : "DIFIERE");
        }
        if (!ok) {
            System.exit(1);
        }
    }

    private static boolean mismoFitness(Instancia a, Instancia b, Cromosoma xa, Cromosoma xb, Parametros p) {
        double fa = Evaluador.evaluar(a, xa, 20, 777_000L, p).valor;
        double fb = Evaluador.evaluar(b, xb, 20, 777_000L, p).valor;
        return Double.compare(fa, fb) == 0;
    }

    /** CSV con la cabecera de metadatos que lee {@link InstanciasReales}. */
    static String csv(Instancia inst) {
        StringBuilder sb = new StringBuilder();
        sb.append("# nombre=").append(inst.nombre).append('\n');
        sb.append("# fuente=sintética, GeneradorInstancias (determinista por semilla)\n");
        sb.append("# presupuesto=").append(inst.presupuestoInicial).append('\n');
        sb.append("# tope_masa_salarial=").append(inst.topeMasaSalarial).append('\n');
        sb.append("# cupo_fichas=").append(inst.cupoFichas).append('\n');
        sb.append("id,nombre,puesto,pertenencia,edad,theta,potencial,anios_contrato,salario,clausula,"
                + "historial_lesiones,club_origen\n");
        for (JugadorBase j : inst.jugadores) {
            sb.append(j.id()).append(',')
                    .append(j.nombre()).append(',')
                    .append(j.puesto()).append(',')
                    .append(j.pertenencia()).append(',')
                    .append(j.edad()).append(',')
                    .append(j.thetaInicial()).append(',')
                    .append(j.potencial()).append(',')
                    .append(j.contrato().aniosRestantes()).append(',')
                    .append(j.contrato().salario()).append(',')
                    .append(j.contrato().clausula()).append(',')
                    .append(j.historialLesiones()).append(',')
                    .append('\n');
        }
        return sb.toString();
    }
}
