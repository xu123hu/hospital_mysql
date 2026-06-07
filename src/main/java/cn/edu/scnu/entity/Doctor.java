package cn.edu.scnu.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "doctor")
public class Doctor {
    @Id
    @Column(name = "doctor_id", length = 8)
    private String doctorId;

    @Column(name = "name", nullable = false, length = 20)
    private String name;

    @Column(name = "gender", nullable = false, columnDefinition = "ENUM('男','女')")
    private String gender;

    @Column(name = "title", nullable = false, columnDefinition = "ENUM('主任医师','副主任医师','主治医师','住院医师')")
    private String title;

    @Column(name = "phone", length = 20)
    private String phone;

    @Column(name = "dept_id", nullable = false, length = 6)
    private String deptId;

    @Column(name = "consultation_fee", nullable = false)
    private java.math.BigDecimal consultationFee;

    @Column(name = "password", nullable = false, length = 128)
    private String password;

    @ManyToOne
    @JoinColumn(name = "dept_id", insertable = false, updatable = false)
    private Department department;

    public Doctor() {}
    public String getDoctorId() { return doctorId; }
    public void setDoctorId(String doctorId) { this.doctorId = doctorId; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getDeptId() { return deptId; }
    public void setDeptId(String deptId) { this.deptId = deptId; }
    public java.math.BigDecimal getConsultationFee() { return consultationFee; }
    public void setConsultationFee(java.math.BigDecimal consultationFee) { this.consultationFee = consultationFee; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
}
