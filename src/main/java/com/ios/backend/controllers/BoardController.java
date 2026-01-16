package com.ios.backend.controllers;

import com.ios.backend.entities.Board;
import com.ios.backend.services.BoardService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/boards")
public class BoardController {

    private final BoardService service;

    public BoardController(BoardService service) {
        this.service = service;
    }

    @PostMapping
    public Board create(@RequestBody Board board) {
        return service.save(board);
    }
}
