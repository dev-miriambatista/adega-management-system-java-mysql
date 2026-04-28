#!/usr/bin/env bash
# =============================================================
#  run.sh — Executa a Adega do Lindo
#
#  Variáveis de ambiente opcionais:
#    ADEGA_DB_PASSWORD="minhasenha" ./run.sh
# =============================================================
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "$0")" && pwd)"
cd "$ROOT_DIR"

# Compila se necessário
if [ ! -d out ] || [ -z "$(ls -A out 2>/dev/null)" ]; then
  echo "⚙ Compilando antes de executar..."
  bash build.sh
fi

# Detecta java
if [ -n "${JAVA_HOME:-}" ] && [ -x "$JAVA_HOME/bin/java" ]; then
    JAVA="$JAVA_HOME/bin/java"
elif command -v java &>/dev/null; then
    JAVA="java"
else
    echo "ERRO: java não encontrado."
    exit 1
fi

$JAVA -cp "out:lib/mysql-connector-j.jar" MAIN.Adega
