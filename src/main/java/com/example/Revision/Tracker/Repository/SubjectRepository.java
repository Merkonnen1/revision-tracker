package com.example.Revision.Tracker.Repository;

import com.example.Revision.Tracker.Subject;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository extends JpaRepository<Subject, Long> {
}
