# Pendientes, responsables y bitácora

Tablero compartido entre Juan y Alen. **Al empezar una
sesión**, mirá qué está "en curso" y quién lo tiene, para no pisarse. **Al
terminarla**, actualizá el estado y agregá una entrada a la bitácora.

Estados: ⬜ pendiente · 🟨 en curso · ✅ hecho · ⛔ bloqueado · — descartado

---

## Tablero

| id | tarea | informe | responsable | estado | notas |
|---|---|---|---|---|---|
| P01 | Validación del trabajo previo | — | Alen | ✅ | `docs/VALIDACION.md` |
| P02 | Documentación de coordinación (convenciones, REFERENCIAS, DECISIONES, este archivo) | — | Alen | ✅ | |
| P03 | Shapiro-Wilk, Mann-Whitney, Holm, Wilcoxon exacto, validados contra scipy | §IV-A, §IV-B | Alen | ✅ | D-A5; 32 chequeos en `ValidarEstadistica` |
| P04 | Adaptador jMetal + AE generacional sobre jMetal + equivalencia con el AE propio | §III | Alen | ✅ | D-A1, D-A2, D-A12; `jmetal/AGPlantel`, `jmetal/ValidarEquivalenciaJMetal` |
| P05 | NSGA-II con jMetal (f₁ utilidad deportiva, f₂ costo neto) | §III-C | Alen | ✅ | D-A6, D-A10; `jmetal/NSGAIIPlantel`, validado en `jmetal/ValidarMO` |
| P06 | Métricas multiobjetivo: hipervolumen relativo, spread, GD; frente de referencia por unión de ≥ 30 corridas; estadística por métrica | §IV-C, Tema 12 | Alen | ✅ | `jmetal/IndicadoresMO`, `jmetal/ExperimentoMO` (vs agregación, D-A9); 30 corridas en barcelona-2020-chica (P23) |
| P07 | Comparación AE vs referencias en las 3 instancias de evaluación, ≥ 30 corridas, % de mejora, tests (Shapiro → t / Mann-Whitney; Friedman + Holm), GAP | §IV-B | Alen | ✅ | `jmetal/CompararReferencias`; corridas finales en P23 |
| P08 | Robustez del plan final con validación de 10.000 simulaciones | §IV-C | Alen | ✅ | `CompararReferencias.robustez` |
| P09 | Límite de tiempo de reloj como segundo criterio de parada | §III-C | Alen | ✅ | `Config.segundosMax`, apagado por defecto (D-A11) |
| P10 | Selección proporcional con escalado (a comparar contra torneo) | §III-C | Alen | ✅ | peor que torneo (−1,93, p Holm 0,0014) |
| P11 | Cruzamiento por bloques posicionales (a comparar contra uniforme) | §III-C | Alen | ✅ | en eval-chica sin diferencia (−0,58, p 0,076); en las dos de configuración **peor** (p Holm ≤ 0,0001), ver D-A16 |
| P12 | Escalado de fitness | §III-C | Alen | ✅ | `Operadores.escalar` |
| P13 | Modelo de islas con migración en anillo + speedup al variar recursos | §III-C, §IV-C | Alen | ✅ | `jmetal/IslasPlantel`, `jmetal/ExperimentoIslas`; speedup medido con 1 y 2 hilos (no se midió con más núcleos) |
| P14 | Estudio del número de réplicas N (menor N que mantiene estable el ordenamiento) | §IV-A | Alen | ✅ | `jmetal/EstudioReplicas`, D-A13 |
| P15 | Evaluaciones hasta alcanzar percentiles de la mejor solución | §IV-C | Alen | ✅ | `CompararReferencias.evaluacionesHasta` |
| P16 | Micro-instancias más difíciles (statu quo a > 5% del óptimo) | §IV-B(2) | Alen | ✅ | `jmetal/GapMicroInstancias`: óptimo en 30/30 con ≥ 8.000 evaluaciones (D-A15) |
| P17 | Datos reales: cargar SoFIFA/Transfermarkt al esquema `JugadorBase`, recalibrar valor, salario y rivales | §IV-A | Juan | ✅ | `herramientas/calibrar.py`, `Parametros.calibrados()`, instancias `barcelona-2020-*` (D-J2 a D-J6). Rivales y lesiones siguen siendo supuestos |
| P18 | Reconstruir el **plan real del club** como individuo y evaluarlo | §IV-B(1) | Juan | ✅ | `instancias/plan_real_barcelona.csv`, `EvaluarCasoReal`. Preliminar: el AE le gana +6 a +8% y lo domina en puntos y patrimonio |
| P19 | Configuración paramétrica: diseño factorial 3×3×3 (pc, pm, población) | §IV-A | Alen | ✅ | `Experimentos 24000 10 2`, reducido respecto de las 30 corridas de la propuesta (D-A19); `resultados/factorial_configuracion.txt` |
| P20 | Verificar `mvn package` en una máquina con Maven Central | — | Juan | ✅ | `compilar.sh` con Maven 3.9.11 contra Maven Central en la estación del laboratorio de FING: jMetal bajado a `lib/` y 51 clases compiladas (con OpenJDK 25) |
| P21 | Informe final (IEEE, doble columna) | todo | ambos | ✅ | `informe/` (borrador y casos reales: Juan; revisión, configuración paramétrica, validación, instancias y corridas sintéticas y multiobjetivo de 30: Alen) |
| P22 | Zip de entrega: fuentes + instancias, sin binarios ni framework | consigna | ambos | ✅ | `herramientas/armar_entrega.sh` (git archive, verifica que no haya binarios) |
| P23 | Corridas finales: `CompararReferencias 120000 30` en las 3 reales, sintéticas y `ExperimentoMO` | §IV-B, §IV-C | Juan / Alen | ✅ | reales en una estación del laboratorio de FING; sintéticas (24.000 × 10) y multiobjetivo (24.000 × 30) en la máquina de Alen. No hizo falta ClusterUY |
| P24 | Pasar `Experimentos` (factorial) a `AGPlantel` | §IV-A | Alen | ✅ | |
| P25 | Repetir la comparación de variantes (gap, sharing, CHC, memético) sobre las instancias de configuración | §IV-A, Tema 12 | Juan | ✅ | la base se sostiene; sharing y memético neutros, el resto peor. `resultados/variantes_configuracion.txt`, RESULTADOS §6 |
| P26 | Revisar y aprobar la decisión de N = 10 (D-A13) | §IV-A | Juan | ✅ | aprobada el 23/11, verificada con el AE original (+5,56 y +3,15, p Holm 0,0117) |
| P28 | N creciente prometido por el informe (§III-B) | §III-B, §IV-A | Juan | ✅ | implementado y evaluado: empata con N = 10 fijo, que se mantiene (D-J1) |
| P29 | Protocolo final sobre instancias reales: `Parametros.calibrados()` + `barcelona-2020-{chica,media,grande}`, incluido el plan real como referencia, en `CompararReferencias` y `ExperimentoMO` | §IV-B, §IV-C | Alen | ✅ | D-A17, D-A18; preliminar en RESULTADOS §10. Corridas completas: `clusteruy.sh referencias-reales` y `mo-real-*` (P23) |
| P31 | Revisar la magnitud de f₂ en las reales (dispersión de −369 a +4 M entre semillas) | §I-C, §IV-B | Juan (modelo) | ✅ | D-J7: puntos robustos (+10,5 a +11,6 bajo 4 supuestos); la renovación no es la causa; el nivel depende del supuesto no identificable de los minutos y la dispersión es estructural. Patrimonio: reportarlo con el frente de NSGA-II. `resultados/p31_sensibilidad_patrimonio.txt` |
| P30 | Instancias de configuración también reales (otros clubes con el mismo script) | §IV-A, Tema 12 | — | — | opcional, no se hizo; queda como trabajo futuro |
| P27 | Probar `herramientas/clusteruy.sh` en ClusterUY | — | Juan | — | no se usó: las corridas entraron en las dos máquinas (P23). Los scripts quedan por si se quiere repetir a mayor escala |

