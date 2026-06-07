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
public class RegistrationService {
    @Autowired private RegistrationRepository registrationRepository;
    @Autowired private DoctorRepository doctorRepository;
    @Autowired private PatientRepository patientRepository;
    @Autowired private ScheduleRepository scheduleRepository;

    public List<Registration> findAll() { return registrationRepository.findAll(); }
    public Optional<Registration> findById(String id) { return registrationRepository.findById(id); }
    public List<Registration> findByPatientId(String patientId) { return registrationRepository.findByPatientId(patientId); }
    public List<Registration> findByDoctorIdAndStatus(String doctorId, String status) {
        return registrationRepository.findByDoctorIdAndStatus(doctorId, status);
    }
    public List<Registration> findByDoctorId(String doctorId) {
        return registrationRepository.findByDoctorId(doctorId);
    }

    @Transactional
    public Registration register(String patientId, String doctorId, String deptId) {
        String prefix = "REG" + LocalDate.now().format(DateTimeFormatter.ofPattern("yyyyMMdd"));
        long count = registrationRepository.count();
        String registrationId = String.format("%s%04d", prefix, (count + 1) % 10000);

        Registration reg = new Registration();
        reg.setRegistrationId(registrationId);
        reg.setPatientId(patientId);
        reg.setDoctorId(doctorId);
        reg.setDeptId(deptId);
        reg.setRegistrationTime(LocalDateTime.now());
        reg.setSequenceNo(1);
        reg.setStatus("已挂号");

        return registrationRepository.save(reg);
    }

    public void updateStatus(String registrationId, String status) {
        registrationRepository.findById(registrationId).ifPresent(reg -> {
            reg.setStatus(status);
            registrationRepository.save(reg);
        });
    }
}
