package com.ios.backend.services;

import com.ios.backend.entities.Attachment;
import com.ios.backend.repositories.AttachmentRepository;
import org.springframework.stereotype.Service;

@Service
public class AttachmentService {

    private final AttachmentRepository repo;

    public AttachmentService(AttachmentRepository repo) {
        this.repo = repo;
    }

    public Attachment save(Attachment a) {
        return repo.save(a);
    }
}
