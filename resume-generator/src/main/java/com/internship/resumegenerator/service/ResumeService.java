package com.internship.resumegenerator.service;

import com.internship.resumegenerator.dto.ResumeDto;
import com.internship.resumegenerator.model.*;
import com.internship.resumegenerator.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ResumeService {

    @Autowired
    private ResumeRepository resumeRepository;

    @Autowired
    private EducationRepository educationRepository;

    @Autowired
    private WorkExperienceRepository workExperienceRepository;
    
    @Autowired
    private SkillRepository skillRepository;

    @Autowired
    private UserService userService;

    public List<Resume> getResumesByUser(String username) {
        User user = userService.findByUsername(username);
        return resumeRepository.findByUser(user);
    }

    public Resume getResumeById(Long id, String username) {
        User user = userService.findByUsername(username);
        return resumeRepository.findByIdAndUser(id, user)
            .orElseThrow(() -> new RuntimeException("Resume not found"));
    }

    @Transactional
    public Resume createResume(ResumeDto dto, String username) {
        User user = userService.findByUsername(username);

        Resume resume = new Resume();
        resume.setTitle(dto.getTitle());
        resume.setSummary(dto.getSummary());
        resume.setPhone(dto.getPhone());
        resume.setAddress(dto.getAddress());
        resume.setLinkedIn(dto.getLinkedIn());
        resume.setWebsite(dto.getWebsite());
        resume.setTemplateName(dto.getTemplateName() != null
            ? dto.getTemplateName() : "classic");
        resume.setUser(user);
        resume.setCreatedAt(LocalDateTime.now());
        resume.setUpdatedAt(LocalDateTime.now());

        Resume saved = resumeRepository.save(resume);

        // Save Education
        if (dto.getEducations() != null) {
            List<Education> educations = dto.getEducations().stream().map(eduDto -> {
                Education edu = new Education();
                edu.setInstitution(eduDto.getInstitution());
                edu.setDegree(eduDto.getDegree());
                edu.setFieldOfStudy(eduDto.getFieldOfStudy());
                edu.setStartYear(eduDto.getStartYear());
                edu.setEndYear(eduDto.getEndYear());
                edu.setGpa(eduDto.getGpa());
                edu.setDescription(eduDto.getDescription());
                edu.setResume(saved);
                return edu;
            }).collect(Collectors.toList());
            educationRepository.saveAll(educations);
        }

        // Save Work Experience
        if (dto.getWorkExperiences() != null) {
            List<WorkExperience> experiences = dto.getWorkExperiences().stream().map(expDto -> {
                WorkExperience exp = new WorkExperience();
                exp.setCompany(expDto.getCompany());
                exp.setPosition(expDto.getPosition());
                exp.setStartDate(expDto.getStartDate());
                exp.setEndDate(expDto.getEndDate());
                exp.setIsCurrent(expDto.getIsCurrent() != null
                    ? expDto.getIsCurrent() : false);
                exp.setDescription(expDto.getDescription());
                exp.setResume(saved);
                return exp;
            }).collect(Collectors.toList());
            workExperienceRepository.saveAll(experiences);
        }

        // Save Skills
        if (dto.getSkills() != null) {
            List<Skill> skills = dto.getSkills().stream().map(skillDto -> {
                Skill skill = new Skill();
                skill.setName(skillDto.getName());
                skill.setCategory(skillDto.getCategory());
                skill.setProficiency(skillDto.getProficiency() != null
                    ? skillDto.getProficiency() : 3);
                skill.setResume(saved);
                return skill;
            }).collect(Collectors.toList());
             skillRepository.saveAll(skills);
        }
        return saved;
    }

    @Transactional
    public Resume updateResume(Long id, ResumeDto dto, String username) {
        Resume resume = getResumeById(id, username);

        resume.setTitle(dto.getTitle());
        resume.setSummary(dto.getSummary());
        resume.setPhone(dto.getPhone());
        resume.setAddress(dto.getAddress());
        resume.setLinkedIn(dto.getLinkedIn());
        resume.setWebsite(dto.getWebsite());
        resume.setTemplateName(dto.getTemplateName());
        resume.setUpdatedAt(LocalDateTime.now());

        return resumeRepository.save(resume);
    }

    @Transactional
    public void deleteResume(Long id, String username) {
        Resume resume = getResumeById(id, username);
        resumeRepository.delete(resume);
    }
}
