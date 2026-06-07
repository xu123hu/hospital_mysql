package cn.edu.scnu.service;

import cn.edu.scnu.entity.Patient;
import cn.edu.scnu.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class PatientService {
    @Autowired private PatientRepository patientRepository;

    public List<Patient> findAll() { return patientRepository.findAll(); }
    public Optional<Patient> findById(String id) { return patientRepository.findById(id); }
    public void save(Patient patient) { patientRepository.save(patient); }
    public void deleteById(String id) { patientRepository.deleteById(id); }
    public Patient login(String username, String password) {
        return patientRepository.findByUsernameAndPassword(username, password);
    }
    public Patient findByUsername(String username) { return patientRepository.findByUsername(username); }
}
