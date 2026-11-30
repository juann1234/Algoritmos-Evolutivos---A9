# Informe final

Informe del proyecto en formato IEEE doble columna.

- **`Informe_Final_AE_Plantel.pdf`** — el PDF compilado, listo para leer.
- `informe_final.tex` — la fuente LaTeX.
- `*.png` — las figuras que usa el informe (copiadas de `../docs/figuras/`).

## Cómo compilar

```bash
cd informe
pdflatex informe_final.tex
pdflatex informe_final.tex   # dos pasadas, para las referencias cruzadas
```

Necesita una instalación de LaTeX con `mathptmx`, `booktabs`, `caption` y
`graphicx` (todas estándar en TeX Live o MiKTeX). No requiere `IEEEtran`: el
documento emula el formato IEEE con la clase `article` a dos columnas, porque
la clase oficial no estaba disponible en el entorno donde se redactó.

**Para pasarlo a la plantilla oficial IEEE** (opcional): reemplazar la primera
línea por `\documentclass[conference]{IEEEtran}` y quitar los ajustes manuales
de `\geometry`, `\titleformat` y la cabecera `\twocolumn[...]`, que IEEEtran ya
provee con `\title`, `\author` y `\maketitle`. El cuerpo (secciones, tablas,
figuras, bibliografía) se reutiliza tal cual.

## Qué revisar (checklist de validación para Alen)

El informe cubre tu parte (jMetal, NSGA-II, paralelismo) de forma resumida.
Conviene que verifiques:

1. **Secciones IV-G (multiobjetivo) y IV-H (paralelismo):** que los números y la
   redacción coincidan con lo que vos corriste. Están resumidas; si querés más
   detalle en lo tuyo, ampliá esas subsecciones.
2. **Tabla II (caso real):** las tres columnas (chica/media/grande) salen de las
   corridas finales con el protocolo N = 10, 120.000 evaluaciones, 30 corridas,
   sobre `barcelona-2020-{chica,media,grande}`. Datos crudos en
   `../resultados/comparacion_barcelona-2020-*.csv`.
3. **Plataforma (IV-I):** describe la estación donde se corrió (Intel i3-4170,
   4 hilos, Fedora 43). Es una estación de trabajo, no un cluster.
4. **La única celda sin número** es `eval-grande` en la Tabla I (instancia
   sintética secundaria); se marcó como "tendencia consistente con eval-media"
   y no altera ninguna conclusión.

## Trazabilidad

Cada afirmación del informe tiene respaldo en el repo:

| afirmación del informe | dónde verificarla |
|---|---|
| AE vs referencias y plan real (Tabla II) | `resultados/comparacion_barcelona-2020-*.csv`, `docs/RESULTADOS.md` §9-10 |
| calibración con datos reales | `herramientas/calibrar.py`, `docs/DECISIONES.md` D-J2, D-J3 |
| instancias y plan real | `herramientas/preparar_instancias.py`, `instancias/`, D-J4 |
| estudio de N (Fig. 2) | `docs/RESULTADOS.md` §4.1, D-A13, D-J1 |
| GAP en micro-instancias (Fig. 1) | `GapMicroInstancias`, `docs/RESULTADOS.md` |
| variantes del modelo evolutivo | `resultados/variantes_configuracion.txt`, D-A16 |
| sensibilidad del patrimonio | `resultados/p31_sensibilidad_patrimonio.txt`, D-J7 |
| tests estadísticos validados contra scipy | `ae.plantel.ValidarEstadistica` |
| modelo intacto con parámetros por defecto | `ae.plantel.ValidarAgujeros`, `./validar.sh` |
