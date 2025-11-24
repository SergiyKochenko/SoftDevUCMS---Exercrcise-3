# UCMS Unit Testing Setup and Execution Script
# This script downloads JUnit 5, compiles tests, and runs them

Write-Host "`n========================================" -ForegroundColor Cyan
Write-Host "UCMS Unit Testing Setup" -ForegroundColor Cyan
Write-Host "========================================`n" -ForegroundColor Cyan

$projectRoot = "c:\Users\Sergiy\Desktop\SoftDev_UCMS"
$libDir = "$projectRoot\lib"
$srcDir = "$projectRoot\src"
$testDir = "$projectRoot\test"
$outDir = "$projectRoot\out"
$testOutDir = "$projectRoot\test-out"

# Create directories
Write-Host "Creating directories..." -ForegroundColor Yellow
New-Item -ItemType Directory -Force -Path $libDir | Out-Null
New-Item -ItemType Directory -Force -Path $outDir | Out-Null
New-Item -ItemType Directory -Force -Path $testOutDir | Out-Null
Write-Host "✓ Directories created`n" -ForegroundColor Green

# Download JUnit 5 Platform Console Standalone (includes all JUnit dependencies)
$junitUrl = "https://repo1.maven.org/maven2/org/junit/platform/junit-platform-console-standalone/1.10.1/junit-platform-console-standalone-1.10.1.jar"
$junitJar = "$libDir\junit-platform-console-standalone-1.10.1.jar"

if (-not (Test-Path $junitJar)) {
    Write-Host "Downloading JUnit 5..." -ForegroundColor Yellow
    try {
        Invoke-WebRequest -Uri $junitUrl -OutFile $junitJar
        Write-Host "✓ JUnit 5 downloaded successfully`n" -ForegroundColor Green
    }
    catch {
        Write-Host "✗ Failed to download JUnit 5: $_" -ForegroundColor Red
        exit 1
    }
}
else {
    Write-Host "✓ JUnit 5 already exists`n" -ForegroundColor Green
}

# Compile source code
Write-Host "Compiling source code..." -ForegroundColor Yellow
$srcFiles = Get-ChildItem -Path $srcDir -Recurse -Filter *.java | Select-Object -ExpandProperty FullName
if ($srcFiles.Count -eq 0) {
    Write-Host "✗ No source files found" -ForegroundColor Red
    exit 1
}

javac -encoding UTF-8 -d $outDir $srcFiles
if ($LASTEXITCODE -eq 0) {
    Write-Host "✓ Source code compiled successfully`n" -ForegroundColor Green
}
else {
    Write-Host "✗ Source compilation failed`n" -ForegroundColor Red
    exit 1
}

# Compile test code
Write-Host "Compiling test code..." -ForegroundColor Yellow
$testFiles = Get-ChildItem -Path $testDir -Recurse -Filter *.java | Select-Object -ExpandProperty FullName
if ($testFiles.Count -eq 0) {
    Write-Host "✗ No test files found" -ForegroundColor Red
    exit 1
}

$classpath = "$junitJar;$outDir"
javac -encoding UTF-8 -cp $classpath -d $testOutDir $testFiles
if ($LASTEXITCODE -eq 0) {
    Write-Host "✓ Test code compiled successfully`n" -ForegroundColor Green
}
else {
    Write-Host "✗ Test compilation failed`n" -ForegroundColor Red
    exit 1
}

# Run tests
Write-Host "========================================" -ForegroundColor Cyan
Write-Host "Running Unit Tests" -ForegroundColor Cyan
Write-Host "========================================`n" -ForegroundColor Cyan

$testClasspath = "$junitJar;$outDir;$testOutDir"
java -jar $junitJar --class-path $testClasspath --scan-class-path --disable-ansi-colors

Write-Host "`n========================================" -ForegroundColor Cyan
Write-Host "Testing Complete" -ForegroundColor Cyan
Write-Host "========================================`n" -ForegroundColor Cyan

# Show test summary
if ($LASTEXITCODE -eq 0) {
    Write-Host "✓ All tests passed!" -ForegroundColor Green
}
else {
    Write-Host "⚠ Some tests failed. Review the output above." -ForegroundColor Yellow
}
