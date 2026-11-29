package com.ventrax.support.domain.model.aggregates;

import com.ventrax.support.domain.model.valueobjects.TicketStatus;

import jakarta.persistence.*;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "support_tickets")
public class SupportTicket {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "ticket_id")
    private UUID ticketId;

    @Column(name = "principal_account_id", nullable = false)
    private UUID principalAccountId;

    @Column(name = "meter_id", nullable = false)
    private UUID meterId;

    @Column(nullable = false, length = 180)
    private String subject;

    @Column(nullable = false, columnDefinition = "TEXT")
    private String message;

    @Enumerated(EnumType.STRING)
    @Column(name = "ticket_status", nullable = false, length = 30)
    private TicketStatus status;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    @Column(name = "resolved_at")
    private Instant resolvedAt;

    @Column(name = "closed_at")
    private Instant closedAt;

    @Column(nullable = false)
    private boolean safetyCritical;

    @Column(nullable = false)
    private boolean proPriority;

    public void setPriority(boolean safetyCritical, boolean proPriority) {
        this.safetyCritical = safetyCritical;
        this.proPriority = proPriority;
    }

    public boolean isSafetyCritical() {
        return safetyCritical;
    }

    public boolean isProPriority() {
        return proPriority;
    }

    public SupportTicket() {}

    public SupportTicket(UUID principalAccountId, UUID meterId, String subject, String message) {
        this.principalAccountId = principalAccountId;
        this.meterId = meterId;
        this.subject = subject;
        this.message = message;
        this.status = TicketStatus.OPEN;
        this.createdAt = Instant.now();
        this.updatedAt = createdAt;
    }

    public void requireMutable() {
        if (status == TicketStatus.RESOLVED || status == TicketStatus.CLOSED)
            throw new IllegalStateException("Ticket is finalized");
    }

    public void writtenSupport() {
        requireMutable();
        if (status == TicketStatus.OPEN) status = TicketStatus.WRITTEN_SUPPORT;
        updatedAt = Instant.now();
    }

    public void requestVisit() {
        requireMutable();
        status = TicketStatus.VISIT_REQUESTED;
        updatedAt = Instant.now();
    }

    public void requestCorrectiveVisit() {
        if (status != TicketStatus.RESOLVED)
            throw new IllegalStateException("Corrective review requires a resolved ticket");
        status = TicketStatus.VISIT_REQUESTED;
        updatedAt = Instant.now();
        resolvedAt = null;
    }

    public void markResolved() {
        requireMutable();
        status = TicketStatus.RESOLVED;
        resolvedAt = Instant.now();
        updatedAt = resolvedAt;
    }

    public void close() {
        if (status != TicketStatus.RESOLVED)
            throw new IllegalStateException("Only resolved tickets can close");
        status = TicketStatus.CLOSED;
        closedAt = Instant.now();
        updatedAt = closedAt;
    }

    public UUID getTicketId() {
        return ticketId;
    }

    public UUID getPrincipalAccountId() {
        return principalAccountId;
    }

    public UUID getMeterId() {
        return meterId;
    }

    public String getSubject() {
        return subject;
    }

    public String getMessage() {
        return message;
    }

    public TicketStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }

    public Instant getResolvedAt() {
        return resolvedAt;
    }

    public Instant getClosedAt() {
        return closedAt;
    }
}
