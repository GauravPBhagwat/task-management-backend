package com.ios.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ios.backend.entities.Workflow;

public interface WorkflowRepository extends JpaRepository<Workflow, Long> {

}
