-- 医院管理系统数据库初始化脚本
-- Hospital Management System Database Initialization Script

-- 创建数据库
CREATE DATABASE IF NOT EXISTS hospital_db CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE hospital_db;

-- 创建科室表
CREATE TABLE IF NOT EXISTS departments (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL COMMENT '科室名称',
    description TEXT COMMENT '科室描述',
    head_doctor VARCHAR(50) COMMENT '科室主任',
    phone VARCHAR(20) COMMENT '联系电话',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='科室表';

-- 创建医生表
CREATE TABLE IF NOT EXISTS doctors (
    id INT PRIMARY KEY AUTO_INCREMENT,
    doctor_no VARCHAR(20) UNIQUE NOT NULL COMMENT '医生编号',
    name VARCHAR(50) NOT NULL COMMENT '姓名',
    gender ENUM('男', '女') NOT NULL COMMENT '性别',
    age INT COMMENT '年龄',
    title VARCHAR(50) COMMENT '职称',
    department_id INT COMMENT '科室ID',
    phone VARCHAR(20) COMMENT '联系电话',
    email VARCHAR(100) COMMENT '邮箱',
    address TEXT COMMENT '地址',
    hire_date DATE COMMENT '入职日期',
    status ENUM('在职', '离职', '休假') DEFAULT '在职' COMMENT '状态',
    username VARCHAR(50) UNIQUE COMMENT '登录用户名',
    password VARCHAR(255) COMMENT '登录密码',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (department_id) REFERENCES departments(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='医生表';

-- 创建患者表
CREATE TABLE IF NOT EXISTS patients (
    id INT PRIMARY KEY AUTO_INCREMENT,
    patient_no VARCHAR(20) UNIQUE NOT NULL COMMENT '患者编号',
    name VARCHAR(50) NOT NULL COMMENT '姓名',
    gender ENUM('男', '女') NOT NULL COMMENT '性别',
    age INT COMMENT '年龄',
    birth_date DATE COMMENT '出生日期',
    id_card VARCHAR(18) UNIQUE COMMENT '身份证号',
    phone VARCHAR(20) COMMENT '联系电话',
    email VARCHAR(100) COMMENT '邮箱',
    address TEXT COMMENT '地址',
    emergency_contact VARCHAR(50) COMMENT '紧急联系人',
    emergency_phone VARCHAR(20) COMMENT '紧急联系电话',
    blood_type VARCHAR(10) COMMENT '血型',
    allergies TEXT COMMENT '过敏史',
    medical_history TEXT COMMENT '既往病史',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='患者表';

-- 创建预约表
CREATE TABLE IF NOT EXISTS appointments (
    id INT PRIMARY KEY AUTO_INCREMENT,
    appointment_no VARCHAR(30) UNIQUE NOT NULL COMMENT '预约编号',
    patient_id INT NOT NULL COMMENT '患者ID',
    doctor_id INT NOT NULL COMMENT '医生ID',
    appointment_date DATE NOT NULL COMMENT '预约日期',
    appointment_time TIME NOT NULL COMMENT '预约时间',
    duration INT DEFAULT 30 COMMENT '预约时长（分钟）',
    type VARCHAR(50) COMMENT '预约类型',
    status ENUM('预约中', '已完成', '已取消', '已过期') DEFAULT '预约中' COMMENT '预约状态',
    description TEXT COMMENT '预约描述',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_id) REFERENCES patients(id) ON DELETE CASCADE,
    FOREIGN KEY (doctor_id) REFERENCES doctors(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='预约表';

-- 创建病历表
CREATE TABLE IF NOT EXISTS medical_records (
    id INT PRIMARY KEY AUTO_INCREMENT,
    record_no VARCHAR(30) UNIQUE NOT NULL COMMENT '病历编号',
    patient_id INT NOT NULL COMMENT '患者ID',
    doctor_id INT NOT NULL COMMENT '医生ID',
    appointment_id INT COMMENT '关联预约ID',
    diagnosis_date DATE NOT NULL COMMENT '诊断日期',
    chief_complaint TEXT COMMENT '主诉',
    present_illness TEXT COMMENT '现病史',
    past_history TEXT COMMENT '既往史',
    physical_examination TEXT COMMENT '体格检查',
    diagnosis TEXT NOT NULL COMMENT '诊断结果',
    treatment_plan TEXT COMMENT '治疗方案',
    prescription TEXT COMMENT '处方',
    notes TEXT COMMENT '备注',
    follow_up_date DATE COMMENT '复诊日期',
    status ENUM('初诊', '复诊', '转科', '出院') DEFAULT '初诊' COMMENT '病历状态',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (patient_id) REFERENCES patients(id) ON DELETE CASCADE,
    FOREIGN KEY (doctor_id) REFERENCES doctors(id) ON DELETE CASCADE,
    FOREIGN KEY (appointment_id) REFERENCES appointments(id) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='病历表';

-- 创建药品表
CREATE TABLE IF NOT EXISTS medicines (
    id INT PRIMARY KEY AUTO_INCREMENT,
    medicine_no VARCHAR(30) UNIQUE NOT NULL COMMENT '药品编号',
    name VARCHAR(100) NOT NULL COMMENT '药品名称',
    category VARCHAR(50) COMMENT '药品分类',
    specification VARCHAR(100) COMMENT '规格',
    manufacturer VARCHAR(100) COMMENT '生产厂家',
    unit_price DECIMAL(10,2) COMMENT '单价',
    stock_quantity INT DEFAULT 0 COMMENT '库存数量',
    min_stock INT DEFAULT 10 COMMENT '最小库存',
    expiration_date DATE COMMENT '有效期',
    description TEXT COMMENT '药品描述',
    status ENUM('正常', '缺货', '过期', '停用') DEFAULT '正常' COMMENT '状态',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='药品表';

-- 创建处方表
CREATE TABLE IF NOT EXISTS prescriptions (
    id INT PRIMARY KEY AUTO_INCREMENT,
    prescription_no VARCHAR(30) UNIQUE NOT NULL COMMENT '处方编号',
    medical_record_id INT NOT NULL COMMENT '病历ID',
    doctor_id INT NOT NULL COMMENT '医生ID',
    patient_id INT NOT NULL COMMENT '患者ID',
    prescription_date DATE NOT NULL COMMENT '处方日期',
    total_amount DECIMAL(10,2) COMMENT '总金额',
    status ENUM('未缴费', '已缴费', '已取药', '已取消') DEFAULT '未缴费' COMMENT '处方状态',
    notes TEXT COMMENT '备注',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    FOREIGN KEY (medical_record_id) REFERENCES medical_records(id) ON DELETE CASCADE,
    FOREIGN KEY (doctor_id) REFERENCES doctors(id) ON DELETE CASCADE,
    FOREIGN KEY (patient_id) REFERENCES patients(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='处方表';

-- 创建处方明细表
CREATE TABLE IF NOT EXISTS prescription_items (
    id INT PRIMARY KEY AUTO_INCREMENT,
    prescription_id INT NOT NULL COMMENT '处方ID',
    medicine_id INT NOT NULL COMMENT '药品ID',
    quantity INT NOT NULL COMMENT '数量',
    dosage VARCHAR(100) COMMENT '用法用量',
    frequency VARCHAR(50) COMMENT '用药频次',
    duration VARCHAR(50) COMMENT '用药疗程',
    unit_price DECIMAL(10,2) COMMENT '单价',
    subtotal DECIMAL(10,2) COMMENT '小计',
    FOREIGN KEY (prescription_id) REFERENCES prescriptions(id) ON DELETE CASCADE,
    FOREIGN KEY (medicine_id) REFERENCES medicines(id) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='处方明细表';

-- 创建用户表（管理员）
CREATE TABLE IF NOT EXISTS users (
    id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL COMMENT '用户名',
    password VARCHAR(255) NOT NULL COMMENT '密码',
    role ENUM('admin', 'doctor', 'nurse', 'receptionist') NOT NULL COMMENT '用户角色',
    real_name VARCHAR(50) COMMENT '真实姓名',
    phone VARCHAR(20) COMMENT '联系电话',
    email VARCHAR(100) COMMENT '邮箱',
    status ENUM('active', 'inactive') DEFAULT 'active' COMMENT '状态',
    last_login TIMESTAMP NULL COMMENT '最后登录时间',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 插入默认数据
-- 插入默认科室
INSERT INTO departments (name, description, head_doctor, phone) VALUES
('内科', '负责内科疾病的诊断和治疗', '张主任', '010-12345678'),
('外科', '负责外科疾病的诊断和手术治疗', '李主任', '010-12345679'),
('妇产科', '负责妇科和产科疾病的诊治', '王主任', '010-12345680'),
('儿科', '负责儿童疾病的诊断和治疗', '赵主任', '010-12345681'),
('眼科', '负责眼部疾病的诊断和治疗', '陈主任', '010-12345682'),
('口腔科', '负责口腔疾病的诊断和治疗', '刘主任', '010-12345683'),
('皮肤科', '负责皮肤疾病的诊断和治疗', '孙主任', '010-12345684'),
('骨科', '负责骨骼肌肉系统疾病的诊治', '周主任', '010-12345685');

-- 插入默认医生账号
INSERT INTO doctors (doctor_no, name, gender, age, title, department_id, phone, email, hire_date, status, username, password) VALUES
('D001', '张医生', '男', 45, '主任医师', 1, '13800138001', 'zhang@hospital.com', '2010-01-01', '在职', 'zhangdoctor', '123456'),
('D002', '李医生', '男', 38, '副主任医师', 2, '13800138002', 'li@hospital.com', '2012-03-15', '在职', 'lidoctor', '123456'),
('D003', '王医生', '女', 42, '主任医师', 3, '13800138003', 'wang@hospital.com', '2011-06-20', '在职', 'wangdoctor', '123456'),
('D004', '赵医生', '女', 35, '主治医师', 4, '13800138004', 'zhao@hospital.com', '2015-09-10', '在职', 'zhaodoctor', '123456'),
('D005', '陈医生', '男', 40, '副主任医师', 5, '13800138005', 'chen@hospital.com', '2013-12-05', '在职', 'chendoctor', '123456');

-- 插入默认管理员账号
INSERT INTO users (username, password, role, real_name, phone, email) VALUES
('admin', 'admin123', 'admin', '系统管理员', '010-88888888', 'admin@hospital.com'),
('doctor', 'doctor123', 'doctor', '医生用户', '010-88888889', 'doctor@hospital.com');

-- 插入默认药品数据
INSERT INTO medicines (medicine_no, name, category, specification, manufacturer, unit_price, stock_quantity, min_stock, expiration_date) VALUES
('M001', '阿莫西林胶囊', '抗生素', '0.25g*24粒', 'XX制药厂', 12.50, 100, 20, '2026-12-31'),
('M002', '布洛芬片', '解热镇痛', '0.2g*12片', 'YY制药厂', 8.80, 150, 30, '2026-11-30'),
('M003', '维生素C片', '维生素', '0.1g*100片', 'ZZ制药厂', 15.00, 200, 40, '2027-01-31'),
('M004', '感冒灵颗粒', '感冒药', '10g*6袋', 'AA制药厂', 22.50, 80, 15, '2026-10-31'),
('M005', '奥美拉唑肠溶胶囊', '消化系统', '20mg*14粒', 'BB制药厂', 35.00, 60, 12, '2026-09-30');

-- 创建索引以优化查询性能
CREATE INDEX idx_patients_patient_no ON patients(patient_no);
CREATE INDEX idx_patients_name ON patients(name);
CREATE INDEX idx_doctors_doctor_no ON doctors(doctor_no);
CREATE INDEX idx_doctors_name ON doctors(name);
CREATE INDEX idx_appointments_date ON appointments(appointment_date);
CREATE INDEX idx_medical_records_date ON medical_records(diagnosis_date);
CREATE INDEX idx_medicines_medicine_no ON medicines(medicine_no);
CREATE INDEX idx_prescriptions_date ON prescriptions(prescription_date);