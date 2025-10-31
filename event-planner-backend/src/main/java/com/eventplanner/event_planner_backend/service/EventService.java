package com.eventplanner.event_planner_backend.service;

import com.eventplanner.event_planner_backend.entity.Event;
import com.eventplanner.event_planner_backend.repository.EventRepository;
import com.eventplanner.event_planner_backend.repository.RsvpRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class EventService {

    private final EventRepository eventRepository;
    private final RsvpRepository rsvpRepository;

    public EventService(EventRepository eventRepository, RsvpRepository rsvpRepository) {
        this.eventRepository = eventRepository;
        this.rsvpRepository = rsvpRepository;
    }

    // Admin Functionality: Create, Update, Delete (CRUD)
    public Event createEvent(Event event) {
        return eventRepository.save(event);
    }

    public Event updateEvent(Long eventId, Event updatedEvent) {
        return eventRepository.findById(eventId)
                .map(event -> {
                    // Update only specific fields
                    event.setTitle(updatedEvent.getTitle());
                    event.setDescription(updatedEvent.getDescription());
                    event.setLocation(updatedEvent.getLocation());
                    event.setDate(updatedEvent.getDate());
                    event.setStartTime(updatedEvent.getStartTime());
                    event.setEndTime(updatedEvent.getEndTime());
                    return eventRepository.save(event);
                })
                .orElseThrow(() -> new RuntimeException("Event not found with ID: " + eventId));
    }

    public void deleteEvent(Long eventId) {
        eventRepository.deleteById(eventId);
    }

    // Admin Functionality: View a summary of RSVP responses for each event
    public Map<String, Long> getRsvpSummary(Long eventId) {
        List<Object[]> results = rsvpRepository.countRsvpsByEventIdGroupByStatus(eventId);
        
        // Convert the query result into a clean Map (status -> count)
        return results.stream()
                .collect(Collectors.toMap(
                    arr -> (String) arr[0], // status (Going, Maybe, Decline)
                    arr -> (Long) arr[1]    // count
                ));
    }
}
