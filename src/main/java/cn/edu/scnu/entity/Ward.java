package cn.edu.scnu.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "ward")
public class Ward {
    @Id
    @Column(name = "ward_id", length = 6)
    private String wardId;

    @Column(name = "location", length = 50)
    private String location;

    @Column(name = "daily_rate", nullable = false)
    private BigDecimal dailyRate;

    @Column(name = "dept_id", nullable = false, length = 6)
    private String deptId;

    @ManyToOne
    @JoinColumn(name = "dept_id", insertable = false, updatable = false)
    private Department department;

    public Ward() {}
    public String getWardId() { return wardId; }
    public void setWardId(String wardId) { this.wardId = wardId; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public BigDecimal getDailyRate() { return dailyRate; }
    public void setDailyRate(BigDecimal dailyRate) { this.dailyRate = dailyRate; }
    public String getDeptId() { return deptId; }
    public void setDeptId(String deptId) { this.deptId = deptId; }
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
}
