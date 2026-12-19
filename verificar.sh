#!/usr/bin/env bash
set -eu
cd "$(dirname "$0")"
variante=${1:-}
case "$variante" in
  base|A|B|control) ;;
  *) echo "Uso: bash verificar.sh base|A|B|control" >&2; exit 2 ;;
esac
if [ ! -f "$variante/Envios.java" ]; then
  echo "Falta $variante/Envios.java" >&2
  exit 2
fi
salida=$(mktemp -d)
trap 'rm -rf "$salida"' EXIT
echo "variante=$variante"
java -version
if command -v javac >/dev/null 2>&1; then
  compilador=(javac)
else
  compilador=(java -m jdk.compiler/com.sun.tools.javac.Main)
fi
"${compilador[@]}" -version
echo "compilando..."
if ! "${compilador[@]}" -encoding UTF-8 -d "$salida" "$variante"/*.java pruebas/Pruebas.java; then
  echo "No se pudo compilar. Revisen el motivo antes de clasificar."
  exit 2
fi
echo "ejecutando..."
java -cp "$salida" Pruebas
