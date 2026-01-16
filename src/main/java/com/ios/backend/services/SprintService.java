package com.ios.backend.services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ios.backend.entities.Sprint;
import com.ios.backend.repositories.SprintRepository;

@Service
public class SprintService {
	 private final SprintRepository repo;

	    public SprintService(SprintRepository repo) {
	        this.repo = repo;
	    }

	    public Sprint save(Sprint sprint) {
	        return repo.save(sprint);
	    }

	    public List<Sprint> findAll() {
	        return repo.findAll();
	    }
}
