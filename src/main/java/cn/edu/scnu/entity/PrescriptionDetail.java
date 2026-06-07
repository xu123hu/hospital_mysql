package cn.edu.scnu.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "prescription_detail")
public class PrescriptionDetail {
    @Id
    @Column(name = "detail_id", length = 14)
    private String detailId;

    @Column(name = "prescription_id", nullable = false, length = 12)
    private String prescriptionId;

    @Column(name = "medicine_id", nullable = false, length = 8)
    private String medicineId;

    @Column(name = "quantity", nullable = false)
    private Integer quantity;

    @Column(name = "unit_price", nullable = false)
    private BigDecimal unitPrice;

    @Column(name = "`usage`", nullable = false, length = 100)
    private String usage;

    @ManyToOne
    @JoinColumn(name = "prescription_id", insertable = false, updatable = false)
    private Prescription prescription;

    @ManyToOne
    @JoinColumn(name = "medicine_id", insertable = false, updatable = false)
    private Medicine medicine;

    public PrescriptionDetail() {}
    public String getDetailId() { return detailId; }
    public void setDetailId(String detailId) { this.detailId = detailId; }
    public String getPrescriptionId() { return prescriptionId; }
    public void setPrescriptionId(String prescriptionId) { this.prescriptionId = prescriptionId; }
    public String getMedicineId() { return medicineId; }
    public void setMedicineId(String medicineId) { this.medicineId = medicineId; }
    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }
    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }
    public String getUsage() { return usage; }
    public void setUsage(String usage) { this.usage = usage; }
    public Prescription getPrescription() { return prescription; }
    public void setPrescription(Prescription prescription) { this.prescription = prescription; }
    public Medicine getMedicine() { return medicine; }
    public void setMedicine(Medicine medicine) { this.medicine = medicine; }
}
