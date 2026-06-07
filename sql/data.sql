-- =====================================================
-- 医院管理信息系统(HMIS) 模拟数据
-- =====================================================
USE hmis_db;

-- 管理员
INSERT INTO admin_user VALUES ('ADM001', 'admin', '123456', '系统管理员');

-- 科室
INSERT INTO department VALUES ('DEPT01', '内科', '综合', '内科门诊与住院综合科室');
INSERT INTO department VALUES ('DEPT02', '外科', '综合', '外科门诊与住院综合科室');
INSERT INTO department VALUES ('DEPT03', '妇产科', '综合', '妇产科门诊与住院');
INSERT INTO department VALUES ('DEPT04', '儿科', '门诊', '儿科门诊');
INSERT INTO department VALUES ('DEPT05', '骨科', '住院', '骨科住院部');

-- 医生
INSERT INTO doctor VALUES ('DOC00001', '张明', '男', '主任医师', '13800000001', 'DEPT01', 50.00, '123456');
INSERT INTO doctor VALUES ('DOC00002', '李丽', '女', '主治医师', '13800000002', 'DEPT01', 30.00, '123456');
INSERT INTO doctor VALUES ('DOC00003', '王强', '男', '副主任医师', '13800000003', 'DEPT02', 40.00, '123456');
INSERT INTO doctor VALUES ('DOC00004', '赵芳', '女', '主治医师', '13800000004', 'DEPT02', 30.00, '123456');
INSERT INTO doctor VALUES ('DOC00005', '孙伟', '男', '主任医师', '13800000005', 'DEPT03', 50.00, '123456');
INSERT INTO doctor VALUES ('DOC00006', '周敏', '女', '主治医师', '13800000006', 'DEPT04', 30.00, '123456');

-- 病人
INSERT INTO patient VALUES ('P000000001', '陈小明', '男', '1990-05-15', '北京市海淀区', '13900000001', 'chenxm', '123456');
INSERT INTO patient VALUES ('P000000002', '林小红', '女', '1985-08-22', '北京市朝阳区', '13900000002', 'linxh', '123456');
INSERT INTO patient VALUES ('P000000003', '黄大军', '男', '1978-03-10', '北京市西城区', '13900000003', 'huangdj', '123456');
INSERT INTO patient VALUES ('P000000004', '吴美丽', '女', '1995-11-30', '北京市丰台区', '13900000004', 'wuml', '123456');

-- 药品
INSERT INTO medicine VALUES ('MED0001', '阿莫西林胶囊', '250mg×24粒', 12.50, 100, '华北制药');
INSERT INTO medicine VALUES ('MED0002', '布洛芬缓释胶囊', '300mg×20粒', 18.00, 200, '中美史克');
INSERT INTO medicine VALUES ('MED0003', '复方感冒灵颗粒', '10g×9袋', 15.80, 150, '三九医药');
INSERT INTO medicine VALUES ('MED0004', '头孢克肟分散片', '100mg×6片', 28.50, 80, '广州白云山');
INSERT INTO medicine VALUES ('MED0005', '维生素C片', '100mg×100片', 8.50, 300, '东北制药');
INSERT INTO medicine VALUES ('MED0006', '盐酸氨溴索口服液', '100ml', 22.00, 120, '北京双鹤');

-- 病房
INSERT INTO ward VALUES ('WARD01', '3楼东区', 100.00, 'DEPT01');
INSERT INTO ward VALUES ('WARD02', '3楼西区', 120.00, 'DEPT01');
INSERT INTO ward VALUES ('WARD03', '5楼东区', 100.00, 'DEPT02');
INSERT INTO ward VALUES ('WARD04', '5楼西区', 150.00, 'DEPT02');
INSERT INTO ward VALUES ('WARD05', '7楼', 200.00, 'DEPT03');

-- 病床
INSERT INTO bed VALUES ('WARD01', '01', '空闲'), ('WARD01', '02', '空闲'), ('WARD01', '03', '空闲');
INSERT INTO bed VALUES ('WARD02', '01', '空闲'), ('WARD02', '02', '空闲');
INSERT INTO bed VALUES ('WARD03', '01', '空闲'), ('WARD03', '02', '空闲'), ('WARD03', '03', '空闲');
INSERT INTO bed VALUES ('WARD04', '01', '空闲'), ('WARD04', '02', '空闲');
INSERT INTO bed VALUES ('WARD05', '01', '空闲'), ('WARD05', '02', '空闲');

-- 排班 (未来一周)
INSERT INTO schedule VALUES ('DOC00001', CURDATE(), '上午', '门诊坐诊');
INSERT INTO schedule VALUES ('DOC00001', CURDATE(), '下午', '住院巡诊');
INSERT INTO schedule VALUES ('DOC00002', CURDATE(), '上午', '门诊坐诊');
INSERT INTO schedule VALUES ('DOC00003', CURDATE(), '上午', '门诊坐诊');
INSERT INTO schedule VALUES ('DOC00003', CURDATE(), '下午', '住院巡诊');
INSERT INTO schedule VALUES ('DOC00004', CURDATE(), '上午', '门诊坐诊');
INSERT INTO schedule VALUES ('DOC00001', DATE_ADD(CURDATE(), INTERVAL 1 DAY), '上午', '门诊坐诊');
INSERT INTO schedule VALUES ('DOC00002', DATE_ADD(CURDATE(), INTERVAL 1 DAY), '下午', '门诊坐诊');
INSERT INTO schedule VALUES ('DOC00005', CURDATE(), '上午', '门诊坐诊');
INSERT INTO schedule VALUES ('DOC00006', CURDATE(), '上午', '门诊坐诊');
