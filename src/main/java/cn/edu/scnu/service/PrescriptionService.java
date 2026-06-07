package cn.edu.scnu.service;

import cn.edu.scnu.entity.*;
import cn.edu.scnu.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Service
public class PrescriptionService {
    @Autowired private PrescriptionRepository prescriptionRepository;
    @Autowired private PrescriptionDetailRepository detailRepository;
    @Autowired private RegistrationRepository registrationRepository;
    @Autowired private MedicineRepository medicineRepository;
    @Autowired private PaymentRepository paymentRepository;

    public List<Prescription> findAll() { return prescriptionRepository.findAll(); }
    public Optional<Prescription> findById(String id) { return prescriptionRepository.findById(id); }
    public Prescription findByRegistrationId(String regId) { return prescriptionRepository.findByRegistrationId(regId); }

    @Transactional
    public Prescription createPrescription(String registrationId, String symptomDesc, BigDecimal consultationFee) {
        String prefix = "PRS" + LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmm"));
        String prescriptionId = prefix;

        Prescription pres = new Prescription();
        pres.setPrescriptionId(prescriptionId);
        pres.setRegistrationId(registrationId);
        pres.setSymptomDesc(symptomDesc);
        pres.setIssueTime(LocalDateTime.now());
        pres.setConsultationFee(consultationFee);

        prescriptionRepository.save(pres);

        // Update registration status
        registrationRepository.findById(registrationId).ifPresent(reg -> {
            reg.setStatus("已就诊");
            registrationRepository.save(reg);
        });

        return pres;
    }

    @Transactional
    public void addDetail(String prescriptionId, String medicineId, Integer quantity, String usage) {
        Medicine medicine = medicineRepository.findById(medicineId).orElse(null);
        if (medicine == null || medicine.getStockQuantity() < quantity) return;

        String prefix = "PDT" + System.currentTimeMillis() % 10000000;
        String detailId = String.format("%s%05d", prefix, (int)(Math.random() * 10000));

        PrescriptionDetail detail = new PrescriptionDetail();
        detail.setDetailId(detailId);
        detail.setPrescriptionId(prescriptionId);
        detail.setMedicineId(medicineId);
        detail.setQuantity(quantity);
        detail.setUnitPrice(medicine.getUnitPrice());
        detail.setUsage(usage);

        detailRepository.save(detail);
    }

    public List<PrescriptionDetail> getDetails(String prescriptionId) {
        return detailRepository.findByPrescriptionId(prescriptionId);
    }

    @Transactional
    public Payment createPayment(String prescriptionId) {
        String prefix = "PAY" + System.currentTimeMillis() % 10000000;
        String paymentId = String.format("%s%05d", prefix, (int)(Math.random() * 10000));

        // Calculate total
        List<PrescriptionDetail> details = detailRepository.findByPrescriptionId(prescriptionId);
        Prescription pres = prescriptionRepository.findById(prescriptionId).orElse(null);
        if (pres == null) return null;

        BigDecimal total = pres.getConsultationFee();
        for (PrescriptionDetail d : details) {
            total = total.add(d.getUnitPrice().multiply(BigDecimal.valueOf(d.getQuantity())));
        }

        Payment payment = new Payment();
        payment.setPaymentId(paymentId);
        payment.setPrescriptionId(prescriptionId);
        payment.setAmount(total);
        payment.setPaymentTime(LocalDateTime.now());
        payment.setPaymentStatus("未支付");
        payment.setPaymentType("门诊缴费");

        return paymentRepository.save(payment);
    }

    @Transactional
    public void processPayment(String paymentId) {
        paymentRepository.findById(paymentId).ifPresent(payment -> {
            payment.setPaymentStatus("已支付");
            payment.setPaymentTime(LocalDateTime.now());
            paymentRepository.save(payment);

            // Deduct stock
            List<PrescriptionDetail> details = detailRepository.findByPrescriptionId(payment.getPrescriptionId());
            for (PrescriptionDetail d : details) {
                medicineRepository.findById(d.getMedicineId()).ifPresent(med -> {
                    med.setStockQuantity(med.getStockQuantity() - d.getQuantity());
                    medicineRepository.save(med);
                });
            }
        });
    }

    public Payment getPayment(String prescriptionId) {
        return paymentRepository.findByPrescriptionId(prescriptionId);
    }

    public List<Payment> getUnpaidPayments() {
        return paymentRepository.findByPaymentStatus("未支付");
    }
}
