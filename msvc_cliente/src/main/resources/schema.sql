CREATE TABLE IF NOT EXISTS customer (
    id        BIGSERIAL    PRIMARY KEY,
    name      VARCHAR(50)  NOT NULL,
    last_name VARCHAR(50)  NOT NULL,
    email     VARCHAR(255),
    phone     VARCHAR(9),
    password  VARCHAR(255) NOT NULL,  -- ← nuevo campo
    active    BOOLEAN DEFAULT TRUE
);