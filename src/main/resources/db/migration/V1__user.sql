CREATE TABLE students (
                          id          uuid            PRIMARY KEY DEFAULT gen_random_uuid(),
                          name        VARCHAR(255)    NOT NULL,
                          surname       VARCHAR(255)    NOT NULL UNIQUE,
                          course      VARCHAR(255),
                          created_at  TIMESTAMP       DEFAULT now()
);