CREATE TYPE user_role AS ENUM (
    'ADMIN',
    'USER',
    'MODERATOR'
);

ALTER TABLE users
ADD COLUMN role user_role NOT NULL DEFAULT 'USER';