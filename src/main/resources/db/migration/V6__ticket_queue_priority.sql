ALTER TABLE support_tickets
    ADD COLUMN safety_critical boolean NOT NULL DEFAULT false,
    ADD COLUMN pro_priority boolean NOT NULL DEFAULT false;
