$ErrorActionPreference = 'Stop'
Write-Host 'Starting Selenium Chrome container...'
docker compose up -d
if ($LASTEXITCODE -ne 0) { throw 'Docker Compose failed. Check Docker Desktop and port 4444.' }
Write-Host 'Waiting for Selenium Grid readiness...'
$ready = $false
for ($i = 0; $i -lt 40; $i++) {
    try {
        $status = Invoke-RestMethod -Uri 'http://localhost:4444/status' -TimeoutSec 3
        if ($status.value.ready -eq $true) { $ready = $true; break }
    } catch { }
    Start-Sleep -Seconds 3
}
if (-not $ready) { throw 'Grid not ready after 120 seconds. Run: docker compose logs selenium-chrome' }
Write-Host 'Grid READY at http://localhost:4444'
