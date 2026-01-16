package com.ios.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ios.backend.entities.Board;

public interface BoardRepository extends JpaRepository<Board, Long> {

}
