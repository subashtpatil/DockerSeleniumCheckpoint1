$ErrorActionPreference = 'Stop'
& "$PSScriptRoot/start-grid.ps1"
Set-Location $PSScriptRoot
mvn clean test
if ($LASTEXITCODE -ne 0) { throw 'Maven tests failed. Check target/surefire-reports and console output.' }
Write-Host 'PASS: Open target/surefire-reports for results.'
