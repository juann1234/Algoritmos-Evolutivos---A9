# Planificación plurianual de un plantel de fútbol con Algoritmos Evolutivos

Proyecto final del curso **Algoritmos Evolutivos** (Facultad de Ingeniería,
UdelaR, 2026).
Integrantes: Juan Ignacio Apolo y Alen Cukier.

- Informe final: [`informe/Informe_Final_AE_Plantel.pdf`](informe/Informe_Final_AE_Plantel.pdf)
- Propuesta inicial: [`docs/Informe_Inicial_v2.pdf`](docs/Informe_Inicial_v2.pdf)

## El problema

Dado el plantel actual de un club, un mercado de candidatos, un presupuesto de
traspasos y un tope salarial, se busca un plan para **3 temporadas (6 ventanas
de pases)**. Para cada jugador el plan elige una acción en el horizonte:

- **propios:** mantener, renovar, vender, ceder a préstamo o liberar;
- **mercado:** ignorar, comprar o incorporar a préstamo.

Cada gen es la tupla `(acción, ventana, duración, multiplicador salarial,
cláusula, prioridad de minutos µ)`, con codificación mixta entera y real.

El fitness no tiene fórmula cerrada: se obtiene simulando las tres temporadas
N veces, con evolución del nivel de cada jugador según su edad y sus minutos,
lesiones, negociaciones que pueden fracasar y clubes rivales que ofertan,
ejecutan cláusulas y fichan del mismo mercado. Esa es la justificación central
del AE, junto con la epistasis entre genes y el tamaño del espacio de búsqueda.

El simulador se calibró con datos reales (FIFA y Transfermarkt) y se evaluó
sobre el plantel del FC Barcelona 2020-2023, comparando el plan del AE con el
que el club efectivamente ejecutó.

## Contenido del repositorio

```
src/ae/plantel/          simulador, representación, operadores, AE de referencia,
                         referencias (greedy, óptimo exacto), estadística y experimentos
src/ae/plantel/jmetal/   el problema sobre jMetal 5.10: AE generacional, NSGA-II,
                         modelo de islas, métricas multiobjetivo y experimentos finales
instancias/              instancias reales del Barcelona (chica/media/grande) y plan real
instancias/sinteticas/   instancias sintéticas de configuración y evaluación en CSV
herramientas/            calibración con datos reales, armado de instancias, gráficos,
                         recálculo de tests con scipy y scripts para ClusterUY
resultados/              salidas y datos crudos de los experimentos
informe/                 informe final (PDF y fuente LaTeX)
docs/                    decisiones, validación, resultados, tablero y bitácora
```

## Instancias

| instancia | propios + candidatos | uso |
|---|---|---|
| `conf-joven`, `conf-veterano` | 25 + 30 | configuración paramétrica y elección de operadores y variantes |
| `eval-chica`, `eval-media`, `eval-grande` | 25 + 50 / 150 / 400 | evaluación (sintéticas) |
| `barcelona-2020-chica`, `-media`, `-grande` | 25 + 50 / 150 / 400 | evaluación sobre el caso real, con el plan real del club como referencia |
| micro-instancias | 3 + 2 | GAP contra el óptimo exacto por enumeración (`GapMicroInstancias`) |

Las sintéticas se generan de forma determinista por semilla
(`GeneradorInstancias`); `instancias/sinteticas/` tiene la copia en CSV, con el
mismo formato que las reales (`ExportarInstancias` la regenera y verifica que
da el mismo fitness).

## Cómo compilar

Requiere Java 21. La dependencia es jMetal 5.10 (`jmetal-core` y
`jmetal-algorithm`, con sus dependencias de Apache Commons), declarada en
`pom.xml`.

```bash
./compilar.sh                  # compila en out/ (usa Maven si está; si no, los .jar de lib/)
./validar.sh                   # compila y corre las validaciones (unos 4 minutos)
CP="$(cat out/classpath.txt)"  # classpath para correr cualquier programa
```

Sin Maven, alcanza con poner en `lib/` los `.jar` de jMetal 5.10 y sus
dependencias, o definir `JMETAL_CP`. Ni `lib/` ni `out/` se versionan: la
consigna pide no incluir binarios ni el código del framework.

## Validación

`./validar.sh` corre, en orden: tests estadísticos contra valores de scipy,
regresión contra los agujeros del simulador ya corregidos, decodificador y
fitness, AE contra statu quo y búsqueda aleatoria, greedy, óptimo exacto en una
micro-instancia, identidad de la formulación multiobjetivo, equivalencia del AE
sobre jMetal con el AE de referencia, operadores y lectura de las instancias en
CSV. El simulador es determinista dada la semilla, así que cada paso imprime el
valor esperado y tiene que coincidir exactamente. El detalle está en
[`docs/VALIDACION.md`](docs/VALIDACION.md).

## Reproducir los experimentos

En los comandos, `java -cp out` se lee como `java -cp "$CP"`. Los programas
leen las instancias de `instancias/`, así que se corren desde la raíz.

