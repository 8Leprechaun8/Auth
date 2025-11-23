--liquibase formatted sql

--changeset dvoyevodin_17102025:1
CREATE TABLE users (
	id UUID PRIMARY KEY,
	first_name VARCHAR(255) NOT NULL,
	second_name VARCHAR(255) NOT NULL,
	last_name VARCHAR(255) NOT NULL,
	login VARCHAR(255) NOT NULL,
	password VARCHAR(255) NOT NULL,
	role VARCHAR(255) NOT NULL,
	archive_flag BOOLEAN NOT NULL,
	email VARCHAR(255) NOT NULL
);
