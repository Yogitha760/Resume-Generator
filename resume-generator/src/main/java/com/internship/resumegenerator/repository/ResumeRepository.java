package com.internship.resumegenerator.repository;

import com.internship.resumegenerator.model.Resume;
import com.internship.resumegenerator.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface ResumeRepository extends JpaRepository<Resume, Long> {

    List<Resume> findByUser(User user);

    List<Resume> findByUserId(Long userId);

    Optional<Resume> findByIdAndUser(Long id, User user);
}
