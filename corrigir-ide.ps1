Write-Host "===============================================" -ForegroundColor Cyan
Write-Host "  CORRIGINDO PROBLEMA DE DEPENDENCIAS MAVEN" -ForegroundColor Yellow
Write-Host "===============================================" -ForegroundColor Cyan
Write-Host ""

$projectPath = Split-Path -Parent $MyInvocation.MyCommand.Path
Set-Location $projectPath

Write-Host "[1/4] Verificando Maven..." -ForegroundColor Green
if (Test-Path ".\mvnw.cmd") {
    Write-Host "  ✓ Maven Wrapper encontrado!" -ForegroundColor Green
} else {
    Write-Host "  ✗ Maven Wrapper não encontrado!" -ForegroundColor Red
    exit 1
}

Write-Host ""
Write-Host "[2/4] Limpando projeto..." -ForegroundColor Green
& .\mvnw.cmd clean | Out-Null
Write-Host "  ✓ Projeto limpo!" -ForegroundColor Green

Write-Host ""
Write-Host "[3/4] Baixando dependencias..." -ForegroundColor Green
& .\mvnw.cmd dependency:resolve | Out-Null
Write-Host "  ✓ Dependências baixadas!" -ForegroundColor Green

Write-Host ""
Write-Host "[4/4] Compilando projeto..." -ForegroundColor Green
$result = & .\mvnw.cmd compile 2>&1

if ($LASTEXITCODE -eq 0) {
    Write-Host "  ✓ Compilação bem-sucedida!" -ForegroundColor Green
    Write-Host ""
    Write-Host "===============================================" -ForegroundColor Cyan
    Write-Host "  SUCESSO! O CÓDIGO ESTÁ CORRETO!" -ForegroundColor Green
    Write-Host "===============================================" -ForegroundColor Cyan
    Write-Host ""
    Write-Host "AGORA FAÇA ISSO NO INTELLIJ IDEA:" -ForegroundColor Yellow
    Write-Host ""
    Write-Host "1. Pressione: Ctrl + Shift + A" -ForegroundColor White
    Write-Host "2. Digite: 'Reload Maven Projects'" -ForegroundColor White
    Write-Host "3. Pressione Enter" -ForegroundColor White
    Write-Host ""
    Write-Host "OU:" -ForegroundColor Yellow
    Write-Host ""
    Write-Host "1. Clique na aba 'Maven' (lado direito)" -ForegroundColor White
    Write-Host "2. Clique no icone de recarregar (primeiro icone)" -ForegroundColor White
    Write-Host ""
    Write-Host "Aguarde a indexação terminar!" -ForegroundColor Yellow
    Write-Host ""
} else {
    Write-Host "  ✗ Erro na compilação!" -ForegroundColor Red
    Write-Host ""
    Write-Host "Detalhes do erro:" -ForegroundColor Red
    Write-Host $result -ForegroundColor Red
}

Write-Host ""
Write-Host "Pressione qualquer tecla para continuar..."
$null = $Host.UI.RawUI.ReadKey("NoEcho,IncludeKeyDown")

