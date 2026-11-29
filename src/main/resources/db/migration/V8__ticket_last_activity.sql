ALTER TABLE support_tickets ADD COLUMN updated_at timestamptz;

UPDATE support_tickets t
SET updated_at = GREATEST(
    t.created_at, t.resolved_at, t.closed_at,
    (SELECT MAX(r.posted_at) FROM ticket_replies r WHERE r.ticket_id = t.ticket_id),
    (SELECT MAX(p.uploaded_at) FROM ticket_photos p WHERE p.ticket_id = t.ticket_id)
);

ALTER TABLE support_tickets ALTER COLUMN updated_at SET DEFAULT now();
ALTER TABLE support_tickets ALTER COLUMN updated_at SET NOT NULL;
CREATE INDEX support_ticket_activity_idx ON support_tickets (updated_at DESC, ticket_id DESC);
