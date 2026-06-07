package cn.edu.scnu.repository;

import cn.edu.scnu.entity.Medicine;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface MedicineRepository extends JpaRepository<Medicine, String> {
    List<Medicine> findByStockQuantityGreaterThan(Integer min);
}
