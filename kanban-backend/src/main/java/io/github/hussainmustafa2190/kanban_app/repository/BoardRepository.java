package io.github.hussainmustafa2190.kanban_app.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import io.github.hussainmustafa2190.kanban_app.models.Board;


public interface BoardRepository extends JpaRepository<Board, Long> {

    

}
