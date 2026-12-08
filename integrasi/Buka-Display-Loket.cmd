@echo off
setlocal
set "DISPLAY_CHROME=%ProgramFiles%\Google\Chrome\Application\chrome.exe"
if not exist "%DISPLAY_CHROME%" set "DISPLAY_CHROME=%ProgramFiles(x86)%\Google\Chrome\Application\chrome.exe"
if not exist "%DISPLAY_CHROME%" set "DISPLAY_CHROME=%LocalAppData%\Google\Chrome\Application\chrome.exe"
if not exist "%DISPLAY_CHROME%" (
    echo Google Chrome tidak ditemukan. Pasang Chrome pada komputer display.
    pause
    exit /b 1
)
start "Display Loket" "%DISPLAY_CHROME%" --user-data-dir="%LocalAppData%\DisplayLoketChrome" --autoplay-policy=no-user-gesture-required --app="http://localhost/displayloket/"
