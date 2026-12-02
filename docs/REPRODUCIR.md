# Cómo compilar, validar y reproducir los experimentos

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
[`VALIDACION.md`](VALIDACION.md).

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
