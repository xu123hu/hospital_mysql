package cn.edu.scnu.repository;

import cn.edu.scnu.entity.Registration;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface RegistrationRepository extends JpaRepository<Registration, String> {
    List<Registration> findByPatientId(String patientId);
    List<Registration> findByDoctorIdAndStatus(String doctorId, String status);
    List<Registration> findByDoctorId(String doctorId);
}
