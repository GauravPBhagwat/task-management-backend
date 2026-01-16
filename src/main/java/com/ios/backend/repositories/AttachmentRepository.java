package com.ios.backend.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ios.backend.entities.Attachment;

public interface AttachmentRepository extends JpaRepository<Attachment, Long>{

}
