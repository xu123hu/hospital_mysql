package cn.edu.scnu.repository;

import cn.edu.scnu.entity.Schedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface ScheduleRepository extends JpaRepository<Schedule, String> {
    List<Schedule> findByDoctorIdAndScheduleDate(String doctorId, LocalDate scheduleDate);
    List<Schedule> findByDoctorId(String doctorId);
    List<Schedule> findByScheduleDateAndTimeSlotAndScheduleType(LocalDate date, String timeSlot, String scheduleType);
    List<Schedule> findByScheduleDateAndScheduleType(LocalDate date, String scheduleType);
}