## Correcciones para el informe final (acumuladas)

Lo que el código hace distinto del informe inicial y hay que escribir en el
final. Agregar acá cada vez que aparezca una.

1. Implementación en **Java 21 con jMetal 5.10**, no Python/DEAP (D-A1).
2. Normalidad: **Shapiro-Wilk** (se mantiene lo prometido, D-A5); post-hoc **Holm**.
3. El **N creciente** se implementó y se evaluó: empata con N = 10 fijo, así que se usa N = 10 fijo más la **selección final en dos etapas** (D-J1, M3).
4. Cruzamiento de los reales: **aritmético** (antes BLX-α, que no está en el temario).
5. Inicialización: statu quo + perturbaciones, **sin sembrar soluciones golosas** (D-A3).
6. Reparación: se usa el **proxy nivel/salario** del aporte marginal (el exacto exige simular).
7. Ec. (1): el **potencial** es un techo del crecimiento.
8. Lesiones: covariables centradas/normalizadas, probabilidad anual repartida en dos mitades, días de baja Gamma(2, 25).
9. Patrimonio final **neto** (D5) y todas las decisiones de modelado D1–D11.
10. Escenarios comunes y selección final en dos etapas: declararlas como metodología para fitness ruidoso (Tema 5 + Jin & Branke [3]).
11. Con el plantel lleno, toda incorporación exige una salida (refuerza la epistasis de §II-A).
12. **N = 10 réplicas y 120.000 evaluaciones** en los experimentos finales (mismo costo en simulaciones que 40.000 con N = 30), por el estudio de N (D-A13).
13. GAP con la fórmula del Tema 12, [f(VT) − f(AE)] / f(AE), y el AE optimizando sobre los mismos escenarios fijos que la enumeración (D-A15). Micro-instancias de **5 jugadores** como dice el informe (Juan usaba 6).
14. Selección proporcional con escalado: peor que el torneo. Bloques posicionales: sin diferencia en eval-chica pero **peor** en las dos instancias de configuración, que son las que deciden (D-A16). Se queda torneo + uniforme.
15. Variantes del modelo evolutivo: decididas sobre las instancias de configuración (P25). Sharing y memético **no aportan** (neutros); gap, estado estacionario y CHC son peores.
16. Comparación multiobjetivo contra agregación con barrido de β (D-A9), que el informe inicial no especificaba; el barrido es relativo al β del modelo (D-A17).
17. **Datos reales y calibración** (D-J2): salario, valor y evolución del nivel calibrados con FIFA y Transfermarkt; factor contractual validado con traspasos reales.
18. **El efecto de los minutos no es identificable** con datos observacionales (simultaneidad, D-J3): se declara como supuesto.
19. **Instancias reales y plan real del Barcelona 2020-2023** (D-J4), con sus limitaciones (canteranos, una acción por jugador, precios del modelo).
20. **Correcciones del modelo de mercado** que aparecieron al evaluar el plan real (D-J5), y **β = 0,01** para la escala real (D-J6).
21. Sobre las instancias reales, el greedy usa los parámetros calibrados y el plan real entra como referencia en todos los tests (D-A18). Reportar la dominancia en f₁ y f₂, y el frente de Pareto, además del % de mejora.
22. **Patrimonio del AE mono-objetivo** (D-J7): la conclusión va en puntos, robusta bajo cuatro supuestos; el patrimonio se reporta con el frente de NSGA-II y la tabla de sensibilidad, no como un número único.

