@echo off
echo ========================================
echo Recarregando projeto Maven...
echo ========================================
echo.

cd /d "%~dp0"

echo [1/3] Limpando cache do Maven...
call mvnw.cmd clean

echo.
echo [2/3] Baixando dependencias...
call mvnw.cmd dependency:resolve

echo.
echo [3/3] Compilando projeto...
call mvnw.cmd compile

echo.
echo ========================================
echo CONCLUIDO!
echo ========================================
echo.
echo Agora siga estes passos no IntelliJ IDEA:
echo.
echo 1. Clique com botao direito no arquivo pom.xml
echo 2. Selecione: Maven -^> Reload Project
echo.
echo OU use o atalho: Ctrl + Shift + O
echo.
echo OU clique no icone Maven (lateral direita) e clique em "Reload All Maven Projects"
echo.
pause

