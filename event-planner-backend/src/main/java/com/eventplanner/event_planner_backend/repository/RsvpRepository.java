package com.eventplanner.event_planner_backend.repository;

import com.eventplanner.event_planner_backend.entity.Rsvp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface RsvpRepository extends JpaRepository<Rsvp, Long> {
    
    // FIX: Changed from 'findByUserIdAndEventId' to 'findByUser_UserIdAndEventId'
    // This tells Spring to look inside the 'user' object for the 'userId' field.
    Optional<Rsvp> findByUser_UserIdAndEventId(Long userId, Long eventId); 
    
    // View a list of events they have responded to
    List<Rsvp> findByUserId(Long userId);

    // Get the summary counts for an event (ADMIN REQUIREMENT)
    @Query("SELECT r.status, COUNT(r) FROM Rsvp r WHERE r.event.eventId = :eventId GROUP BY r.status")
    List<Object[]> countRsvpsByEventIdGroupByStatus(@Param("eventId") Long eventId);
}