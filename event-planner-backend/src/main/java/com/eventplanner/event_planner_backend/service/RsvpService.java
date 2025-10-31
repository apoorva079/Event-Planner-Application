package com.eventplanner.event_planner_backend.service;

import com.eventplanner.event_planner_backend.entity.Event;
import com.eventplanner.event_planner_backend.entity.Rsvp;
import com.eventplanner.event_planner_backend.entity.User;
import com.eventplanner.event_planner_backend.repository.EventRepository;
import com.eventplanner.event_planner_backend.repository.RsvpRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class RsvpService {

    private final RsvpRepository rsvpRepository;
    private final EventRepository eventRepository;

    public RsvpService(RsvpRepository rsvpRepository, EventRepository eventRepository) {
        this.rsvpRepository = rsvpRepository;
        this.eventRepository = eventRepository;
    }

    // Submits or Updates RSVP, prevents duplicates (ASSIGNMENT REQUIREMENTS)
    public Rsvp submitOrUpdateRsvp(Long eventId, User user, String status) {
        
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found."));

        // Check for existing RSVP (Crucial to prevent duplicates and handle updates)
        Optional<Rsvp> existingRsvp = rsvpRepository.findByUserIdAndEventId(user.getUserId(), eventId);

        Rsvp rsvp;
        if (existingRsvp.isPresent()) {
            // Update the existing RSVP
            rsvp = existingRsvp.get();
        } else {
            // Create a new RSVP
            rsvp = new Rsvp();
            rsvp.setUser(user);
            rsvp.setEvent(event);
        }
        
        // Set the new status
        rsvp.setStatus(status);
        return rsvpRepository.save(rsvp);
    }

    // View a list of events they have responded to
    public List<Rsvp> getMyRsvps(User user) {
        return rsvpRepository.findByUserId(user.getUserId());
    }
}
