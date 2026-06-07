package cn.edu.scnu.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "daily_treatment")
public class DailyTreatment {
    @Id
    @Column(name = "treatment_id", length = 14)
    private String treatmentId;

    @Column(name = "record_id", nullable = false, length = 12)
    private String recordId;

    @Column(name = "record_time", nullable = false)
    private LocalDateTime recordTime = LocalDateTime.now();

    @Column(name = "symptom_desc", nullable = false, columnDefinition = "TEXT")
    private String symptomDesc;

    @Column(name = "treatment_plan", nullable = false, columnDefinition = "TEXT")
    private String treatmentPlan;

    @ManyToOne
    @JoinColumn(name = "record_id", insertable = false, updatable = false)
    private InpatientRecord inpatientRecord;

    public DailyTreatment() {}
    public String getTreatmentId() { return treatmentId; }
    public void setTreatmentId(String treatmentId) { this.treatmentId = treatmentId; }
    public String getRecordId() { return recordId; }
    public void setRecordId(String recordId) { this.recordId = recordId; }
    public LocalDateTime getRecordTime() { return recordTime; }
    public void setRecordTime(LocalDateTime recordTime) { this.recordTime = recordTime; }
    public String getSymptomDesc() { return symptomDesc; }
    public void setSymptomDesc(String symptomDesc) { this.symptomDesc = symptomDesc; }
    public String getTreatmentPlan() { return treatmentPlan; }
    public void setTreatmentPlan(String treatmentPlan) { this.treatmentPlan = treatmentPlan; }
    public InpatientRecord getInpatientRecord() { return inpatientRecord; }
    public void setInpatientRecord(InpatientRecord inpatientRecord) { this.inpatientRecord = inpatientRecord; }
}
