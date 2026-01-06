@echo off
echo 正在编译医院管理系统...
echo.

REM 使用Maven编译项目
call mvn clean compile

if %errorlevel% neq 0 (
    echo.
    echo 编译失败！请检查错误信息。
    echo.
    echo 常见问题：
    echo 1. 检查Java版本是否为JDK 8或更高版本
    echo 2. 检查Maven是否正确安装
    echo 3. 检查项目结构是否正确
    echo 4. 检查代码语法错误
) else (
    echo.
    echo 编译成功！
    echo.
    echo 可以运行以下命令启动系统：
    echo mvn exec:java -Dexec.mainClass="com.hospital.Main"
)

echo.
pause