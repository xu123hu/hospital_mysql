package cn.edu.scnu.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "inpatient_cost")
public class InpatientCost {
    @Id
    @Column(name = "cost_id", length = 14)
    private String costId;

    @Column(name = "record_id", nullable = false, length = 12)
    private String recordId;

    @Column(name = "cost_date", nullable = false)
    private LocalDate costDate;

    @Column(name = "bed_fee", nullable = false)
    private BigDecimal bedFee = BigDecimal.ZERO;

    @Column(name = "medicine_fee", nullable = false)
    private BigDecimal medicineFee = BigDecimal.ZERO;

    @Column(name = "consultation_fee", nullable = false)
    private BigDecimal consultationFee = BigDecimal.ZERO;

    @ManyToOne
    @JoinColumn(name = "record_id", insertable = false, updatable = false)
    private InpatientRecord inpatientRecord;

    public InpatientCost() {}
    public String getCostId() { return costId; }
    public void setCostId(String costId) { this.costId = costId; }
    public String getRecordId() { return recordId; }
    public void setRecordId(String recordId) { this.recordId = recordId; }
    public LocalDate getCostDate() { return costDate; }
    public void setCostDate(LocalDate costDate) { this.costDate = costDate; }
    public BigDecimal getBedFee() { return bedFee; }
    public void setBedFee(BigDecimal bedFee) { this.bedFee = bedFee; }
    public BigDecimal getMedicineFee() { return medicineFee; }
    public void setMedicineFee(BigDecimal medicineFee) { this.medicineFee = medicineFee; }
    public BigDecimal getConsultationFee() { return consultationFee; }
    public void setConsultationFee(BigDecimal consultationFee) { this.consultationFee = consultationFee; }
    public InpatientRecord getInpatientRecord() { return inpatientRecord; }
    public void setInpatientRecord(InpatientRecord inpatientRecord) { this.inpatientRecord = inpatientRecord; }
}
