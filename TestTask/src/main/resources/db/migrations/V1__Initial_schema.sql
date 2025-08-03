CREATE TABLE event_configs (
                               id UUID PRIMARY KEY,
                               event_type VARCHAR(255) NOT NULL,
                               source VARCHAR(255) NOT NULL,
                               enabled BOOLEAN NOT NULL,
                               created_at TIMESTAMP WITH TIME ZONE NOT NULL,
                               updated_at TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE TABLE subscriptions (
                               id UUID PRIMARY KEY,
                               event_type VARCHAR(255) NOT NULL,
                               callback_url VARCHAR(2048) NOT NULL,
                               active BOOLEAN NOT NULL
);

CREATE INDEX idx_event_configs_event_type ON event_configs(event_type);
CREATE INDEX idx_subscriptions_event_type ON subscriptions(event_type);