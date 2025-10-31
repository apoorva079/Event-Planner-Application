package com.eventplanner.event_planner_backend.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "rsvp")
public class Rsvp {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long rsvpId;

    @ManyToOne // Many RSVPs can belong to One User
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne // Many RSVPs can belong to One Event
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    private String status;

    public Long getRsvpId() {
        return rsvpId;
    }

    public void setRsvpId(Long rsvpId) {
        this.rsvpId = rsvpId;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Event getEvent() {
        return event;
    }

    public void setEvent(Event event) {
        this.event = event;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}
