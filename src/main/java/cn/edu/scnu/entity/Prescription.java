package cn.edu.scnu.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "prescription")
public class Prescription {
    @Id
    @Column(name = "prescription_id", length = 12)
    private String prescriptionId;

    @Column(name = "registration_id", nullable = false, unique = true, length = 12)
    private String registrationId;

    @Column(name = "symptom_desc", nullable = false, columnDefinition = "TEXT")
    private String symptomDesc;

    @Column(name = "issue_time", nullable = false)
    private LocalDateTime issueTime = LocalDateTime.now();

    @Column(name = "consultation_fee", nullable = false)
    private BigDecimal consultationFee;

    @ManyToOne
    @JoinColumn(name = "registration_id", insertable = false, updatable = false)
    private Registration registration;

    public Prescription() {}
    public String getPrescriptionId() { return prescriptionId; }
    public void setPrescriptionId(String prescriptionId) { this.prescriptionId = prescriptionId; }
    public String getRegistrationId() { return registrationId; }
    public void setRegistrationId(String registrationId) { this.registrationId = registrationId; }
    public String getSymptomDesc() { return symptomDesc; }
    public void setSymptomDesc(String symptomDesc) { this.symptomDesc = symptomDesc; }
    public LocalDateTime getIssueTime() { return issueTime; }
    public void setIssueTime(LocalDateTime issueTime) { this.issueTime = issueTime; }
    public BigDecimal getConsultationFee() { return consultationFee; }
    public void setConsultationFee(BigDecimal consultationFee) { this.consultationFee = consultationFee; }
    public Registration getRegistration() { return registration; }
    public void setRegistration(Registration registration) { this.registration = registration; }
}
