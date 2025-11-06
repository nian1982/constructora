INSERT INTO roles(name) VALUES ('ARQUITECTO'), ('USUARIO');

INSERT INTO roles (id, name) VALUES 
(1, 'ARQUITECTO'),
(2, 'USUARIO');

-- (la contraseña es '1234' encriptada con BCrypt)
INSERT INTO users (id, username, password, enabled) VALUES 
(1, 'arquitecto', '$2a$10$4AAgNcqKqlwKPQJ7hGPzQeTTzDwOy.DU80M1kGBHbOS5VaCJyTu9q', true),
(2, 'juan', '$2a$10$4AAgNcqKqlwKPQJ7hGPzQeTTzDwOy.DU80M1kGBHbOS5VaCJyTu9q', true);

INSERT INTO user_roles (user_id, role_id) VALUES 
(1, 1),  -- arquitecto → ROLE_ARQUITECTO
(2, 2);  -- juan → ROLE_USUARIO
