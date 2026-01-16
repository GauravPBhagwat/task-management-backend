package com.ios.backend.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ios.backend.entities.Attachment;
import com.ios.backend.services.AttachmentService;

@RestController
@RequestMapping("/api/attachments")
public class AttachmentController {
	private final AttachmentService service;

    public AttachmentController(AttachmentService service) {
        this.service = service;
    }

    @PostMapping
    public Attachment save(@RequestBody Attachment a) {
        return service.save(a);
    }
}
