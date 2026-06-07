package cn.edu.scnu.service;

import cn.edu.scnu.entity.Medicine;
import cn.edu.scnu.repository.MedicineRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MedicineService {
    @Autowired private MedicineRepository medicineRepository;

    public List<Medicine> findAll() { return medicineRepository.findAll(); }
    public Optional<Medicine> findById(String id) { return medicineRepository.findById(id); }
    public void save(Medicine medicine) { medicineRepository.save(medicine); }
    public void deleteById(String id) { medicineRepository.deleteById(id); }
    public List<Medicine> findInStock() { return medicineRepository.findByStockQuantityGreaterThan(0); }
}
