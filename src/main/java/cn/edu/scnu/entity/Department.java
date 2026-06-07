package cn.edu.scnu.entity;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "department")
public class Department {
    @Id
    @Column(name = "dept_id", length = 6)
    private String deptId;

    @Column(name = "dept_name", nullable = false, unique = true, length = 50)
    private String deptName;

    @Column(name = "dept_type", nullable = false, columnDefinition = "ENUM('门诊','住院','综合')")
    private String deptType;

    @Column(name = "description", length = 200)
    private String description;

    @OneToMany(mappedBy = "department")
    private List<Doctor> doctors;

    public Department() {}
    public Department(String deptId, String deptName, String deptType, String description) {
        this.deptId = deptId; this.deptName = deptName; this.deptType = deptType; this.description = description;
    }

    public String getDeptId() { return deptId; }
    public void setDeptId(String deptId) { this.deptId = deptId; }
    public String getDeptName() { return deptName; }
    public void setDeptName(String deptName) { this.deptName = deptName; }
    public String getDeptType() { return deptType; }
    public void setDeptType(String deptType) { this.deptType = deptType; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public List<Doctor> getDoctors() { return doctors; }
    public void setDoctors(List<Doctor> doctors) { this.doctors = doctors; }
}
