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
import java.time.LocalDate;
import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {
    @Autowired private DepartmentService departmentService;
    @Autowired private DoctorService doctorService;
    @Autowired private MedicineService medicineService;
    @Autowired private ScheduleService scheduleService;
    @Autowired private WardService wardService;
    @Autowired private InpatientService inpatientService;
    @Autowired private RegistrationService registrationService;
    @Autowired private PatientService patientService;

    // ===== 科室管理 =====
    @GetMapping("/departments")
    public String departments(Model model) {
        model.addAttribute("departments", departmentService.findAll());
        model.addAttribute("title", "科室管理");
        return "admin/departments";
    }

    @PostMapping("/departments/add")
    public String addDepartment(@ModelAttribute Department dept, RedirectAttributes ra) {
        try {
            departmentService.save(dept);
            ra.addFlashAttribute("success", "科室添加成功");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "添加失败: " + e.getMessage());
        }
        return "redirect:/admin/departments";
    }

    @GetMapping("/departments/delete/{id}")
    public String deleteDepartment(@PathVariable String id, RedirectAttributes ra) {
        try {
            departmentService.deleteById(id);
            ra.addFlashAttribute("success", "科室删除成功");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "删除失败: " + e.getMessage());
        }
        return "redirect:/admin/departments";
    }

    @PostMapping("/departments/edit")
    public String editDepartment(@ModelAttribute Department dept, RedirectAttributes ra) {
        try {
            departmentService.save(dept);
            ra.addFlashAttribute("success", "科室修改成功");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "修改失败: " + e.getMessage());
        }
        return "redirect:/admin/departments";
    }

    // ===== 医生管理 =====
    @GetMapping("/doctors")
    public String doctors(Model model) {
        model.addAttribute("doctors", doctorService.findAll());
        model.addAttribute("departments", departmentService.findAll());
        model.addAttribute("title", "医生管理");
        return "admin/doctors";
    }

    @PostMapping("/doctors/add")
    public String addDoctor(@ModelAttribute Doctor doctor, RedirectAttributes ra) {
        try {
            doctor.setPassword("123456");
            doctorService.save(doctor);
            ra.addFlashAttribute("success", "医生添加成功");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "添加失败: " + e.getMessage());
        }
        return "redirect:/admin/doctors";
    }

    @GetMapping("/doctors/delete/{id}")
    public String deleteDoctor(@PathVariable String id, RedirectAttributes ra) {
        try {
            doctorService.deleteById(id);
            ra.addFlashAttribute("success", "医生删除成功");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "删除失败: " + e.getMessage());
        }
        return "redirect:/admin/doctors";
    }

    // ===== 药品管理 =====
    @GetMapping("/medicines")
    public String medicines(Model model) {
        model.addAttribute("medicines", medicineService.findAll());
        model.addAttribute("title", "药品管理");
        return "admin/medicines";
    }

    @PostMapping("/medicines/add")
    public String addMedicine(@ModelAttribute Medicine medicine, RedirectAttributes ra) {
        try {
            medicineService.save(medicine);
            ra.addFlashAttribute("success", "药品添加成功");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "添加失败: " + e.getMessage());
        }
        return "redirect:/admin/medicines";
    }

    @GetMapping("/medicines/delete/{id}")
    public String deleteMedicine(@PathVariable String id, RedirectAttributes ra) {
        try {
            medicineService.deleteById(id);
            ra.addFlashAttribute("success", "药品删除成功");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "删除失败: " + e.getMessage());
        }
        return "redirect:/admin/medicines";
    }

    // ===== 排班管理 =====
    @GetMapping("/schedules")
    public String schedules(Model model) {
        model.addAttribute("schedules", scheduleService.findAll());
        model.addAttribute("doctors", doctorService.findAll());
        model.addAttribute("title", "排班管理");
        return "admin/schedules";
    }

    @PostMapping("/schedules/add")
    public String addSchedule(@RequestParam String doctorId, @RequestParam String scheduleDate,
                              @RequestParam String timeSlot, @RequestParam String scheduleType,
                              RedirectAttributes ra) {
        try {
            Schedule s = new Schedule();
            s.setDoctorId(doctorId);
            s.setScheduleDate(LocalDate.parse(scheduleDate));
            s.setTimeSlot(timeSlot);
            s.setScheduleType(scheduleType);
            scheduleService.save(s);
            ra.addFlashAttribute("success", "排班添加成功");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "添加失败: " + e.getMessage());
        }
        return "redirect:/admin/schedules";
    }

    // ===== 病房管理 =====
    @GetMapping("/wards")
    public String wards(Model model) {
        model.addAttribute("wards", wardService.findAll());
        model.addAttribute("departments", departmentService.findAll());
        model.addAttribute("title", "病房管理");
        return "admin/wards";
    }

    @PostMapping("/wards/add")
    public String addWard(@ModelAttribute Ward ward, RedirectAttributes ra) {
        try {
            wardService.save(ward);
            ra.addFlashAttribute("success", "病房添加成功");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "添加失败: " + e.getMessage());
        }
        return "redirect:/admin/wards";
    }

    @GetMapping("/wards/{wardId}/beds")
    public String wardBeds(@PathVariable String wardId, Model model) {
        model.addAttribute("ward", wardService.findById(wardId).orElse(null));
        model.addAttribute("beds", wardService.findBedsByWard(wardId));
        model.addAttribute("title", "病床管理");
        return "admin/beds";
    }

    @PostMapping("/wards/{wardId}/beds/add")
    public String addBed(@PathVariable String wardId, @RequestParam String bedNo, RedirectAttributes ra) {
        try {
            Bed bed = new Bed();
            bed.setWardId(wardId);
            bed.setBedNo(bedNo);
            bed.setBedStatus("空闲");
            wardService.saveBed(bed);
            ra.addFlashAttribute("success", "病床添加成功");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "添加失败: " + e.getMessage());
        }
        return "redirect:/admin/wards/" + wardId + "/beds";
    }

    // ===== 住院管理 =====
    @GetMapping("/inpatient")
    public String inpatientList(Model model) {
        model.addAttribute("activeRecords", inpatientService.findActive());
        model.addAttribute("allRecords", inpatientService.findAll());
        model.addAttribute("departments", departmentService.findAll());
        model.addAttribute("doctors", doctorService.findAll());
        model.addAttribute("wards", wardService.findAll());
        model.addAttribute("patients", patientService.findAll());
        model.addAttribute("title", "住院管理");
        return "admin/inpatient";
    }

    @PostMapping("/inpatient/admit")
    public String admit(@RequestParam String patientId, @RequestParam String doctorId,
                        @RequestParam String wardId, @RequestParam String bedNo,
                        @RequestParam String deptId, @RequestParam BigDecimal prepaidAmount,
                        RedirectAttributes ra) {
        try {
            inpatientService.admit(patientId, doctorId, wardId, bedNo, deptId, prepaidAmount);
            ra.addFlashAttribute("success", "住院登记成功");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "登记失败: " + e.getMessage());
        }
        return "redirect:/admin/inpatient";
    }

    @GetMapping("/inpatient/discharge/{id}")
    public String discharge(@PathVariable String id, RedirectAttributes ra) {
        try {
            inpatientService.discharge(id);
            ra.addFlashAttribute("success", "出院办理成功");
        } catch (Exception e) {
            ra.addFlashAttribute("error", "办理失败: " + e.getMessage());
        }
        return "redirect:/admin/inpatient";
    }
}
