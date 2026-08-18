package com.internship.resumegenerator.repository;

import com.internship.resumegenerator.model.WorkExperience;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface WorkExperienceRepository extends JpaRepository<WorkExperience, Long> {

    List<WorkExperience> findByResumeId(Long resumeId);

    void deleteByResumeId(Long resumeId);
}
