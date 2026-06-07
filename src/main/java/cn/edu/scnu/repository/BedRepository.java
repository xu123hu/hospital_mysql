package cn.edu.scnu.repository;

import cn.edu.scnu.entity.Bed;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface BedRepository extends JpaRepository<Bed, String> {
    List<Bed> findByWardIdAndBedStatus(String wardId, String bedStatus);
    List<Bed> findByWardId(String wardId);
    Bed findByWardIdAndBedNo(String wardId, String bedNo);
}
