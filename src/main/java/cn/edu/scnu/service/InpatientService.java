package cn.edu.scnu.service;

import cn.edu.scnu.entity.*;
import cn.edu.scnu.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Service
public class InpatientService {
    @Autowired private InpatientRecordRepository inpatientRecordRepository;
    @Autowired private DailyTreatmentRepository dailyTreatmentRepository;
    @Autowired private InpatientCostRepository inpatientCostRepository;
    @Autowired private BedRepository bedRepository;
    @Autowired private WardRepository wardRepository;

    public List<InpatientRecord> findAll() { return inpatientRecordRepository.findAll(); }
    public Optional<InpatientRecord> findById(String id) { return inpatientRecordRepository.findById(id); }
    public List<InpatientRecord> findByPatientId(String patientId) { return inpatientRecordRepository.findByPatientId(patientId); }
    public List<InpatientRecord> findByDoctorId(String doctorId) { return inpatientRecordRepository.findByDoctorId(doctorId); }
    public List<InpatientRecord> findActive() { return inpatientRecordRepository.findByStatus("在院"); }
    public List<InpatientRecord> findByDeptId(String deptId) { return inpatientRecordRepository.findByDeptId(deptId); }

    @Transactional
    public InpatientRecord admit(String patientId, String doctorId, String wardId, String bedNo,
                                  String deptId, BigDecimal prepaidAmount) {
        String prefix = "INP" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        long count = inpatientRecordRepository.count();
        String recordId = String.format("%s%04d", prefix, (count + 1) % 10000);

        InpatientRecord record = new InpatientRecord();
        record.setRecordId(recordId);
        record.setPatientId(patientId);
        record.setDoctorId(doctorId);
        record.setWardId(wardId);
        record.setBedNo(bedNo);
        record.setDeptId(deptId);
        record.setAdmissionTime(LocalDateTime.now());
        record.setPrepaidAmount(prepaidAmount);
        record.setStatus("在院");

        inpatientRecordRepository.save(record);

        // Occupy bed
        Bed bed = bedRepository.findByWardIdAndBedNo(wardId, bedNo);
        if (bed != null) {
            bed.setBedStatus("已占用");
            bedRepository.save(bed);
        }

        return record;
    }

    @Transactional
    public void discharge(String recordId) {
        inpatientRecordRepository.findById(recordId).ifPresent(record -> {
            record.setDischargeTime(LocalDateTime.now());
            record.setStatus("已出院");
            inpatientRecordRepository.save(record);

            // Release bed
            Bed bed = bedRepository.findByWardIdAndBedNo(record.getWardId(), record.getBedNo());
            if (bed != null) {
                bed.setBedStatus("空闲");
                bedRepository.save(bed);
            }
        });
    }

    // Daily Treatment
    public List<DailyTreatment> getTreatments(String recordId) {
        return dailyTreatmentRepository.findByRecordIdOrderByRecordTimeDesc(recordId);
    }

    @Transactional
    public DailyTreatment addTreatment(String recordId, String symptomDesc, String treatmentPlan) {
        String prefix = "TRT" + System.currentTimeMillis() % 10000000;
        String treatmentId = String.format("%s%05d", prefix, (int)(Math.random() * 10000));

        DailyTreatment treatment = new DailyTreatment();
        treatment.setTreatmentId(treatmentId);
        treatment.setRecordId(recordId);
        treatment.setRecordTime(LocalDateTime.now());
        treatment.setSymptomDesc(symptomDesc);
        treatment.setTreatmentPlan(treatmentPlan);

        dailyTreatmentRepository.save(treatment);

        // Create daily cost
        InpatientRecord record = inpatientRecordRepository.findById(recordId).orElse(null);
        if (record != null) {
            Ward ward = wardRepository.findById(record.getWardId()).orElse(null);
            BigDecimal bedFee = ward != null ? ward.getDailyRate() : BigDecimal.ZERO;

            String costPrefix = "CST" + System.currentTimeMillis() % 10000000;
            String costId = String.format("%s%05d", costPrefix, (int)(Math.random() * 10000));

            InpatientCost cost = new InpatientCost();
            cost.setCostId(costId);
            cost.setRecordId(recordId);
            cost.setCostDate(LocalDate.now());
            cost.setBedFee(bedFee);
            cost.setMedicineFee(BigDecimal.ZERO);
            cost.setConsultationFee(BigDecimal.ZERO);

            inpatientCostRepository.save(cost);
        }

        return treatment;
    }

    // Costs
    public List<InpatientCost> getCosts(String recordId) {
        return inpatientCostRepository.findByRecordIdOrderByCostDate(recordId);
    }

    public BigDecimal getTotalCost(String recordId) {
        List<InpatientCost> costs = inpatientCostRepository.findByRecordIdOrderByCostDate(recordId);
        return costs.stream()
                .map(c -> c.getBedFee().add(c.getMedicineFee()).add(c.getConsultationFee()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
