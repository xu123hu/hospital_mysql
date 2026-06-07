package cn.edu.scnu.repository;

import cn.edu.scnu.entity.InpatientRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface InpatientRecordRepository extends JpaRepository<InpatientRecord, String> {
    List<InpatientRecord> findByPatientId(String patientId);
    List<InpatientRecord> findByDoctorId(String doctorId);
    List<InpatientRecord> findByStatus(String status);
    List<InpatientRecord> findByDeptId(String deptId);
}
