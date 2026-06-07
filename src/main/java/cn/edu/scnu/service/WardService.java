package cn.edu.scnu.service;

import cn.edu.scnu.entity.*;
import cn.edu.scnu.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Optional;

@Service
public class WardService {
    @Autowired private WardRepository wardRepository;
    @Autowired private BedRepository bedRepository;

    public List<Ward> findAll() { return wardRepository.findAll(); }
    public Optional<Ward> findById(String id) { return wardRepository.findById(id); }
    public void save(Ward ward) { wardRepository.save(ward); }
    public void deleteById(String id) { wardRepository.deleteById(id); }
    public List<Ward> findByDeptId(String deptId) { return wardRepository.findByDeptId(deptId); }

    public List<Bed> findBedsByWard(String wardId) { return bedRepository.findByWardId(wardId); }
    public List<Bed> findFreeBeds(String wardId) { return bedRepository.findByWardIdAndBedStatus(wardId, "空闲"); }

    public void saveBed(Bed bed) { bedRepository.save(bed); }
    public void deleteBed(String wardId, String bedNo) {
        Bed bed = bedRepository.findByWardIdAndBedNo(wardId, bedNo);
        if (bed != null) bedRepository.delete(bed);
    }

    @Transactional
    public void occupyBed(String wardId, String bedNo) {
        Bed bed = bedRepository.findByWardIdAndBedNo(wardId, bedNo);
        if (bed != null) {
            bed.setBedStatus("已占用");
            bedRepository.save(bed);
        }
    }

    @Transactional
    public void releaseBed(String wardId, String bedNo) {
        Bed bed = bedRepository.findByWardIdAndBedNo(wardId, bedNo);
        if (bed != null) {
            bed.setBedStatus("空闲");
            bedRepository.save(bed);
        }
    }
}
