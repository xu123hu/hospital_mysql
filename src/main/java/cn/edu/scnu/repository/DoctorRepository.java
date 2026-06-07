package cn.edu.scnu.repository;

import cn.edu.scnu.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface DoctorRepository extends JpaRepository<Doctor, String> {
    List<Doctor> findByDeptId(String deptId);
    Doctor findByDoctorIdAndPassword(String doctorId, String password);
}
