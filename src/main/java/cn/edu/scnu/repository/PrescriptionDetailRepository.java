package cn.edu.scnu.repository;

import cn.edu.scnu.entity.PrescriptionDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PrescriptionDetailRepository extends JpaRepository<PrescriptionDetail, String> {
    List<PrescriptionDetail> findByPrescriptionId(String prescriptionId);
}
