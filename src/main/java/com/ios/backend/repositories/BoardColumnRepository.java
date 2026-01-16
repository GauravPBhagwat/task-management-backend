package com.ios.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ios.backend.entities.BoardColumn;

public interface BoardColumnRepository extends JpaRepository<BoardColumn, Long> {

}
