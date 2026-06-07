package cn.edu.scnu.service;

import cn.edu.scnu.entity.Department;
import cn.edu.scnu.repository.DepartmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {
    @Autowired private DepartmentRepository departmentRepository;

    public List<Department> findAll() { return departmentRepository.findAll(); }
    public Optional<Department> findById(String id) { return departmentRepository.findById(id); }
    public void save(Department department) { departmentRepository.save(department); }
    public void deleteById(String id) { departmentRepository.deleteById(id); }
    public List<Department> findByType(String type) { return departmentRepository.findByDeptType(type); }
}
