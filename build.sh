#!/usr/bin/env bash
# =============================================================
#  build.sh — Compila o projeto Adega sem JPMS
# =============================================================
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "$0")" && pwd)"
cd "$ROOT_DIR"

# Detecta javac: usa JAVA_HOME se definido, senão procura no PATH
if [ -n "${JAVA_HOME:-}" ] && [ -x "$JAVA_HOME/bin/javac" ]; then
    JAVAC="$JAVA_HOME/bin/javac"
elif command -v javac &>/dev/null; then
    JAVAC="javac"
else
    echo "ERRO: javac não encontrado. Instale o JDK (não apenas JRE)."
    echo "  Linux:   sudo apt install default-jdk"
    echo "  Mac:     brew install openjdk"
    echo "  Windows: https://adoptium.net"
    exit 1
fi

echo "🔨 Compilando com: $JAVAC"
rm -rf out
mkdir -p out

FILES=$(find src -name '*.java' ! -name 'module-info.java')
$JAVAC -encoding UTF-8 -cp "lib/mysql-connector-j.jar" -d out $FILES

echo "✔ Compilado com sucesso em ./out"
