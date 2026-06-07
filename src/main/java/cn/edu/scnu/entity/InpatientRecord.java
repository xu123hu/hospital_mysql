package cn.edu.scnu.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "inpatient_record")
public class InpatientRecord {
    @Id
    @Column(name = "record_id", length = 12)
    private String recordId;

    @Column(name = "patient_id", nullable = false, length = 10)
    private String patientId;

    @Column(name = "doctor_id", nullable = false, length = 8)
    private String doctorId;

    @Column(name = "ward_id", nullable = false, length = 6)
    private String wardId;

    @Column(name = "bed_no", nullable = false, length = 4)
    private String bedNo;

    @Column(name = "dept_id", nullable = false, length = 6)
    private String deptId;

    @Column(name = "admission_time", nullable = false)
    private LocalDateTime admissionTime = LocalDateTime.now();

    @Column(name = "discharge_time")
    private LocalDateTime dischargeTime;

    @Column(name = "prepaid_amount", nullable = false)
    private BigDecimal prepaidAmount = BigDecimal.ZERO;

    @Column(name = "status", nullable = false, columnDefinition = "ENUM('在院','已出院')")
    private String status = "在院";

    @ManyToOne
    @JoinColumn(name = "patient_id", insertable = false, updatable = false)
    private Patient patient;

    @ManyToOne
    @JoinColumn(name = "doctor_id", insertable = false, updatable = false)
    private Doctor doctor;

    @ManyToOne
    @JoinColumn(name = "ward_id", insertable = false, updatable = false)
    private Ward ward;

    @ManyToOne
    @JoinColumn(name = "dept_id", insertable = false, updatable = false)
    private Department department;

    public InpatientRecord() {}
    public String getRecordId() { return recordId; }
    public void setRecordId(String recordId) { this.recordId = recordId; }
    public String getPatientId() { return patientId; }
    public void setPatientId(String patientId) { this.patientId = patientId; }
    public String getDoctorId() { return doctorId; }
    public void setDoctorId(String doctorId) { this.doctorId = doctorId; }
    public String getWardId() { return wardId; }
    public void setWardId(String wardId) { this.wardId = wardId; }
    public String getBedNo() { return bedNo; }
    public void setBedNo(String bedNo) { this.bedNo = bedNo; }
    public String getDeptId() { return deptId; }
    public void setDeptId(String deptId) { this.deptId = deptId; }
    public LocalDateTime getAdmissionTime() { return admissionTime; }
    public void setAdmissionTime(LocalDateTime admissionTime) { this.admissionTime = admissionTime; }
    public LocalDateTime getDischargeTime() { return dischargeTime; }
    public void setDischargeTime(LocalDateTime dischargeTime) { this.dischargeTime = dischargeTime; }
    public BigDecimal getPrepaidAmount() { return prepaidAmount; }
    public void setPrepaidAmount(BigDecimal prepaidAmount) { this.prepaidAmount = prepaidAmount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public Patient getPatient() { return patient; }
    public void setPatient(Patient patient) { this.patient = patient; }
    public Doctor getDoctor() { return doctor; }
    public void setDoctor(Doctor doctor) { this.doctor = doctor; }
    public Ward getWard() { return ward; }
    public void setWard(Ward ward) { this.ward = ward; }
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
}
