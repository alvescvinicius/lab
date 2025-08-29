# ============================
# Script PowerShell - Binance GET /account
# ============================

# --- Configurações ---
$apiKey    = "n5nrLuAeRntg5Y359PvT009EjDjayDLs2e1wDRelrfXWgjZRJQYAgPI0bhI1qWv0"
$secretKey = "Z3I2IoELfRrDHZiKOMBTIKnREXnefyBQCrJggtbKaqsfyHASHrY9dyLRuOxpWz7X"

# Timestamp confiável em milissegundos
$timestamp = [long](([DateTimeOffset]::UtcNow.ToUnixTimeMilliseconds()))

# --- Montar query string ---
$queryString = "timestamp=$timestamp"

# --- Gerar assinatura HMAC SHA256 ---
$hmac = New-Object System.Security.Cryptography.HMACSHA256
$hmac.Key = [Text.Encoding]::UTF8.GetBytes($secretKey)
$hashBytes = $hmac.ComputeHash([Text.Encoding]::UTF8.GetBytes($queryString))
$signature = ($hashBytes | ForEach-Object { $_.ToString("x2") }) -join ''

# --- Montar URL final ---
$url = "https://api.binance.com/api/v3/account?$queryString&signature=$signature"

$response = curl -H @{ "X-MBX-APIKEY" = $apiKey } $url

$response.Content

# --- Fazer requisição GET ---
#try {
#    $response = Invoke-RestMethod -Uri $url -Method Get -Headers @{ "X-MBX-APIKEY" = $apiKey }
#    Write-Output "=== Conta Binance ==="
#    Write-Output $response
#} catch {
#    Write-Error "Erro ao acessar a API: $_"
#}
