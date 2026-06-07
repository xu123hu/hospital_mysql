package cn.edu.scnu.repository;

import cn.edu.scnu.entity.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrescriptionRepository extends JpaRepository<Prescription, String> {
    Prescription findByRegistrationId(String registrationId);
}
