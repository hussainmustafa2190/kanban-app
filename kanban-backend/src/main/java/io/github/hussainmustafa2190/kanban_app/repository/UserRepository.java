package io.github.hussainmustafa2190.kanban_app.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import io.github.hussainmustafa2190.kanban_app.models.User;

public interface UserRepository extends JpaRepository<User, Long> {


    Optional<User> findByUsername(String username);
    
}
