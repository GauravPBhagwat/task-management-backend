package com.ios.backend.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ios.backend.entities.Workflow;
import com.ios.backend.services.WorkflowService;

@RestController
@RequestMapping("/api/workflows")
public class WorkflowController {
	 private final WorkflowService service;

	    public WorkflowController(WorkflowService service) {
	        this.service = service;
	    }

	    @PostMapping
	    public Workflow create(@RequestBody Workflow w) {
	        return service.save(w);
	    }

	    @GetMapping
	    public List<Workflow> all() {
	        return service.all();
	    }
}
