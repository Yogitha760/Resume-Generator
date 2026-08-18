package com.internship.resumegenerator.controller;

import com.internship.resumegenerator.model.Resume;
import com.internship.resumegenerator.model.User;
import com.internship.resumegenerator.service.ResumeService;
import com.internship.resumegenerator.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import java.util.List;

@Controller
public class HomeController {

    @Autowired
    private ResumeService resumeService;

    @Autowired
    private UserService userService;

    @GetMapping("/")
    public String root() {
        return "redirect:/dashboard";
    }

    @GetMapping("/dashboard")
    public String dashboard(Authentication authentication, Model model) {
        String username = authentication.getName();
        User user = userService.findByUsername(username);
        List<Resume> resumes = resumeService.getResumesByUser(username);

        model.addAttribute("user", user);
        model.addAttribute("resumes", resumes);
        model.addAttribute("resumeCount", resumes.size());

        return "home/dashboard";
    }
}