---

## Bitácora

### 13/12/2026 · Alen · informe ampliado a 6 páginas

- Introducción: el párrafo de organización del documento pasa a la forma
  clásica. Resumen: "FIFA 21" pasa a "videojuego FIFA", para no confundirlo
  con la federación.
- Contenido nuevo, todo con datos que ya estaban en `resultados/`: tabla de
  campos del gen, pseudocódigo del AE (Algoritmo 1) con la selección final en
  dos etapas, tabla de operadores y modelos de evolución, plan del AE contra el
  plan real, convergencia y sensibilidad del patrimonio, y un párrafo de
  limitaciones en las conclusiones.
- Corrección: la lista de los cinco operadores de mutación no coincidía con el
  código (falta el intercambio con otro jugador del mismo puesto); y el gap
  generacional es peor solo en conf-veterano (en conf-joven, Holm p = 0,059).
- `informe/README.md` con la nueva numeración de tablas.
- Juan: en las limitaciones, una frase sobre el mercado de la instancia real
  (incluye los fichajes que el club efectivamente hizo). Sigue en 6 páginas.

### 01/12/2026 · Juan y Alen · datos crudos, plataforma y cierre de P20

- **Datos crudos del protocolo final real** (Juan, PR #10):
  `resultados/comparacion_barcelona-2020-{chica,media,grande}.{txt,csv}`,
  sacados de las corridas originales. Los `.csv` tienen 30 semillas por
  técnica y las medias coinciden con los `.txt` y con la Tabla IV.
- **Plataforma**: el protocolo final real se corrió en una estación de trabajo
  del laboratorio de FING (pcunix, i3-4170, Fedora 43, OpenJDK 25), no en una
  computadora personal. Corregido en el informe, en RESULTADOS y en este
  tablero.
- **P20 cerrado**: `compilar.sh` con Maven 3.9.11 contra Maven Central bajó
  jMetal a `lib/` y compiló todas las clases (con OpenJDK 25).
- **Reescritura de `main`**: se corrigieron los mensajes de los 3 commits del
  PR #10 y se subió `main` con `push --force`; el contenido de los archivos no
  cambió. Para actualizar una copia: `git fetch origin && git checkout main &&
  git reset --hard origin/main` (no `git pull`).
- **README**: Juan lo recortó a la introducción y el problema. Las secciones de
  compilación, validación, reproducción de experimentos y datos reales pasaron
  a `docs/REPRODUCIR.md` (Alen), y se actualizaron las referencias que
  apuntaban al README (`validar.sh`, `.gitignore`, `calibrar.py`,
  `recalcular_variantes.py`, `docs/CONVENCIONES.md`).
- **Informe** (Alen): la Tabla IV suma desvío y mejor del AE, ahora que están
  los datos por semilla; las figuras dicen "Figura"; se sacó la nota al pie
  con la URL, que ya está en la cabecera. Sigue en 5 páginas.
- `./validar.sh` sobre el `main` nuevo: los 11 pasos OK, valores de referencia
  sin cambios. Zip de entrega regenerado con `herramientas/armar_entrega.sh`.

### 30/11/2026 · Alen · cierre: integración, configuración paramétrica y revisión del informe

- Integré a `main` las ramas de Juan que habían quedado afuera: P31
  (`SensibilidadPatrimonio`, D-J7) y los scripts de ClusterUY (P27). Saqué un
  `.pyc` que venía en la rama y agregué `__pycache__/` al `.gitignore`.
- **Configuración paramétrica (P19)**: corrí el factorial 3×3×3 sobre las dos
  instancias de configuración con 24.000 evaluaciones y 10 corridas (D-A19).
  Resultado en `resultados/factorial_configuracion.txt` y en el informe.
- **eval-grande** (faltaba en la tabla de sintéticas): `CompararReferencias
  24000 10 eval-grande`, `resultados/comparacion_eval-grande.*`.
- **Multiobjetivo con 30 corridas** en barcelona-2020-chica (el informe decía
  30 pero los números eran de las 10 preliminares):
  `resultados/mo_barcelona-2020-chica.*`; la figura del frente se regeneró
  con esta corrida.
- **Instancias sintéticas en CSV** (la consigna pide entregar los archivos de
  las instancias): `ExportarInstancias` las escribe en `instancias/sinteticas/`
  y verifica que dan el mismo fitness que las generadas (paso 11 de
  `validar.sh`).
- Informe: ecuación de evolución (el texto citaba la ec. (1), que era la
  función objetivo), tabla de instancias, subsecciones de configuración
  paramétrica y de validación, citas en el texto y bibliografía de los tests
  y los datos, cambio de DEAP a jMetal y de ClusterUY a estaciones de trabajo
  explicado, paralelismo sin la afirmación sobre 4 hilos que no se midió,
  plataforma con las dos máquinas.
- README reescrito como README final; las convenciones del equipo pasaron a
  `docs/CONVENCIONES.md`; `herramientas/armar_entrega.sh` arma el zip.
- **Pendiente de Juan**: subir los datos crudos del protocolo final real
  (`resultados/comparacion_barcelona-2020-{chica,media,grande}.{txt,csv}`), que
  el informe cita y no están en el repo.

Entradas nuevas arriba. Formato: fecha · quién · qué se hizo · cómo se validó · qué sigue.


### 24/11/2026 · Juan · P31: sensibilidad del patrimonio
- `SensibilidadPatrimonio`: cuatro variantes (sensibilidad a los minutos
  fuerte, media y débil, recalibradas con `calibrar.py <carpeta> 300,50`, y
  sin ganancia patrimonial por renovar), 6 semillas cada una.
- Puntos robustos en las 24 corridas; la renovación no causa la dispersión;
  el nivel de f₂ depende del supuesto de los minutos; la dispersión es
  estructural (D-J7). La conclusión del informe se apoya en f₁, como propuso Alen.
- Validación: la variante base reproduce la sonda inicial (280,34 y −199,1).
- Qué sigue: corridas en ClusterUY (Juan) e informe.
### 24/11/2026 · Alen · P29: protocolo final sobre las instancias reales
- Partí de `juan/p17-p18-datos-reales` (sus PRs #2 y #3 siguen abiertos;
  esta rama los contiene). `validar.sh` pasó entero antes de tocar nada.
- `CompararReferencias` y `ExperimentoMO` cargan las reales por nombre y
  usan `Parametros.calibrados()`; el plan real es una referencia más, con
  desglose f₁/f₂ y dominancia (D-A18). El greedy ahora usa los parámetros de
  la instancia (antes tenía fijos los por defecto). Barrido de β relativo al
  β del modelo (D-A17).
- Validación: la identidad de D-A6 sigue siendo exacta con los parámetros
  calibrados y las correcciones D-J5 (1e-13, incluido el plan real); quedó
  en `ValidarMO`. `validar.sh` completo OK, números de referencia sin cambios.
- Preliminar (24.000 evaluaciones, N = 10): AE +7,8 / +6,5 / +6,8% sobre el
  plan real en chica / media / grande y lo domina en f₁ y f₂ en 26 de 26
  corridas; NSGA-II domina al plan real en 10/10 y le gana a la agregación
  en RHV (0,92 vs 0,68). RESULTADOS §10; figura
  `frente_pareto_barcelona-2020-chica.png`.
- Observación para Juan (P31): la magnitud de f₂ en las reales.
- Qué sigue: corridas completas en ClusterUY (P23), informe (P21), zip (P22).

### 23/11/2026 · Juan · P17 y P18: datos reales, calibración y plan real
- Calibración reproducible con FIFA (FC 24 dataset) y Transfermarkt:
  `herramientas/calibrar.py`. Salario, valor y evolución calibrados; factor
  contractual validado con traspasos reales (D-J2). El efecto causal de los
  minutos no es identificable (D-J3).
- Instancias reales `barcelona-2020-{chica,media,grande}` y plan real de 37
  operaciones con justificación: `herramientas/preparar_instancias.py` (D-J4).
- Cuatro correcciones del modelo de mercado detrás de parámetros (D-J5) y
  β = 0,01 para la escala real (D-J6), todo en `Parametros.calibrados()`.
- Validación: con parámetros por defecto el modelo es idéntico (base,
  semilla 1, demo: 233,2831; sondas S2 a S8 iguales).
- Resultado preliminar (24.000 evaluaciones, N = 10, 5 semillas): plan real
  +17,6% sobre el statu quo; AE +8,0 / +6,6 / +6,3% sobre el plan real en
  chica / media / grande, con más puntos en las tres temporadas y más
  patrimonio. `resultados/caso_real_barcelona_preliminar.txt`, RESULTADOS §9.
- Qué sigue: P29 (protocolo final sobre instancias reales, Alen), corridas en
  ClusterUY (Juan), informe.

### 23/11/2026 · Juan · N creciente y aprobación de D-A13
- P26 aprobada: N = 10 con 120.000 evaluaciones como protocolo final.
- P28: N creciente (5 → 30) en el AE original, `Config.replicasMin`/`replicasMax`.
  Validación: con N fijo reproduce exactamente las filas guardadas (233,2831;
  220,8239; 226,0096) y con N creciente usa el 99,3% del presupuesto de
  simulaciones (la última generación no entra entera).
- Resultado: empata con N = 10 fijo (−0,67 y −0,35, sin significancia) y le
  gana a N = 30. Se mantiene N = 10 fijo (D-J1). `resultados/n_creciente.txt`.
- `CompararVariantes analizar` acepta una variante de referencia distinta de la base.
- Qué sigue: datos reales (P17, P18).

### 23/11/2026 · Juan · P25 variantes en configuración y verificación de D-A13
- `CompararVariantes` ahora recibe la instancia (`correr <instancia> ...`,
  `analizar <instancia> <evals>`), guarda un CSV por instancia y expresa el
  presupuesto en evaluaciones equivalentes con N = 30, para comparar
  variantes con otro N a igual total de simulaciones. La forma vieja sigue
  andando sobre demo. Nueva variante `n10`.
- Validación del cambio: la forma vieja reproduce exactamente la fila ya
  guardada (base, semilla 1, demo: 233,2831).
- P25: 7 variantes × 10 semillas × 2 instancias de configuración. Ninguna
  supera a la base; sharing y memético neutros; gap, estacionario y CHC
  peores. Se mantiene el AE generacional con elitismo (D-A16 actualizada).
- P26: verificación independiente de D-A13 con el AE original. N = 10 a
  igual costo: +5,56 en conf-joven y +3,15 en conf-veterano (p Holm 0,0117),
  del mismo orden que con jMetal.
- Corregido el texto de P11 y de la corrección 14: bloques posicionales es
  peor en las instancias de configuración, no "sin diferencia".
- Qué sigue: OK de Juan a P26; datos reales (P17, P18).

### 22/11/2026 · Alen · corridas preliminares y control de sesgo
- Corridas preliminares con el protocolo final reducido (N = 10, 24.000
  evaluaciones, 10 corridas): en eval-chica el AE mejora +6,7% sobre el
  greedy y +10,6% sobre el statu quo; en eval-media +13,5% y +16,6%; todos
  los tests significativos. NSGA-II vs agregación en eval-chica: RHV 0,93
  vs 0,76, GD 0,008 vs 0,041 (p < 0,0001). Salidas `resultados/*_preliminar.*`.
- `demo` = `eval-chica` (D-A16): los estudios de N y de operadores se
  repitieron sobre conf-joven y conf-veterano y las decisiones se sostienen.
- `herramientas/graficos.py` → `docs/figuras/` (frente de Pareto, GAP vs
  presupuesto, estudio de N). `herramientas/clusteruy.sh` para las corridas
  completas (sin probar). `docs/RESULTADOS.md`: todo lo obtenido, listo para
  el informe final.

### 22/11/2026 · Alen · compromisos pendientes del informe
- Selección proporcional con escalado (truncamiento sigma + lineal, ruleta
  con punteros equiespaciados) y cruzamiento por bloques posicionales;
  validados en `ValidarOperadores`. Comparados (`CompararOperadores`, 20
  semillas, 8.000 evaluaciones, Wilcoxon pareado + Holm): proporcional
  −1,93 (p Holm 0,0014, peor); bloques −0,58 (p 0,076, sin diferencia).
  Salida en `resultados/operadores_demo.txt`.
- Micro-instancias de 5 jugadores con el statu quo lejos del óptimo
  (semillas 55, 56, 57): `GapMicroInstancias`. Se detectó y corrigió un sesgo
  en cómo se medía el GAP (D-A15). Con 8.000 evaluaciones el AE encuentra el
  óptimo exacto en 30/30 en las tres. Salida en `resultados/gap_micro.txt`.
- Estudio del número de réplicas (`EstudioReplicas`, D-A13): a igual costo
  N = 10 es significativamente mejor que N = 30 → protocolo final N = 10 con
  120.000 evaluaciones (`Config.protocoloFinal()`). Juan: mirá D-A13.
- Modelo de islas con migración en anillo (`IslasPlantel`, D-A14) y su
  experimento (`ExperimentoIslas`): determinismo con 1 y k hilos, speedup y
  calidad contra el AE panmíctico.
- `OptimoExacto` admite semilla/edad/presupuesto e informa el AE sobre jMetal.
- Kendall y Spearman validados contra scipy en `ValidarEstadistica` (34 OK).

### 22/11/2026 · Alen · módulo jMetal (AE, NSGA-II, métricas, comparación)
- Paquete `src/ae/plantel/jmetal/`: `Gen` + `SolucionPlantel` (Solution),
  `ProblemaPlantel` / `ProblemaPlantelMO` (Problem), `OperadoresJMetal`
  (CrossoverOperator, MutationOperator, SelectionOperator con el RNG de la
  corrida, D-A2), `AGPlantel` (AbstractGeneticAlgorithm) y `NSGAIIPlantel`
  (NSGAII de jMetal) con escenarios comunes y reevaluación (D-A10).
- Validación de `AGPlantel` contra el AE de Juan
  (`ValidarEquivalenciaJMetal`, D-A12): misma semilla → misma corrida aun en
  paralelo; mismas evaluaciones (7.934) y generaciones (78); con 50 semillas
  y 8.000 evaluaciones, diferencia de medias −0,13 (IC 95% [−0,61; +0,35]),
  t de Welch p = 0,61, Mann-Whitney p = 0,54. Con 20 semillas Mann-Whitney
  había dado p = 0,044 (t p = 0,095): era azar, lo confirma la de 50.
  Salida completa en `resultados/equivalencia_jmetal_50semillas.txt`. Mismo
  costo por corrida (5,6 s con 4.000 evaluaciones las dos).
- `ValidarMO`: identidad f + ρσ = f₁ − βf₂ + C exacta (error 1e-13) en 30
  planes; HV de jMetal = cálculo 2D a mano; RHV, GD y spread con las
  propiedades esperadas; NSGA-II corto da frente no dominado, reproducible y
  con planes mejores que el statu quo.
- `CompararReferencias` (P07, P08, P15) y `ExperimentoMO` (P06, D-A9):
  probados con corridas chicas. Las corridas completas quedan para
  ClusterUY (P23).
- Límite de tiempo de reloj (P09, D-A11). `Experimentos` usa `AGPlantel` (P24).
- `validar.sh` suma los pasos 8 (ValidarMO) y 9 (equivalencia corta).
  Validado: `./validar.sh` completo, todo OK, números de referencia sin cambios.

### 22/11/2026 · Alen · módulo de estadística
- `Estadistica.java`: Shapiro-Wilk (AS R94 de Royston), t de Welch,
  Mann-Whitney (asintótico con corrección), Holm, Wilcoxon exacto cuando
  no hay empates y n ≤ 50, cuantil normal (AS 241) y Φ de precisión doble.
  Validado: `ValidarEstadistica` pasó de 8 a 32 chequeos contra scipy 1.18.1,
  todos OK.
- `Experimentos` usa Shapiro-Wilk (Lilliefors como control) y Holm;
  `CompararVariantes` usa Holm. Su salida coincide con
  `herramientas/recalcular_variantes.py` (p exacto 0,0020, Holm 0,0098).
- Efecto en números de referencia: solo cambian los p de la comparación de
  variantes (README actualizado). Las conclusiones no cambian.

### 22/11/2026 · Alen · validación y coordinación
- Validé todo lo de Juan (`docs/VALIDACION.md`): `validar.sh` reproduce
  exactamente todos los números; tests recalculados con scipy
  (`herramientas/recalcular_variantes.py`), las conclusiones se sostienen
  y el p exacto de Wilcoxon es menor que el normal; no encontré agujeros
  nuevos; las sondas útiles quedaron como S7–S9 en `ValidarAgujeros`.
- Etiqueté cada clase y los métodos clave con su sección del informe
  (`[Informe §...]`). Solo cambiaron comentarios en el código de Juan.
- Creé las convenciones de trabajo, `REFERENCIAS.md`, `docs/DECISIONES.md`, este archivo,
  `pom.xml` (jMetal 5.10) y `compilar.sh`; `validar.sh` compila con
  `compilar.sh`.
- Sigue: P03 (estadística), P04 (jMetal), P05–P06 (NSGA-II), P07–P08.

### hasta `d697d60` · Juan
Simulador, decodificador, reparación, fitness, AE generacional con variantes,
referencias (statu quo, aleatoria, greedy, óptimo exacto), tests
estadísticos, diseño factorial, comparación de variantes. Detalle en el
README.
