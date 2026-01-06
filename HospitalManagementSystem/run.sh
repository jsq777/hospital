#!/bin/bash

echo "正在启动医院管理系统..."
echo ""
echo "请确保："
echo "1. MySQL数据库已启动"
echo "2. 数据库 hospital_db 已创建"
echo "3. 数据库配置文件已正确设置"
echo ""
echo "默认登录账号："
echo "医生账号：zhangdoctor 密码：123456"
echo "管理员账号：admin 密码：admin123"
echo ""
read -p "按回车键继续..."

# 编译项目
mvn clean compile

# 检查编译是否成功
if [ $? -ne 0 ]; then
    echo "项目编译失败！"
    exit 1
fi

# 运行项目
mvn exec:java -Dexec.mainClass="com.hospital.Main"

read -p "按回车键退出..."