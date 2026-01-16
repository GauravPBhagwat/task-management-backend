package com.ios.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ios.backend.entities.BoardCard;

public interface BoardCardRepository extends JpaRepository<BoardCard, Long> {

}
