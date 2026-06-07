package cn.edu.scnu.service;

import cn.edu.scnu.entity.Schedule;
import cn.edu.scnu.repository.ScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDate;
import java.util.List;

@Service
public class ScheduleService {
    @Autowired private ScheduleRepository scheduleRepository;

    public List<Schedule> findAll() { return scheduleRepository.findAll(); }
    public void save(Schedule schedule) { scheduleRepository.save(schedule); }
    public void delete(Schedule schedule) { scheduleRepository.delete(schedule); }
    public List<Schedule> findByDoctorId(String doctorId) { return scheduleRepository.findByDoctorId(doctorId); }
    public List<Schedule> findByDoctorIdAndDate(String doctorId, LocalDate date) {
        return scheduleRepository.findByDoctorIdAndScheduleDate(doctorId, date);
    }
    public List<Schedule> findOutpatientSchedules(LocalDate date) {
        return scheduleRepository.findByScheduleDateAndScheduleType(date, "门诊坐诊");
    }
}
