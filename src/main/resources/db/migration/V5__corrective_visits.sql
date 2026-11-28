ALTER TABLE technical_visits
    ADD COLUMN corrective_of_visit_id uuid REFERENCES technical_visits(visit_id),
    ADD COLUMN corrective_reason varchar(500),
    ADD CONSTRAINT technical_visits_corrective_source_unique UNIQUE (corrective_of_visit_id),
    ADD CONSTRAINT technical_visits_corrective_reason_required CHECK (
        (corrective_of_visit_id IS NULL AND corrective_reason IS NULL) OR
        (corrective_of_visit_id IS NOT NULL AND corrective_reason IS NOT NULL
         AND length(btrim(corrective_reason)) > 0 AND corrective_of_visit_id <> visit_id)
    );
