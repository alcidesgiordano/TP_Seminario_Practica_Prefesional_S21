#!/bin/bash

# Script de compilación - Despensa Punto y Aparte
# Este script compila todos los archivos Java del proyecto

echo "=========================================="
echo "Compilando Sistema Despensa Punto y Aparte"
echo "=========================================="
echo ""

# Crear directorio de salida
mkdir -p bin

# Compilar todos los archivos Java
echo "Compilando archivos Java..."
javac -d bin -encoding UTF-8 src/com/despensa/**/*.java

# Verificar si la compilación fue exitosa
if [ $? -eq 0 ]; then
    echo ""
    echo "✓ Compilación exitosa"
    echo ""
    echo "Para ejecutar la aplicación:"
    echo "  java -cp bin com.despensa.SistemaDespensa"
    echo ""
else
    echo ""
    echo "✗ Error durante la compilación"
    echo "Verifique los errores arriba"
    exit 1
fi
