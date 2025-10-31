package com.eventplanner.event_planner_backend.controller;

import com.eventplanner.event_planner_backend.entity.Event;
import com.eventplanner.event_planner_backend.service.EventService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/admin/events") // Secured path, requires ROLE_ADMIN
public class AdminController {

    private final EventService eventService;

    public AdminController(EventService eventService) {
        this.eventService = eventService;
    }

    // Create Event (Admin Functionality)
    @PostMapping
    public ResponseEntity<Event> createEvent(@RequestBody Event event) {
        Event newEvent = eventService.createEvent(event);
        return new ResponseEntity<>(newEvent, HttpStatus.CREATED);
    }

    // Update Event (Admin Functionality)
    @PutMapping("/{eventId}")
    public ResponseEntity<Event> updateEvent(@PathVariable Long eventId, @RequestBody Event event) {
        Event updatedEvent = eventService.updateEvent(eventId, event);
        return new ResponseEntity<>(updatedEvent, HttpStatus.OK);
    }

    // Delete Event (Admin Functionality)
    @DeleteMapping("/{eventId}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long eventId) {
        eventService.deleteEvent(eventId);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    // View RSVP Summary (Admin Functionality)
    @GetMapping("/{eventId}/summary")
    public ResponseEntity<Map<String, Long>> getRsvpSummary(@PathVariable Long eventId) {
        Map<String, Long> summary = eventService.getRsvpSummary(eventId);
        return new ResponseEntity<>(summary, HttpStatus.OK);
    }
}
