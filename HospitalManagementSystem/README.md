# 医院管理系统 (Hospital Management System)

## 项目简介

这是一个基于Java Swing和MySQL开发的医院管理系统，采用MVC架构模式，提供了完整的医院业务管理功能。

## 系统功能

### 核心模块
1. **患者管理**
   - 患者信息录入、编辑、删除
   - 患者信息查询和搜索
   - 患者病历管理

2. **医生管理**
   - 医生信息录入、编辑、删除
   - 医生科室管理
   - 医生登录认证

3. **预约管理**
   - 预约挂号
   - 预约时间管理
   - 预约状态跟踪

4. **病历管理**
   - 病历录入、编辑、删除
   - 病历查询
   - 诊断和治疗方案记录

### 技术特点
- **MVC架构**：模型-视图-控制器分离
- **数据库持久化**：MySQL数据存储
- **GUI界面**：Java Swing图形用户界面
- **数据验证**：完整的业务逻辑验证
- **事务处理**：保证数据一致性

## 技术栈

### 后端技术
- **Java 8**：核心编程语言
- **MySQL 8.0**：关系型数据库
- **JDBC**：数据库连接
- **Maven 3.6+**：项目管理和构建

### 前端技术
- **Java Swing**：GUI界面开发
- **JTable**：表格数据展示
- **JDialog**：对话框组件
- **布局管理器**：界面布局

### 开发工具
- **IDEA**：集成开发环境
- **MySQL Workbench**：数据库管理工具
- **Git**：版本控制

## 项目结构

```
HospitalManagementSystem/
├── src/main/java/com/hospital/
│   ├── Main.java                 # 程序入口
│   ├── entity/                   # 实体类
│   │   ├── Department.java      # 科室实体
│   │   ├── Doctor.java          # 医生实体
│   │   ├── Patient.java         # 患者实体
│   │   ├── Appointment.java     # 预约实体
│   │   └── MedicalRecord.java   # 病历实体
│   ├── dao/                     # 数据访问层
│   │   ├── BaseDAO.java         # 基础DAO接口
│   │   ├── DepartmentDAO.java   # 科室DAO
│   │   ├── DoctorDAO.java       # 医生DAO
│   │   ├── PatientDAO.java      # 患者DAO
│   │   ├── AppointmentDAO.java  # 预约DAO
│   │   └── MedicalRecordDAO.java # 病历DAO
│   ├── service/                 # 业务逻辑层
│   │   ├── BaseService.java     # 基础Service接口
│   │   ├── DepartmentService.java # 科室Service
│   │   ├── DoctorService.java   # 医生Service
│   │   ├── PatientService.java  # 患者Service
│   │   ├── AppointmentService.java # 预约Service
│   │   └── MedicalRecordService.java # 病历Service
│   ├── ui/                      # 用户界面层
│   │   ├── MainFrame.java       # 主窗口
│   │   ├── LoginDialog.java     # 登录对话框
│   │   ├── PatientPanel.java    # 患者管理面板
│   │   ├── PatientDialog.java   # 患者对话框
│   │   ├── DoctorPanel.java     # 医生管理面板
│   │   ├── DoctorDialog.java    # 医生对话框
│   │   ├── AppointmentPanel.java # 预约管理面板
│   │   ├── AppointmentDialog.java # 预约对话框
│   │   ├── MedicalRecordPanel.java # 病历管理面板
│   │   └── MedicalRecordDialog.java # 病历对话框
│   └── util/                    # 工具类
│       └── DatabaseUtil.java    # 数据库工具类
├── src/main/resources/          # 资源文件
│   ├── database.properties      # 数据库配置
│   └── sql/init_database.sql    # 数据库初始化脚本
├── pom.xml                      # Maven配置文件
└── README.md                    # 项目说明文档
```

## 环境要求

### 系统要求
- **操作系统**：Windows 10/11, macOS, Linux
- **Java环境**：JDK 8 或更高版本
- **数据库**：MySQL 8.0 或更高版本
- **内存要求**：至少 2GB RAM
- **硬盘空间**：至少 500MB 可用空间

### 数据库配置
1. 安装MySQL数据库
2. 创建数据库 `hospital_db`
3. 执行初始化脚本 `init_database.sql`
4. 配置数据库连接信息

## 安装和配置

### 1. 数据库安装
```sql
-- 创建数据库
CREATE DATABASE hospital_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 使用数据库
USE hospital_db;

-- 执行初始化脚本
SOURCE src/main/resources/sql/init_database.sql;
```

### 2. 项目配置
修改 `src/main/resources/database.properties` 文件：
```properties
db.driver=com.mysql.cj.jdbc.Driver
db.url=jdbc:mysql://localhost:3306/hospital_db?useSSL=false&serverTimezone=UTC&characterEncoding=utf-8
db.username=root
db.password=your_password
```

### 3. 编译和运行
```bash
# 使用Maven编译项目
mvn clean compile

# 运行项目
mvn exec:java -Dexec.mainClass="com.hospital.Main"
```

