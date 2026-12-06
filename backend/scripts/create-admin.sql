DO $$
BEGIN
    IF NOT EXISTS (SELECT 1 FROM users) THEN

        INSERT INTO users (username, password_hash, role, email)
        VALUES (
            'admin',
            '{bcrypt}$2a$10$DXFQTNuJ7ny4.KTPToTbU.qcPJnwCzrbmhjcnDtFzmNHXohBFOQpi',
            'ADMIN',
            'admin@example.com'
        );

        RAISE NOTICE 'Initial admin created';

    ELSE
        RAISE NOTICE 'Users already exist. Skipping admin creation';
    END IF;
END $$;