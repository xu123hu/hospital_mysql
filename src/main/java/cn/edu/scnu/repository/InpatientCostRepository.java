package cn.edu.scnu.repository;

import cn.edu.scnu.entity.InpatientCost;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface InpatientCostRepository extends JpaRepository<InpatientCost, String> {
    List<InpatientCost> findByRecordIdOrderByCostDate(String recordId);
}
