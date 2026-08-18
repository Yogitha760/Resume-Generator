package com.internship.resumegenerator.repository;
import com.internship.resumegenerator.model.Skill;
import org.springframework.data.jpa.repository.JpaRepository;
;
public interface SkillRepository extends JpaRepository<Skill,Long>{
	
}