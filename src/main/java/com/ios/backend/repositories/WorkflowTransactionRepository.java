package com.ios.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ios.backend.entities.WorkflowTransaction;

public interface WorkflowTransactionRepository extends JpaRepository<WorkflowTransaction, Long> {

}
