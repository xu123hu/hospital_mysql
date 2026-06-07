-- =====================================================
-- 医院管理信息系统(HMIS) 数据库建表脚本
-- 数据库名: hmis_db
-- =====================================================
CREATE DATABASE IF NOT EXISTS hmis_db DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE hmis_db;

-- 1. 科室表
CREATE TABLE IF NOT EXISTS department (
    dept_id CHAR(6) PRIMARY KEY,
    dept_name VARCHAR(50) NOT NULL UNIQUE,
    dept_type ENUM('门诊','住院','综合') NOT NULL,
    description VARCHAR(200) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='科室表';

-- 2. 医生表
CREATE TABLE IF NOT EXISTS doctor (
    doctor_id CHAR(8) PRIMARY KEY,
    name VARCHAR(20) NOT NULL,
    gender ENUM('男','女') NOT NULL,
    title ENUM('主任医师','副主任医师','主治医师','住院医师') NOT NULL,
    phone VARCHAR(20) DEFAULT NULL,
    dept_id CHAR(6) NOT NULL,
    consultation_fee DECIMAL(10,2) NOT NULL,
    password VARCHAR(128) NOT NULL DEFAULT '123456',
    FOREIGN KEY (dept_id) REFERENCES department(dept_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='医生表';

-- 3. 病人表
CREATE TABLE IF NOT EXISTS patient (
    patient_id CHAR(10) PRIMARY KEY,
    name VARCHAR(20) NOT NULL,
    gender ENUM('男','女') NOT NULL,
    birth_date DATE DEFAULT NULL,
    address VARCHAR(200) DEFAULT NULL,
    phone VARCHAR(20) NOT NULL,
    username VARCHAR(30) NOT NULL UNIQUE,
    password VARCHAR(128) NOT NULL DEFAULT '123456'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='病人表';

-- 4. 排班表
CREATE TABLE IF NOT EXISTS schedule (
    doctor_id CHAR(8) NOT NULL,
    schedule_date DATE NOT NULL,
    time_slot ENUM('上午','下午') NOT NULL,
    schedule_type ENUM('门诊坐诊','住院巡诊') NOT NULL,
    PRIMARY KEY (doctor_id, schedule_date, time_slot),
    FOREIGN KEY (doctor_id) REFERENCES doctor(doctor_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='排班表';

-- 5. 挂号单表
CREATE TABLE IF NOT EXISTS registration (
    registration_id CHAR(12) PRIMARY KEY,
    patient_id CHAR(10) NOT NULL,
    doctor_id CHAR(8) NOT NULL,
    dept_id CHAR(6) NOT NULL,
    registration_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    sequence_no INT NOT NULL DEFAULT 1,
    status ENUM('已挂号','已就诊','已取消') NOT NULL DEFAULT '已挂号',
    FOREIGN KEY (patient_id) REFERENCES patient(patient_id),
    FOREIGN KEY (doctor_id) REFERENCES doctor(doctor_id),
    FOREIGN KEY (dept_id) REFERENCES department(dept_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='挂号单表';

-- 6. 门诊处方表
CREATE TABLE IF NOT EXISTS prescription (
    prescription_id CHAR(12) PRIMARY KEY,
    registration_id CHAR(12) NOT NULL UNIQUE,
    symptom_desc TEXT NOT NULL,
    issue_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    consultation_fee DECIMAL(10,2) NOT NULL,
    FOREIGN KEY (registration_id) REFERENCES registration(registration_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='门诊处方表';

-- 7. 药品表
CREATE TABLE IF NOT EXISTS medicine (
    medicine_id CHAR(8) PRIMARY KEY,
    medicine_name VARCHAR(100) NOT NULL,
    specification VARCHAR(50) DEFAULT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    stock_quantity INT NOT NULL DEFAULT 0,
    manufacturer VARCHAR(100) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='药品表';

-- 8. 处方明细表
CREATE TABLE IF NOT EXISTS prescription_detail (
    detail_id CHAR(14) PRIMARY KEY,
    prescription_id CHAR(12) NOT NULL,
    medicine_id CHAR(8) NOT NULL,
    quantity INT NOT NULL,
    unit_price DECIMAL(10,2) NOT NULL,
    `usage` VARCHAR(100) NOT NULL DEFAULT '遵医嘱',
    FOREIGN KEY (prescription_id) REFERENCES prescription(prescription_id),
    FOREIGN KEY (medicine_id) REFERENCES medicine(medicine_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='处方明细表';

-- 9. 缴费记录表
CREATE TABLE IF NOT EXISTS payment (
    payment_id CHAR(14) PRIMARY KEY,
    prescription_id CHAR(12) NOT NULL UNIQUE,
    amount DECIMAL(10,2) NOT NULL,
    payment_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    payment_status ENUM('未支付','已支付','已退款') NOT NULL DEFAULT '未支付',
    payment_type ENUM('门诊缴费','住院预缴','出院结算') NOT NULL,
    FOREIGN KEY (prescription_id) REFERENCES prescription(prescription_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='缴费记录表';

-- 10. 病房表
CREATE TABLE IF NOT EXISTS ward (
    ward_id CHAR(6) PRIMARY KEY,
    location VARCHAR(50) DEFAULT NULL,
    daily_rate DECIMAL(10,2) NOT NULL,
    dept_id CHAR(6) NOT NULL,
    FOREIGN KEY (dept_id) REFERENCES department(dept_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='病房表';

-- 11. 病床表
CREATE TABLE IF NOT EXISTS bed (
    ward_id CHAR(6) NOT NULL,
    bed_no VARCHAR(4) NOT NULL,
    bed_status ENUM('空闲','已占用') NOT NULL DEFAULT '空闲',
    PRIMARY KEY (ward_id, bed_no),
    FOREIGN KEY (ward_id) REFERENCES ward(ward_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='病床表';

-- 12. 住院档案表
CREATE TABLE IF NOT EXISTS inpatient_record (
    record_id CHAR(12) PRIMARY KEY,
    patient_id CHAR(10) NOT NULL,
    doctor_id CHAR(8) NOT NULL,
    ward_id CHAR(6) NOT NULL,
    bed_no VARCHAR(4) NOT NULL,
    dept_id CHAR(6) NOT NULL,
    admission_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    discharge_time DATETIME DEFAULT NULL,
    prepaid_amount DECIMAL(10,2) NOT NULL DEFAULT 0,
    status ENUM('在院','已出院') NOT NULL DEFAULT '在院',
    FOREIGN KEY (patient_id) REFERENCES patient(patient_id),
    FOREIGN KEY (doctor_id) REFERENCES doctor(doctor_id),
    FOREIGN KEY (ward_id) REFERENCES ward(ward_id),
    FOREIGN KEY (dept_id) REFERENCES department(dept_id),
    FOREIGN KEY (ward_id, bed_no) REFERENCES bed(ward_id, bed_no)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='住院档案表';

-- 13. 住院记录表
CREATE TABLE IF NOT EXISTS daily_treatment (
    treatment_id CHAR(14) PRIMARY KEY,
    record_id CHAR(12) NOT NULL,
    record_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    symptom_desc TEXT NOT NULL,
    treatment_plan TEXT NOT NULL,
    FOREIGN KEY (record_id) REFERENCES inpatient_record(record_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='住院记录表';

-- 14. 住院费用表
CREATE TABLE IF NOT EXISTS inpatient_cost (
    cost_id CHAR(14) PRIMARY KEY,
    record_id CHAR(12) NOT NULL,
    cost_date DATE NOT NULL,
    bed_fee DECIMAL(10,2) NOT NULL DEFAULT 0,
    medicine_fee DECIMAL(10,2) NOT NULL DEFAULT 0,
    consultation_fee DECIMAL(10,2) NOT NULL DEFAULT 0,
    FOREIGN KEY (record_id) REFERENCES inpatient_record(record_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='住院费用表';

-- 15. 管理员表
CREATE TABLE IF NOT EXISTS admin_user (
    admin_id CHAR(6) PRIMARY KEY,
    username VARCHAR(30) NOT NULL UNIQUE,
    password VARCHAR(128) NOT NULL DEFAULT '123456',
    name VARCHAR(20) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='管理员表';
