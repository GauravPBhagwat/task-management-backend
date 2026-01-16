package com.ios.backend.services;

import com.ios.backend.entities.Board;
import com.ios.backend.repositories.BoardRepository;
import org.springframework.stereotype.Service;

@Service
public class BoardService {

    private final BoardRepository repo;

    public BoardService(BoardRepository repo) {
        this.repo = repo;
    }

    public Board save(Board board) {
        return repo.save(board);
    }
}
