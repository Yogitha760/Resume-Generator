package com.internship.resumegenerator.controller;

import com.internship.resumegenerator.model.Resume;
import com.internship.resumegenerator.service.ResumeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/template")
public class TemplateController {

    @Autowired
    private ResumeService resumeService;

    @GetMapping("/select/{resumeId}")
    public String selectTemplate(
            @PathVariable Long resumeId,
            Authentication authentication,
            Model model) {

        Resume resume = resumeService.getResumeById(resumeId, authentication.getName());
        model.addAttribute("resume", resume);
        return "resume/templates";
    }

    @PostMapping("/apply/{resumeId}")
    public String applyTemplate(
            @PathVariable Long resumeId,
            @RequestParam String templateName,
            Authentication authentication) {

        Resume resume = resumeService.getResumeById(resumeId, authentication.getName());
        resume.setTemplateName(templateName);
        // save via service (simplified)
        return "redirect:/resume/" + resumeId + "/preview";
    }
}