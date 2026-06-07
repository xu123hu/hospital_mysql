package cn.edu.scnu.controller;

import cn.edu.scnu.entity.*;
import cn.edu.scnu.service.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.time.LocalDate;

@Controller
@RequestMapping("/patient")
public class PatientController {
    @Autowired private PatientService patientService;
    @Autowired private DepartmentService departmentService;
    @Autowired private DoctorService doctorService;
    @Autowired private ScheduleService scheduleService;
    @Autowired private RegistrationService registrationService;
    @Autowired private PrescriptionService prescriptionService;
    @Autowired private InpatientService inpatientService;

    @GetMapping("/login")
    public String loginPage() { return "patient/login"; }

    @PostMapping("/login")
    public String login(@RequestParam String username, @RequestParam String password,
                        HttpSession session, Model model) {
        Patient patient = patientService.login(username, password);
        if (patient != null) {
            session.setAttribute("patient", patient);
            return "redirect:/patient/appointment";
        }
        model.addAttribute("error", "用户名或密码错误");
        return "patient/login";
    }

    @GetMapping("/register")
    public String registerPage() { return "patient/register"; }

    @PostMapping("/register")
    public String register(@ModelAttribute Patient patient, RedirectAttributes ra) {
        try {
            if (patientService.findByUsername(patient.getUsername()) != null) {
                ra.addFlashAttribute("error", "用户名已存在");
                return "redirect:/patient/register";
            }
            String id = "P" + String.format("%09d", (int)(System.currentTimeMillis() % 1000000000));
            patient.setPatientId(id);
            patientService.save(patient);
            ra.addFlashAttribute("success", "注册成功，请登录");
            return "redirect:/patient/login";
        } catch (Exception e) {
            ra.addFlashAttribute("error", "注册失败: " + e.getMessage());
            return "redirect:/patient/register";
        }
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/patient/login";
    }

    @GetMapping("/appointment")
    public String appointmentPage(HttpSession session, Model model) {
        Patient patient = (Patient) session.getAttribute("patient");
        if (patient == null) return "redirect:/patient/login";
        model.addAttribute("departments", departmentService.findAll());
        model.addAttribute("title", "门诊挂号");
        return "patient/appointment";
    }

    @GetMapping("/appointment/doctors")
    public String selectDoctor(@RequestParam String deptId, HttpSession session, Model model) {
        Patient patient = (Patient) session.getAttribute("patient");
        if (patient == null) return "redirect:/patient/login";
        model.addAttribute("doctors", doctorService.findByDeptId(deptId));
        model.addAttribute("schedules", scheduleService.findOutpatientSchedules(LocalDate.now()));
        model.addAttribute("deptId", deptId);
        model.addAttribute("title", "选择医生");
        return "patient/select-doctor";
    }

    @GetMapping("/appointment/confirm")
    public String confirmAppointment(@RequestParam String doctorId, @RequestParam String deptId,
                                      HttpSession session, RedirectAttributes ra) {
        Patient patient = (Patient) session.getAttribute("patient");
        if (patient == null) return "redirect:/patient/login";
        try {
            registrationService.register(patient.getPatientId(), doctorId, deptId);
            ra.addFlashAttribute("success", "挂号成功！");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "挂号失败: " + e.getMessage());
        }
        return "redirect:/patient/records";
    }

    @GetMapping("/records")
    public String records(HttpSession session, Model model) {
        Patient patient = (Patient) session.getAttribute("patient");
        if (patient == null) return "redirect:/patient/login";
        model.addAttribute("registrations", registrationService.findByPatientId(patient.getPatientId()));
        model.addAttribute("title", "就诊记录");
        return "patient/records";
    }

    @GetMapping("/payments")
    public String payments(HttpSession session, Model model) {
        Patient patient = (Patient) session.getAttribute("patient");
        if (patient == null) return "redirect:/patient/login";
        model.addAttribute("registrations", registrationService.findByPatientId(patient.getPatientId()));
        model.addAttribute("title", "缴费管理");
        return "patient/payments";
    }

    @GetMapping("/pay/{registId}")
    public String pay(@PathVariable String registId, HttpSession session, RedirectAttributes ra) {
        Patient patient = (Patient) session.getAttribute("patient");
        if (patient == null) return "redirect:/patient/login";
        try {
            // Find prescription by registration ID
            Prescription prescription = prescriptionService.findByRegistrationId(registId);
            if (prescription != null) {
                Payment payment = prescriptionService.getPayment(prescription.getPrescriptionId());
                if (payment != null && "未支付".equals(payment.getPaymentStatus())) {
                    prescriptionService.processPayment(payment.getPaymentId());
                    ra.addFlashAttribute("success", "缴费成功！");
                } else {
                    ra.addFlashAttribute("error", "该处方已缴费或不存在");
                }
            } else {
                ra.addFlashAttribute("error", "未找到对应处方，请先等待医生开具处方");
            }
        } catch (Exception e) {
            ra.addFlashAttribute("error", "缴费失败: " + e.getMessage());
        }
        return "redirect:/patient/payments";
    }
}
