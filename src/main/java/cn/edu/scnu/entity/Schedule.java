package cn.edu.scnu.entity;

import jakarta.persistence.*;
import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "schedule")
@IdClass(Schedule.ScheduleId.class)
public class Schedule {
    @Id
    @Column(name = "doctor_id", length = 8)
    private String doctorId;

    @Id
    @Column(name = "schedule_date")
    private LocalDate scheduleDate;

    @Id
    @Column(name = "time_slot", columnDefinition = "ENUM('上午','下午')")
    private String timeSlot;

    @Column(name = "schedule_type", nullable = false, columnDefinition = "ENUM('门诊坐诊','住院巡诊')")
    private String scheduleType;

    @ManyToOne
    @JoinColumn(name = "doctor_id", insertable = false, updatable = false)
    private Doctor doctor;

    public static class ScheduleId implements Serializable {
        private String doctorId;
        private LocalDate scheduleDate;
        private String timeSlot;
        public ScheduleId() {}
        public ScheduleId(String doctorId, LocalDate scheduleDate, String timeSlot) {
            this.doctorId = doctorId; this.scheduleDate = scheduleDate; this.timeSlot = timeSlot;
        }
        public String getDoctorId() { return doctorId; }
        public void setDoctorId(String doctorId) { this.doctorId = doctorId; }
        public LocalDate getScheduleDate() { return scheduleDate; }
        public void setScheduleDate(LocalDate scheduleDate) { this.scheduleDate = scheduleDate; }
        public String getTimeSlot() { return timeSlot; }
        public void setTimeSlot(String timeSlot) { this.timeSlot = timeSlot; }
    }

    public Schedule() {}
    public String getDoctorId() { return doctorId; }
    public void setDoctorId(String doctorId) { this.doctorId = doctorId; }
    public LocalDate getScheduleDate() { return scheduleDate; }
    public void setScheduleDate(LocalDate scheduleDate) { this.scheduleDate = scheduleDate; }
    public String getTimeSlot() { return timeSlot; }
    public void setTimeSlot(String timeSlot) { this.timeSlot = timeSlot; }
    public String getScheduleType() { return scheduleType; }
    public void setScheduleType(String scheduleType) { this.scheduleType = scheduleType; }
    public Doctor getDoctor() { return doctor; }
    public void setDoctor(Doctor doctor) { this.doctor = doctor; }
}
