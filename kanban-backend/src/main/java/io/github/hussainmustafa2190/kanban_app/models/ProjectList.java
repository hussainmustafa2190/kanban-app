package io.github.hussainmustafa2190.kanban_app.models;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class ProjectList {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String title;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "projectList")
    @JsonIgnore
    private List<Card> cards;

    @ManyToOne
    @JoinColumn(name = "board_id")
    @JsonIgnore
    private Board board;
    
}
