package com.internship.resumegenerator.dto;

import lombok.Data;
import java.util.List;

@Data
public class ResumeDto {

    private Long id;
    private String title;
    private String summary;
    private String phone;
    private String address;
    private String linkedIn;
    private String website;
    private String templateName;

    private List<EducationDto> educations;
    private List<WorkExperienceDto> workExperiences;
    private List<SkillDto> skills;

    @Data
    public static class EducationDto {
        private Long id;
        private String institution;
        private String degree;
        private String fieldOfStudy;
        private String startYear;
        private String endYear;
        private Double gpa;
        private String description;
        
        
    }

    @Data
    public static class WorkExperienceDto {
        private Long id;
        private String company;
        private String position;
        private String startDate;
        private String endDate;
        private Boolean isCurrent;
        private String description;
        
        
        
    }

    @Data
    public static class SkillDto {
        private Long id;
        private String name;
        private String category;
        private Integer proficiency;
    }
    
    
    
}
