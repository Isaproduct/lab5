package com.example.demo.controller;

import com.example.demo.entity.ApplicationRequest;
import com.example.demo.entity.Course;
import com.example.demo.service.ApplicationRequestService;
import com.example.demo.service.coursesService;
import com.example.demo.service.OperatorsService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class MainController {

    private final ApplicationRequestService requestService;
    private final coursesService coursesService;
    private final OperatorsService operatorsService;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("requests", requestService.getAllRequests());
        return "index";
    }

    @GetMapping("/requests/new")
    public String newRequestForm(Model model) {
        model.addAttribute("courses", coursesService.getAllCourse());
        model.addAttribute("request", new ApplicationRequest());
        return "request-form";
    }

    @PostMapping("/requests")
    public String createRequest(@RequestParam String userName,
                                @RequestParam String phone,
                                @RequestParam String commentary,
                                @RequestParam("courseId") Long courseId,
                                RedirectAttributes ra) {
        Course course = coursesService.getCourseById(courseId);
        ApplicationRequest request = new ApplicationRequest(userName, commentary, phone, course);
        requestService.saveRequest(request);
        ra.addFlashAttribute("success", "Request created");
        return "redirect:/";
    }

    @GetMapping("/requests/{id}")
    public String viewRequest(@PathVariable Long id, Model model) {
        model.addAttribute("request", requestService.getRequestById(id));
        return "request-details";
    }

    @GetMapping("/requests/{id}/assign")
    public String assignOperatorsForm(@PathVariable Long id, Model model) {
        model.addAttribute("request", requestService.getRequestById(id));
        model.addAttribute("operators", operatorsService.getAllOperators());
        return "assign-operators";
    }

    @PostMapping("/requests/{id}/assign")
    public String assignOperators(@PathVariable Long id,
                                  @RequestParam List<Long> operatorIds,
                                  RedirectAttributes ra) {
        requestService.assignOperators(id, operatorIds);
        ra.addFlashAttribute("success", "Operators assigned");
        return "redirect:/requests/" + id;
    }

    @PostMapping("/requests/{requestId}/operators/{operatorId}/remove")
    public String removeOperator(@PathVariable Long requestId,
                                 @PathVariable Long operatorId) {
        requestService.removeOperatorFromRequest(requestId, operatorId);
        return "redirect:/requests/" + requestId;
    }

    @PostMapping("/requests/{id}/delete")
    public String deleteRequest(@PathVariable Long id) {
        requestService.deleteRequest(id);
        return "redirect:/";
    }
}


