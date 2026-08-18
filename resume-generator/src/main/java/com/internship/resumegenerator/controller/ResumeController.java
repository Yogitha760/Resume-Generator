package com.internship.resumegenerator.controller;

import com.internship.resumegenerator.dto.ResumeDto;
import com.internship.resumegenerator.model.Resume;
import com.internship.resumegenerator.model.User;
import com.internship.resumegenerator.service.PdfService;
import com.internship.resumegenerator.service.ResumeService;
import com.internship.resumegenerator.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/resume")
public class ResumeController {

    @Autowired
    private ResumeService resumeService;

    @Autowired
    private UserService userService;

    @Autowired
    private PdfService pdfService;

    @GetMapping("/new")
    public String newResumeForm(Model model) {
        model.addAttribute("resumeDto", new ResumeDto());
        return "resume/form";
    }

    @PostMapping("/create")
    public String createResume(
            @ModelAttribute ResumeDto resumeDto,
            Authentication authentication) {

        Resume resume = resumeService.createResume(resumeDto, authentication.getName());
        return "redirect:/resume/" + resume.getId() + "/preview";
    }

    @GetMapping("/{id}/edit")
    public String editResumeForm(@PathVariable Long id,
            Authentication authentication, Model model) {

        Resume resume = resumeService.getResumeById(id, authentication.getName());
        model.addAttribute("resume", resume);
        model.addAttribute("resumeDto", new ResumeDto());
        return "resume/form";
    }

    @PostMapping("/{id}/update")
    public String updateResume(
            @PathVariable Long id,
            @ModelAttribute ResumeDto resumeDto,
            Authentication authentication) {

        resumeService.updateResume(id, resumeDto, authentication.getName());
        return "redirect:/resume/" + id + "/preview";
    }

    @GetMapping("/{id}/preview")
    public String previewResume(
            @PathVariable Long id,
            Authentication authentication, Model model) {

        Resume resume = resumeService.getResumeById(id, authentication.getName());
        User user = userService.findByUsername(authentication.getName());
        model.addAttribute("resume", resume);
        model.addAttribute("user", user);
        return "resume/preview";
    }

    @GetMapping("/{id}/download")
    public ResponseEntity<byte[]> downloadPdf(
            @PathVariable Long id,
            Authentication authentication) {

        Resume resume = resumeService.getResumeById(id, authentication.getName());
        User user = userService.findByUsername(authentication.getName());
        byte[] pdfBytes = pdfService.generateResumePdf(resume, user);

        return ResponseEntity.ok()
            .header(HttpHeaders.CONTENT_DISPOSITION,
                "attachment; filename=\"resume_" + id + ".pdf\"")
            .contentType(MediaType.APPLICATION_PDF)
            .body(pdfBytes);
    }

    @PostMapping("/{id}/delete")
    public String deleteResume(
            @PathVariable Long id,
            Authentication authentication) {

        resumeService.deleteResume(id, authentication.getName());
        return "redirect:/dashboard";
    }
}