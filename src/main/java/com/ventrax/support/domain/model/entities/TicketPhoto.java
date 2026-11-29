package com.ventrax.support.domain.model.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "ticket_photos")
public class TicketPhoto {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "photo_id")
    private UUID photoId;

    @Column(name = "ticket_id", nullable = false)
    private UUID ticketId;

    @Column(name = "object_reference", nullable = false)
    private String objectReference;

    @Column(name = "original_filename", length = 255)
    private String originalFilename;

    @Column(name = "uploaded_by_account_id", nullable = false)
    private UUID uploadedByAccountId;

    @Column(name = "uploaded_at", nullable = false)
    private Instant uploadedAt;

    public TicketPhoto() {}

    public TicketPhoto(UUID ticketId, String objectReference, String originalFilename, UUID uploadedByAccountId) {
        this.ticketId = ticketId;
        this.objectReference = objectReference;
        this.originalFilename = originalFilename;
        this.uploadedByAccountId = uploadedByAccountId;
        this.uploadedAt = Instant.now();
    }

    public UUID getPhotoId() {
        return photoId;
    }

    public UUID getTicketId() {
        return ticketId;
    }

    @JsonIgnore
    public String getObjectReference() {
        return objectReference;
    }

    public String getOriginalFilename() {
        return originalFilename;
    }

    public UUID getUploadedByAccountId() {
        return uploadedByAccountId;
    }

    public Instant getUploadedAt() {
        return uploadedAt;
    }
}
