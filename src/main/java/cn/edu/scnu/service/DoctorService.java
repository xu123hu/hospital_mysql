package cn.edu.scnu.service;

import cn.edu.scnu.entity.Doctor;
import cn.edu.scnu.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {
    @Autowired private DoctorRepository doctorRepository;

    public List<Doctor> findAll() { return doctorRepository.findAll(); }
    public Optional<Doctor> findById(String id) { return doctorRepository.findById(id); }
    public void save(Doctor doctor) { doctorRepository.save(doctor); }
    public void deleteById(String id) { doctorRepository.deleteById(id); }
    public List<Doctor> findByDeptId(String deptId) { return doctorRepository.findByDeptId(deptId); }
    public Doctor login(String doctorId, String password) {
        return doctorRepository.findByDoctorIdAndPassword(doctorId, password);
    }
}
