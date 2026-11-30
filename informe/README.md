# Informe final

Informe del proyecto en formato IEEE a doble columna.

- `Informe_Final_AE_Plantel.pdf`: el informe compilado.
- `informe_final.tex`: la fuente LaTeX.
- `*.png`: las figuras que usa el informe (copias de `../docs/figuras/`,
  generadas con `herramientas/graficos.py`).

## Cómo compilar

```bash
cd informe
pdflatex informe_final.tex
pdflatex informe_final.tex   # segunda pasada para las referencias cruzadas
```

Necesita LaTeX con `mathptmx`, `booktabs`, `caption`, `titlesec` y `graphicx`
(incluidos en TeX Live y MiKTeX). El formato IEEE se arma con la clase
`article` a dos columnas; para pasarlo a la clase oficial alcanza con cambiar
la primera línea por `\documentclass[conference]{IEEEtran}` y reemplazar la
cabecera `\twocolumn[...]` por `\title`, `\author` y `\maketitle`.

## De dónde sale cada resultado

| resultado del informe | respaldo en el repositorio |
|---|---|
| instancias consideradas (Tabla I) | `instancias/`, `instancias/sinteticas/`, `GeneradorInstancias` |
| configuración paramétrica (Tabla II) | `resultados/factorial_configuracion.txt`, `ae.plantel.Experimentos` |
| AE vs referencias, sintéticas (Tabla III) | `resultados/comparacion_preliminar.txt`, `resultados/comparacion_eval-grande.txt` |
| caso real (Tabla IV) | `resultados/comparacion_barcelona-2020-*.csv`, `docs/RESULTADOS.md` |
| calibración con datos reales | `herramientas/calibrar.py`, DECISIONES D-J2 y D-J3 |
| instancias y plan real | `herramientas/preparar_instancias.py`, `instancias/`, D-J4 |
| número de réplicas (Fig. 2) | `resultados/replicas_demo.txt`, `resultados/diseno_conf-*.txt`, D-A13 |
| GAP en micro-instancias (Fig. 1) | `resultados/gap_micro.txt`, D-A15 |
| operadores y variantes del modelo evolutivo | `resultados/operadores_*`, `resultados/variantes_configuracion.txt`, D-A16 |
| sensibilidad del patrimonio | `resultados/p31_sensibilidad_patrimonio.txt`, D-J7 |
| multiobjetivo (Fig. 3) | `resultados/mo_barcelona-2020-chica.txt` y sus CSV |
| paralelismo | `resultados/islas_demo.txt` |
| tests estadísticos validados contra scipy | `ae.plantel.ValidarEstadistica` |
