package com.ithub.start.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ithub.start.entity.Subject;

public interface SubjectRepository extends JpaRepository<Subject, Long> {
}