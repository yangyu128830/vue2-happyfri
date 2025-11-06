@echo off
echo Starting HappyFri backend server...
start "Backend Server" cmd /k "cd backend && mvn spring-boot:run"
echo Backend server started on http://localhost:8081
echo.
echo Starting HappyFri frontend server...
start "Frontend Server" cmd /k "npm run dev"
echo Frontend server started on http://localhost:8088
echo.
echo Both servers are starting...
echo Please wait a few seconds and then open http://localhost:8088 in your browser
echo.
pause