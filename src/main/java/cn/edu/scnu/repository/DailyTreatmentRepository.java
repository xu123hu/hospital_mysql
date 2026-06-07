package cn.edu.scnu.repository;

import cn.edu.scnu.entity.DailyTreatment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DailyTreatmentRepository extends JpaRepository<DailyTreatment, String> {
    List<DailyTreatment> findByRecordIdOrderByRecordTimeDesc(String recordId);
}
