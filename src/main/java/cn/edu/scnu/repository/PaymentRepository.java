package cn.edu.scnu.repository;

import cn.edu.scnu.entity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PaymentRepository extends JpaRepository<Payment, String> {
    Payment findByPrescriptionId(String prescriptionId);
    List<Payment> findByPaymentStatus(String paymentStatus);
}
