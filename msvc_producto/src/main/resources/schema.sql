CREATE TABLE IF NOT EXISTS product (
    id          BIGSERIAL PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    description VARCHAR(255),
    price       DECIMAL(10,2) NOT NULL,
    stock       INTEGER DEFAULT 0,
    active      BOOLEAN DEFAULT TRUE
);