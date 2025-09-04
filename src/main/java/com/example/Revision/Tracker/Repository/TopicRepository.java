package com.example.Revision.Tracker.Repository;

import com.example.Revision.Tracker.Topic;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TopicRepository extends JpaRepository<Topic, Long> {}