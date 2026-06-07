package cn.edu.scnu.repository;

import cn.edu.scnu.entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<Patient, String> {
    Patient findByUsernameAndPassword(String username, String password);
    Patient findByUsername(String username);
}
