package io.github.hussainmustafa2190.kanban_app.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.github.hussainmustafa2190.kanban_app.models.Board;
import io.github.hussainmustafa2190.kanban_app.repository.BoardRepository;
import io.github.hussainmustafa2190.kanban_app.service.BoardService;

@RestController
@RequestMapping("/api/boards")
public class BoardController {

    @Autowired
    private BoardService boardService;

    @PostMapping("/create")
    public Board createBoard(@RequestBody Board board) {
        return boardService.createBoard(board);
    }
    @GetMapping("/all")
    public List<Board> getAllBoards() {
        return boardService.getAllBoards();
    }   

    @GetMapping("/{id}")
    public Board getBoardById(@PathVariable Long id) {  
        return boardService.getBoarById(id);
    }
    @DeleteMapping("/delete/{id}")
    public void deleteBoard(@PathVariable Long id) {
        boardService.deleteBoard(id);
    }

    
}
