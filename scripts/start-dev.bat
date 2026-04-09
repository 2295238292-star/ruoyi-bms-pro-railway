@echo off
chcp 65001 >nul
echo ==========================================
echo   电池管理系统（若依风格 / Spring Boot）
echo ==========================================
echo.
echo 正在启动开发环境，请确保本机已安装 JDK 17+ 和 Maven...
echo.
mvn spring-boot:run
pause
