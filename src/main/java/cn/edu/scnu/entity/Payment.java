package cn.edu.scnu.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "payment")
public class Payment {
    @Id
    @Column(name = "payment_id", length = 14)
    private String paymentId;

    @Column(name = "prescription_id", nullable = false, unique = true, length = 12)
    private String prescriptionId;

    @Column(name = "amount", nullable = false)
    private BigDecimal amount;

    @Column(name = "payment_time", nullable = false)
    private LocalDateTime paymentTime = LocalDateTime.now();

    @Column(name = "payment_status", nullable = false, columnDefinition = "ENUM('未支付','已支付','已退款')")
    private String paymentStatus = "未支付";

    @Column(name = "payment_type", nullable = false, columnDefinition = "ENUM('门诊缴费','住院预缴','出院结算')")
    private String paymentType;

    @ManyToOne
    @JoinColumn(name = "prescription_id", insertable = false, updatable = false)
    private Prescription prescription;

    public Payment() {}
    public String getPaymentId() { return paymentId; }
    public void setPaymentId(String paymentId) { this.paymentId = paymentId; }
    public String getPrescriptionId() { return prescriptionId; }
    public void setPrescriptionId(String prescriptionId) { this.prescriptionId = prescriptionId; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public LocalDateTime getPaymentTime() { return paymentTime; }
    public void setPaymentTime(LocalDateTime paymentTime) { this.paymentTime = paymentTime; }
    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
    public String getPaymentType() { return paymentType; }
    public void setPaymentType(String paymentType) { this.paymentType = paymentType; }
    public Prescription getPrescription() { return prescription; }
    public void setPrescription(Prescription prescription) { this.prescription = prescription; }
}
