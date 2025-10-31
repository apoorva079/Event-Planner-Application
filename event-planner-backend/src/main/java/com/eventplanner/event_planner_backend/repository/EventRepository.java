package com.eventplanner.event_planner_backend.repository;

import com.eventplanner.event_planner_backend.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.time.LocalDate;

public interface EventRepository extends JpaRepository<Event, Long> {
    // Finds upcoming events, sorted by date (ASSIGNMENT REQUIREMENT)
    List<Event> findAllByDateGreaterThanEqualOrderByDateAsc(LocalDate date);
}
