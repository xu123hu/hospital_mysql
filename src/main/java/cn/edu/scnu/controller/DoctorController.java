package cn.edu.scnu.controller;

import cn.edu.scnu.entity.*;
import cn.edu.scnu.service.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import java.math.BigDecimal;

@Controller
@RequestMapping("/doctor")
public class DoctorController {
    @Autowired private DoctorService doctorService;
    @Autowired private ScheduleService scheduleService;
    @Autowired private RegistrationService registrationService;
    @Autowired private PrescriptionService prescriptionService;
    @Autowired private MedicineService medicineService;
    @Autowired private InpatientService inpatientService;

    @GetMapping("/login")
    public String loginPage() { return "doctor/login"; }

    @PostMapping("/login")
    public String login(@RequestParam String doctorId, @RequestParam String password,
                        HttpSession session, Model model, RedirectAttributes ra) {
        Doctor doctor = doctorService.login(doctorId, password);
        if (doctor != null) {
            session.setAttribute("doctor", doctor);
            return "redirect:/doctor/schedule";
        }
        model.addAttribute("error", "工号或密码错误");
        return "doctor/login";
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/doctor/login";
    }

    @GetMapping("/schedule")
    public String schedule(HttpSession session, Model model) {
        Doctor doctor = (Doctor) session.getAttribute("doctor");
        if (doctor == null) return "redirect:/doctor/login";
        model.addAttribute("schedules", scheduleService.findByDoctorId(doctor.getDoctorId()));
        model.addAttribute("title", "我的排班");
        return "doctor/schedule";
    }

    @GetMapping("/patients")
    public String patients(HttpSession session, Model model) {
        Doctor doctor = (Doctor) session.getAttribute("doctor");
        if (doctor == null) return "redirect:/doctor/login";
        model.addAttribute("registrations", registrationService.findByDoctorIdAndStatus(doctor.getDoctorId(), "已挂号"));
        model.addAttribute("title", "待诊病人");
        return "doctor/patients";
    }

    @GetMapping("/prescription/{regId}")
    public String prescriptionForm(@PathVariable String regId, HttpSession session, Model model) {
        Doctor doctor = (Doctor) session.getAttribute("doctor");
        if (doctor == null) return "redirect:/doctor/login";
        model.addAttribute("registration", registrationService.findById(regId).orElse(null));
        model.addAttribute("medicines", medicineService.findInStock());
        model.addAttribute("doctor", doctor);
        model.addAttribute("title", "开具处方");
        return "doctor/prescription";
    }

    @PostMapping("/prescription/create")
    public String createPrescription(@RequestParam String registrationId,
                                     @RequestParam String symptomDesc,
                                     @RequestParam(required = false) String[] medicineIds,
                                     @RequestParam(required = false) Integer[] quantities,
                                     @RequestParam(required = false) String[] usages,
                                     HttpSession session, RedirectAttributes ra) {
        Doctor doctor = (Doctor) session.getAttribute("doctor");
        if (doctor == null) return "redirect:/doctor/login";
        try {
            Prescription pres = prescriptionService.createPrescription(registrationId, symptomDesc, doctor.getConsultationFee());
            if (medicineIds != null) {
                for (int i = 0; i < medicineIds.length; i++) {
                    if (medicineIds[i] != null && !medicineIds[i].isEmpty() && quantities[i] != null && quantities[i] > 0) {
                        prescriptionService.addDetail(pres.getPrescriptionId(), medicineIds[i], quantities[i],
                                usages != null && i < usages.length ? usages[i] : "遵医嘱");
                    }
                }
            }
            prescriptionService.createPayment(pres.getPrescriptionId());
            ra.addFlashAttribute("success", "处方开具成功");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "开具失败: " + e.getMessage());
        }
        return "redirect:/doctor/patients";
    }

    @GetMapping("/daily-treatment")
    public String dailyTreatmentList(HttpSession session, Model model) {
        Doctor doctor = (Doctor) session.getAttribute("doctor");
        if (doctor == null) return "redirect:/doctor/login";
        model.addAttribute("records", inpatientService.findByDoctorId(doctor.getDoctorId()));
        model.addAttribute("title", "住院病人管理");
        return "doctor/daily-treatment-list";
    }

    @GetMapping("/daily-treatment/{recordId}")
    public String dailyTreatmentForm(@PathVariable String recordId, HttpSession session, Model model) {
        Doctor doctor = (Doctor) session.getAttribute("doctor");
        if (doctor == null) return "redirect:/doctor/login";
        model.addAttribute("record", inpatientService.findById(recordId).orElse(null));
        model.addAttribute("treatments", inpatientService.getTreatments(recordId));
        model.addAttribute("title", "录入诊疗记录");
        return "doctor/daily-treatment";
    }

    @PostMapping("/daily-treatment/save")
    public String saveDailyTreatment(@RequestParam String recordId,
                                     @RequestParam String symptomDesc,
                                     @RequestParam String treatmentPlan,
                                     HttpSession session, RedirectAttributes ra) {
        Doctor doctor = (Doctor) session.getAttribute("doctor");
        if (doctor == null) return "redirect:/doctor/login";
        try {
            inpatientService.addTreatment(recordId, symptomDesc, treatmentPlan);
            ra.addFlashAttribute("success", "诊疗记录保存成功");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "保存失败: " + e.getMessage());
        }
        return "redirect:/doctor/daily-treatment/" + recordId;
    }
}
