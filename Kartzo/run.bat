@echo off
echo ==========================================
echo Starting Cartify Application...
echo The application will be available at:
echo http://localhost:8080
echo ==========================================
echo.
REM Start a background process that waits 10 seconds and then opens the browser
start /B powershell -WindowStyle Hidden -Command "Start-Sleep -Seconds 10; Start-Process 'http://localhost:8080'"
call .\mvnw.cmd spring-boot:run
pause