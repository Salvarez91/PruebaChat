CREATE TABLE messages (
    id BIGSERIAL PRIMARY KEY,
    author VARCHAR(50) NOT NULL,
    text VARCHAR(500) NOT NULL,
    created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP
);

CREATE INDEX idx_messages_created_at ON messages(created_at);
