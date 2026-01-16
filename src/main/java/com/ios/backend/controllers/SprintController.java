package com.ios.backend.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ios.backend.entities.Sprint;
import com.ios.backend.services.SprintService;

@RestController
@RequestMapping("/api/sprints")
public class SprintController {
	private final SprintService service;

    public SprintController(SprintService service) {
        this.service = service;
    }

    @PostMapping
    public Sprint create(@RequestBody Sprint sprint) {
        return service.save(sprint);
    }

    @GetMapping
    public List<Sprint> all() {
        return service.findAll();
    }
}
