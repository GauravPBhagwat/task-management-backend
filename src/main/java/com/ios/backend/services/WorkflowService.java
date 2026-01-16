package com.ios.backend.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ios.backend.entities.Workflow;
import com.ios.backend.repositories.WorkflowRepository;

@Service
public class WorkflowService {
	private final WorkflowRepository repo;

    public WorkflowService(WorkflowRepository repo) {
        this.repo = repo;
    }

    public Workflow save(Workflow w) {
        return repo.save(w);
    }

    public List<Workflow> all() {
        return repo.findAll();
    }
}
