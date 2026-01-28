#!/bin/bash

echo "=================================="
echo "  LeftHand System - Compilador"
echo "=================================="
echo ""

# Compilar todos os arquivos Java
echo "📦 Compilando arquivos Java..."
javac *.java

if [ $? -eq 0 ]; then
    echo "✅ Compilação bem-sucedida!"
    echo ""
    echo "🚀 Iniciando LeftHand System..."
    echo ""
    java Main
else
    echo "❌ Erro na compilação!"
    exit 1
fi
