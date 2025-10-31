package com.eventplanner.event_planner_backend.repository;

import com.eventplanner.event_planner_backend.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    // Used for Login and checking if a user already exists during Signup
    Optional<User> findByUsername(String username);
}