## 使用说明

### 登录系统
1. 启动应用程序
2. 在登录界面输入用户名和密码
3. 默认账号：
   - 医生账号：zhangdoctor / 123456
   - 管理员账号：admin / admin123

### 主要功能操作

#### 患者管理
1. 点击"患者管理"菜单
2. 可以进行以下操作：
   - **添加患者**：点击"添加"按钮，填写患者信息
   - **编辑患者**：选择患者，点击"编辑"按钮
   - **删除患者**：选择患者，点击"删除"按钮
   - **搜索患者**：在搜索框中输入患者姓名

#### 医生管理
1. 点击"医生管理"菜单
2. 可以进行以下操作：
   - **添加医生**：点击"添加"按钮，填写医生信息
   - **编辑医生**：选择医生，点击"编辑"按钮
   - **删除医生**：选择医生，点击"删除"按钮
   - **搜索医生**：在搜索框中输入医生姓名

#### 预约管理
1. 点击"预约管理"菜单
2. 可以进行以下操作：
   - **添加预约**：点击"添加"按钮，选择患者、医生和预约时间
   - **编辑预约**：选择预约，点击"编辑"按钮
   - **删除预约**：选择预约，点击"删除"按钮
   - **状态筛选**：通过状态下拉框筛选预约

#### 病历管理
1. 点击"病历管理"菜单
2. 可以进行以下操作：
   - **添加病历**：点击"添加"按钮，填写病历信息
   - **编辑病历**：选择病历，点击"编辑"按钮
   - **删除病历**：选择病历，点击"删除"按钮
   - **状态筛选**：通过状态下拉框筛选病历

## 数据库设计

### 核心表结构

#### 科室表 (departments)
- id: 主键
- name: 科室名称
- description: 科室描述
- head_doctor: 科室主任
- phone: 联系电话

#### 医生表 (doctors)
- id: 主键
- doctor_no: 医生编号
- name: 姓名
- gender: 性别
- age: 年龄
- title: 职称
- department_id: 科室ID
- phone: 联系电话
- email: 邮箱
- username: 登录用户名
- password: 登录密码
- status: 状态（在职/离职/休假）

#### 患者表 (patients)
- id: 主键
- patient_no: 患者编号
- name: 姓名
- gender: 性别
- age: 年龄
- birth_date: 出生日期
- id_card: 身份证号
- phone: 联系电话
- address: 地址
- emergency_contact: 紧急联系人
- blood_type: 血型
- allergies: 过敏史
- medical_history: 既往病史

#### 预约表 (appointments)
- id: 主键
- appointment_no: 预约编号
- patient_id: 患者ID
- doctor_id: 医生ID
- appointment_date: 预约日期
- appointment_time: 预约时间
- duration: 预约时长
- type: 预约类型
- status: 预约状态
- description: 描述

#### 病历表 (medical_records)
- id: 主键
- record_no: 病历编号
- patient_id: 患者ID
- doctor_id: 医生ID
- diagnosis_date: 诊断日期
- chief_complaint: 主诉
- present_illness: 现病史
- past_history: 既往史
- physical_examination: 体格检查
- diagnosis: 诊断结果
- treatment_plan: 治疗方案
- prescription: 处方
- status: 病历状态

## 开发规范

### 代码规范
- 使用Java命名规范
- 类名使用大驼峰命名法
- 方法名和变量名使用小驼峰命名法
- 常量使用全大写，单词间用下划线分隔

### 数据库规范
- 表名使用小写字母，单词间用下划线分隔
- 字段名使用小写字母，单词间用下划线分隔
- 主键命名为id
- 外键命名为table_id

### 界面规范
- 使用一致的界面风格
- 按钮文字清晰明确
- 表单验证友好提示
- 错误处理完善

## 常见问题

### Q: 无法连接数据库
A: 请检查以下几点：
1. MySQL服务是否启动
2. 数据库配置是否正确
3. 数据库用户权限是否足够

### Q: 登录失败
A: 请检查以下几点：
1. 用户名和密码是否正确
2. 医生状态是否为"在职"
3. 数据库中是否有对应的用户数据

### Q: 界面显示异常
A: 请检查以下几点：
1. Java版本是否符合要求
2. 分辨率设置是否合适
3. 字体是否安装完整

## 版本历史

### v1.0 (2024-01-01)
- 初始版本发布
- 实现基本的患者、医生、预约、病历管理功能
- 支持登录认证
- 提供完整的GUI界面

## 贡献指南

欢迎提交Issue和Pull Request来改进项目。

### 提交Issue
- 详细描述问题
- 提供复现步骤
- 附上相关截图

### 提交代码
1. Fork项目
2. 创建功能分支
3. 提交更改
4. 创建Pull Request

## 许可证

本项目采用 MIT 许可证。

## 联系方式

如有问题或建议，请联系：
- 邮箱：admin@hospital.com
- 电话：010-88888888

## 致谢

感谢所有为这个项目做出贡献的开发者们！