| comando | experimento |
|---|---|
| `java -cp out ae.plantel.Experimentos 24000 10 2` | configuración paramétrica: diseño factorial 3×3×3 (pc, pm, población) |
| `java -cp out ae.plantel.jmetal.CompararOperadores 20 8000` | torneo vs proporcional con escalado; uniforme vs bloques |
| `java -cp out ae.plantel.CompararVariantes correr <inst> <variante> <desde> <hasta> <evals>` | variantes del modelo evolutivo: `base`, `gap50`, `estacionario`, `sharing`, `chc`, `memetico`, `n10`, `ncreciente` |
| `java -cp out ae.plantel.CompararVariantes analizar <inst> <evals> [referencia]` | análisis de las variantes (Wilcoxon pareado + Holm) |
| `java -cp out ae.plantel.jmetal.EstudioReplicas demo 10` | número de réplicas N a igual costo en simulaciones |
| `java -cp out ae.plantel.jmetal.GapMicroInstancias 30` | GAP contra el óptimo exacto |
| `java -cp out ae.plantel.jmetal.CompararReferencias 24000 10 eval-chica eval-media eval-grande` | AE vs aleatoria, greedy y statu quo (sintéticas) |
| `java -cp out ae.plantel.jmetal.CompararReferencias 120000 30 barcelona-2020-chica barcelona-2020-media barcelona-2020-grande` | protocolo final sobre el caso real, con el plan real como referencia |
| `java -cp out ae.plantel.jmetal.ExperimentoMO 24000 30 barcelona-2020-chica` | NSGA-II vs agregación con barrido de β |
| `java -cp out ae.plantel.SensibilidadPatrimonio <variante> 12000 6` | sensibilidad del patrimonio a los supuestos no identificables (D-J7) |
| `java -cp out ae.plantel.jmetal.ExperimentoIslas 20 24000 4` | modelo de islas: determinismo, speedup y calidad |
| `python3 herramientas/graficos.py` | figuras del informe a partir de `resultados/` |

Cada evaluación con N = 10 cuesta entre 0,5 y 2,5 ms según el tamaño del
mercado; una corrida de 120.000 evaluaciones tarda entre uno y cinco minutos
en un núcleo.
`herramientas/clusteruy.sh` tiene los mismos experimentos como trabajos de
SLURM, para correrlos en ClusterUY.

## Resultados principales

El detalle, con todas las tablas y tests, está en el informe y en
[`docs/RESULTADOS.md`](docs/RESULTADOS.md). Todo fitness se revalúa con N = 200
sobre escenarios que la búsqueda nunca usa.

- **Caso real (Barcelona 2020-2023, protocolo final, 30 corridas):** el AE
  supera al plan real del club en un 8,1 a 8,8% según el tamaño del mercado y
  lo domina en rendimiento deportivo y en costo en las 30 corridas de cada
  instancia (Friedman p < 1e-23, Holm p ≈ 7e-9 contra cada referencia).
- **Instancias sintéticas:** el AE supera al greedy (+6,7 a +13,5%) y al statu
  quo (+10,6 a +21,1%) en las tres instancias de evaluación; la ventaja sobre
  el statu quo crece con el tamaño del mercado.
- **Óptimo exacto:** en las micro-instancias el AE alcanza el óptimo en las 30
  corridas con 8.000 evaluaciones.
- **Multiobjetivo (30 corridas):** NSGA-II da un frente mejor que la agregación
  con barrido de β (hipervolumen relativo 0,89 vs 0,62) y el plan real queda
  dominado por el frente en todas las corridas.

## Datos reales

Las instancias reales y el plan real del club ya están en `instancias/`. Para
regenerarlas o recalibrar el simulador hacen falta dos datasets de Kaggle que
no se versionan por tamaño y licencia:

- *EA Sports FC 24 Complete Player Dataset* (Stefano Leone): `male_players.csv`.
- *Football Data from Transfermarkt* (davidcariboo): `players.csv`,
  `transfers.csv`, `appearances.csv`, `competitions.csv`.

```bash
python3 herramientas/calibrar.py <carpeta_con_los_csv>           # parámetros calibrados
python3 herramientas/preparar_instancias.py <carpeta> instancias   # instancias y plan real
```

Con las instancias reales se usa `Parametros.calibrados()`; con las
sintéticas, los parámetros por defecto (ver DECISIONES D-J2 a D-J6).

## Decisiones de modelado

Casi todas surgieron porque el AE encontró y explotó un agujero del simulador;
cada una tiene su prueba de regresión en `ValidarAgujeros`. Las más
importantes:

1. El crecimiento del nivel depende de los minutos; el declive, no (si no,
   conviene guardar veteranos en el banco para congelarles el nivel).
2. Cada temporada tiene dos mitades con una ventana antes de cada una, así las
   seis ventanas caen dentro del horizonte.
3. Los salarios se pagan de la caja en cada media temporada.
4. Renovar cuesta: salario del nivel actual, incremento mínimo y prima de firma.
5. El patrimonio final es neto del sobrecosto de cada contrato.
6. Los clubes rivales ofertan, ejecutan cláusulas y fichan del mismo mercado,
   así que la cláusula es una decisión real.
7. La fuerza del equipo usa el once y los siete siguientes, no la media del
   plantel.

La lista completa, con alternativas y justificación, está en
[`docs/DECISIONES.md`](docs/DECISIONES.md).

## Documentación

| documento | contenido |
|---|---|
| [`REFERENCIAS.md`](REFERENCIAS.md) | qué sección del informe está implementada en qué archivo |
| [`docs/DECISIONES.md`](docs/DECISIONES.md) | decisiones de modelado, metodología e implementación |
| [`docs/VALIDACION.md`](docs/VALIDACION.md) | qué se verificó y con qué resultado |
| [`docs/RESULTADOS.md`](docs/RESULTADOS.md) | resultados de todos los experimentos |
| [`docs/PENDIENTES.md`](docs/PENDIENTES.md) | tablero de tareas y bitácora |
| [`docs/CONVENCIONES.md`](docs/CONVENCIONES.md) | convenciones de trabajo del equipo |
