# =====================================================================
# build.ps1 - membuat aplikasi desktop PenjualanPulsa.exe
#
# Cara pakai (di folder proyek ini, lewat PowerShell):
#   powershell -ExecutionPolicy Bypass -File .\build.ps1
#
# Hasil:
#   dist\app\PenjualanPulsa\PenjualanPulsa.exe   -> double-click untuk membuka aplikasi
# Folder dist\app\PenjualanPulsa bisa dipindah/dibagikan utuh (sudah berisi Java sendiri).
# =====================================================================
$ErrorActionPreference = "Stop"
Set-Location $PSScriptRoot

function Cek($langkah) {
    if ($LASTEXITCODE -ne 0) {
        Write-Host "GAGAL di langkah: $langkah" -ForegroundColor Red
        exit 1
    }
}

Write-Host "Versi alat yang dipakai:" -ForegroundColor Cyan
javac -version
jpackage --version

Write-Host "`n[1/5] Menghapus hasil build lama..." -ForegroundColor Cyan
foreach ($folder in @("build", "dist")) {
    if (Test-Path $folder) {
        try {
            Remove-Item -Recurse -Force $folder
        } catch {
            Write-Host "Folder '$folder' tidak bisa dihapus. Tutup dulu aplikasi PenjualanPulsa yang sedang berjalan (cek Task Manager), lalu jalankan ulang." -ForegroundColor Red
            exit 1
        }
    }
}
New-Item -ItemType Directory -Force build\classes, dist\input | Out-Null

Write-Host "[2/5] Compile kode Java (--release 21 supaya cocok dengan runtime jpackage)..." -ForegroundColor Cyan
$sumber = (Get-ChildItem -Recurse src\com -Filter *.java).FullName
javac --release 21 -encoding UTF-8 -d build\classes $sumber
Cek "compile"

Write-Host "[3/5] Membuat PenjualanPulsa.jar..." -ForegroundColor Cyan
jar --create --file dist\input\PenjualanPulsa.jar --main-class com.program.app -C build\classes .
Cek "membuat jar"
Copy-Item lib\*.jar dist\input\

Write-Host "[4/5] Menyiapkan folder aplikasi + Java bawaan dengan jpackage (1-3 menit)..." -ForegroundColor Cyan
# --jlink-options tanpa --strip-native-commands -> javaw.exe IKUT dibawa di runtime\bin
jpackage --type app-image --name PenjualanPulsa --input dist\input --main-jar PenjualanPulsa.jar --main-class com.program.app --dest dist\app --jlink-options "--strip-debug --no-man-pages --no-header-files"
Cek "jpackage"

Write-Host "[5/5] Membuat PenjualanPulsa.exe (peluncur)..." -ForegroundColor Cyan
$csc = Join-Path $env:WINDIR "Microsoft.NET\Framework64\v4.0.30319\csc.exe"
if (-not (Test-Path $csc)) { $csc = Join-Path $env:WINDIR "Microsoft.NET\Framework\v4.0.30319\csc.exe" }
$exe = "dist\app\PenjualanPulsa\PenjualanPulsa.exe"
Remove-Item -Force $exe
& $csc /nologo /target:winexe /reference:System.Windows.Forms.dll /out:$exe launcher\Peluncur.cs
Cek "membuat exe peluncur"

Write-Host "`nSELESAI!" -ForegroundColor Green
Write-Host "Aplikasi: dist\app\PenjualanPulsa\PenjualanPulsa.exe (double-click untuk membuka)"
