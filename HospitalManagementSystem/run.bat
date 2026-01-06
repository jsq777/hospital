@echo off
echo 正在启动医院管理系统...
echo.
echo 请确保：
echo 1. MySQL数据库已启动
echo 2. 数据库 hospital_db 已创建
echo 3. 数据库配置文件已正确设置
echo.
echo 默认登录账号：
echo 医生账号：zhangdoctor 密码：123456
echo 管理员账号：admin 密码：admin123
echo.
pause

REM 编译项目
call mvn clean compile

REM 运行项目
call mvn exec:java -Dexec.mainClass="com.hospital.Main"

pause