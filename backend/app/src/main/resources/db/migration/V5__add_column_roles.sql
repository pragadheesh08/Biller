CREATE TYPE user_role AS ENUM (
    'ADMIN',
    'USER',
    'MODERATOR'
);

ALTER TABLE users
ADD COLUMN roles user_role NOT NULL DEFAULT 'USER';