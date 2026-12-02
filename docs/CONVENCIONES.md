# Convenciones de trabajo

El proyecto lo desarrollamos entre dos (Juan Ignacio Apolo y Alen Cukier),
cada uno por su lado y en distintos momentos. Para no depender de lo que se
habló por fuera, todo lo que importa queda escrito en el repositorio.

## Documentos del proyecto

| documento | contenido |
|---|---|
| `README.md` | qué es el proyecto |
| `docs/REPRODUCIR.md` | cómo se compila, se valida y se reproduce cada experimento |
| `REFERENCIAS.md` | qué sección del informe está implementada en qué archivo |
| `docs/DECISIONES.md` | decisiones de modelado, metodología e implementación, con su justificación |
| `docs/VALIDACION.md` | qué se verificó y con qué resultado |
| `docs/RESULTADOS.md` | resultados de todos los experimentos |
| `docs/PENDIENTES.md` | tablero de tareas y bitácora de cambios |
| `docs/Informe_Inicial_v2.pdf` | la propuesta entregada: lo que dice que se iba a hacer se hizo o se justifica en el informe final por qué no |

Una decisión no se cambia sin agregar otra en `DECISIONES.md` que la reemplace
y explique por qué.

## Código

- Código, comentarios y documentos en español.
- Cada clase o método que implementa algo del informe lleva la referencia en
  su javadoc, con el formato `[Informe §III-B ec. (3)]`. Lo que no estaba en el
  informe inicial lleva `[No está en el informe inicial: ver DECISIONES D-xx]`.
- Al implementar una sección del informe se actualiza `REFERENCIAS.md`.
- jMetal minimiza: un objetivo a maximizar se guarda negado.
- No se usa `JMetalRandom` (es un singleton global y rompe la reproducibilidad
  cuando las corridas van en paralelo). Cada operador recibe el `Aleatorio` de
  su corrida (D-A2).

## Metodología (DECISIONES, sección M)

- El presupuesto se mide en evaluaciones de fitness, incluidas las
  reevaluaciones, la búsqueda local y la selección final.
- Escenarios comunes: toda una generación se evalúa sobre los mismos
  escenarios, que rotan entre generaciones; los sobrevivientes se reevalúan.
- Los resultados que se reportan son siempre los revaluados con N = 200 (o
  10.000 para robustez) sobre semillas de validación que la búsqueda nunca usa
  (`777_000` en adelante).
- Toda técnica usada tiene que poder citarse en las diapositivas del curso o en
  la bibliografía del informe.

## Flujo de trabajo

- Ramas por persona (`alen/...`, `juan/...`) y pull request a `main`, para que
  el otro revise.
- `./validar.sh` tiene que pasar antes de subir. El simulador es determinista
  dada la semilla: si un cambio altera un número de referencia a propósito, se
  actualiza el valor esperado y se explica en la bitácora.
- Un módulo por commit, con un mensaje que diga qué se hizo y cómo se validó.
- Al terminar una sesión de trabajo se agrega una entrada a la bitácora de
  `docs/PENDIENTES.md`.
- No se versionan `lib/`, `out/` ni `target/`, ni el código de jMetal (la
  consigna prohíbe incluir el framework si no se modificó).
