@echo off
REM Script de compilación - Despensa Punto y Aparte
REM Este script compila todos los archivos Java del proyecto

echo ==========================================
echo Compilando Sistema Despensa Punto y Aparte
echo ==========================================
echo.

REM Crear directorio de salida
if not exist bin mkdir bin

REM Compilar todos los archivos Java
echo Compilando archivos Java...
javac -d bin -encoding UTF-8 src\com\despensa\modelo\*.java src\com\despensa\servicio\*.java src\com\despensa\*.java

REM Verificar si la compilación fue exitosa
if %ERRORLEVEL% EQU 0 (
    echo.
    echo Compilacion exitosa
    echo.
    echo Para ejecutar la aplicacion:
    echo   java -cp bin com.despensa.SistemaDespensa
    echo.
) else (
    echo.
    echo Error durante la compilacion
    echo Verifique los errores arriba
    exit /b 1
)
