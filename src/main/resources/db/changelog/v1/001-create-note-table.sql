-- changeset apshulikov:001
CREATE TABLE notes
(
    id       BIGSERIAL PRIMARY KEY,
    title    VARCHAR(128)  NOT NULL,
    content  VARCHAR(2048) NOT NULL,
    priority INTEGER CHECK ( notes.priority >= 1 AND notes.priority <= 5 ),
    status VARCHAR(8) NOT NULL DEFAULT 'ACTIVE' CHECK (status IN ('ACTIVE', 'ARCHIVED')),
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at TIMESTAMP
);