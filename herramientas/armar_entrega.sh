#!/usr/bin/env bash
# Arma el zip de entrega con lo que pide la consigna: código fuente,
# instancias, resultados y documentación, sin binarios compilados ni el código
# del framework (jMetal se declara en pom.xml y no se incluye).
#
# Usa git archive, así que entra exactamente lo versionado: lib/, out/,
# target/ y los datos crudos de Kaggle quedan afuera por .gitignore.
#
# Uso:  bash herramientas/armar_entrega.sh [archivo.zip]
set -e
cd "$(dirname "$0")/.."
salida="${1:-entrega_AE_plantel.zip}"
git archive --format=zip --prefix=AE-plantel/ -o "$salida" HEAD
echo "Escrito $salida ($(du -h "$salida" | cut -f1)) a partir de $(git rev-parse --short HEAD)"
if unzip -l "$salida" | grep -E '\.(class|jar)$|/lib/|/out/|/target/' ; then
    echo "ERROR: el zip tiene binarios o el framework" >&2
    exit 1
fi
echo "Sin binarios ni framework: OK"
