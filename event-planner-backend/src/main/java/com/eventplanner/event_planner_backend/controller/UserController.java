package com.eventplanner.event_planner_backend.controller;

import com.eventplanner.event_planner_backend.entity.Event;
import com.eventplanner.event_planner_backend.entity.Rsvp;
import com.eventplanner.event_planner_backend.config.CustomUserDetails;
import com.eventplanner.event_planner_backend.service.RsvpService;
import com.eventplanner.event_planner_backend.repository.EventRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/user") // Secured path, requires ROLE_USER or ROLE_ADMIN
public class UserController {

    private final EventRepository eventRepository;
    private final RsvpService rsvpService;

    public UserController(EventRepository eventRepository, RsvpService rsvpService) {
        this.eventRepository = eventRepository;
        this.rsvpService = rsvpService;
    }

    // View a list of upcoming events sorted by date (Assignment Requirement)
    @GetMapping("/events")
    public ResponseEntity<List<Event>> getUpcomingEvents() {
        List<Event> upcomingEvents = eventRepository.findAllByDateGreaterThanEqualOrderByDateAsc(LocalDate.now());
        return ResponseEntity.ok(upcomingEvents);
    }

    // RSVP to any event (Assignment Requirement)
    @PostMapping("/rsvps/{eventId}")
    public ResponseEntity<Rsvp> submitRsvp(
            @PathVariable Long eventId,
            @RequestParam String status, 
            // Gets the currently logged-in user object
            @AuthenticationPrincipal CustomUserDetails userDetails 
    ) {
        Rsvp rsvp = rsvpService.submitOrUpdateRsvp(eventId, userDetails.getUser(), status);
        return ResponseEntity.ok(rsvp);
    }

    // View a list of events they have responded to (Assignment Requirement)
    @GetMapping("/rsvps/my")
    public ResponseEntity<List<Rsvp>> getMyRsvps(
            @AuthenticationPrincipal CustomUserDetails userDetails
    ) {
        List<Rsvp> myRsvps = rsvpService.getMyRsvps(userDetails.getUser());
        return ResponseEntity.ok(myRsvps);
    }
}