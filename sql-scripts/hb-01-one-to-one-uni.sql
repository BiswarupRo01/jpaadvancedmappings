-- =====================================================
-- PostgreSQL script for hb-01-one-to-one-uni schema
-- Converted from MySQL
-- =====================================================

-- Drop and recreate schema
-- DROP SCHEMA IF EXISTS "hb-01-one-to-one-uni" CASCADE;

-- CREATE SCHEMA "hb-01-one-to-one-uni";

-- Set search path to use this schema
-- SET search_path TO "hb-01-one-to-one-uni";

-- NOTE: the above statements are not supported in PostgreSQL (it was migrated from mysql)

-- instructor_detail table
CREATE TABLE instructor_detail (
    id              SERIAL PRIMARY KEY,
    youtube_channel VARCHAR(128) DEFAULT NULL,
    hobby           VARCHAR(45)  DEFAULT NULL
);

-- instructor table
CREATE TABLE instructor (
    id                   SERIAL PRIMARY KEY,
    first_name           VARCHAR(45) DEFAULT NULL,
    last_name            VARCHAR(45) DEFAULT NULL,
    email                VARCHAR(45) DEFAULT NULL,
    instructor_detail_id INT         DEFAULT NULL,
    CONSTRAINT FK_DETAIL FOREIGN KEY (instructor_detail_id)
        REFERENCES instructor_detail (id)
        ON DELETE NO ACTION
        ON UPDATE NO ACTION
);

-- Index on foreign key
CREATE INDEX FK_DETAIL_idx ON instructor (instructor_detail_id);
