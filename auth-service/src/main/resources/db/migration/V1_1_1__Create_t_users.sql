create schema if not exists auth_schema;

create table auth_schema.t_users
(
    userid serial primary key,
    c_username varchar(50) not null check ( length(trim(c_username)) > 0 ) unique,
    c_password varchar(255) not null,
    c_email varchar(255) not null,
    c_first_name varchar(50),
    c_last_name varchar(50),
    c_role varchar(20) not null
);

insert into auth_schema.t_users
    (c_username, c_password, c_email, c_first_name, c_last_name, c_role)
values
    ('admin', '$2a$10$XEIy9Wq.Vyx60xv5sEpVruyH4R55dLk/ezKDSz4RJ81NNJN9JGuAG', 'admin@example.com', 'Admin', 'Admin', 'ADMIN'),
    ('admin2', '$2a$10$XEIy9Wq.Vyx60xv5sEpVruyH4R55dLk/ezKDSz4RJ81NNJN9JGuAG', 'admin2@example.com', 'Admin2', 'Admin2', 'ADMIN'),
    ('admin3', '$2a$10$XEIy9Wq.Vyx60xv5sEpVruyH4R55dLk/ezKDSz4RJ81NNJN9JGuAG', 'admin3@example.com', 'Admin3', 'Admin3', 'ADMIN'),
    ('user', '$2a$10$XEIy9Wq.Vyx60xv5sEpVruyH4R55dLk/ezKDSz4RJ81NNJN9JGuAG', 'user@example.com', 'User', 'User', 'USER'),
    ('user2', '$2a$10$XEIy9Wq.Vyx60xv5sEpVruyH4R55dLk/ezKDSz4RJ81NNJN9JGuAG', 'user2@example.com', 'User2', 'User2', 'USER');
