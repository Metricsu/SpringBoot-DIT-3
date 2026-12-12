CREATE TABLE IF NOT EXISTS book (
	id           BIGINT AUTO_INCREMENT PRIMARY KEY,
	isbn         VARCHAR(30)    NOT NULL UNIQUE,
	title        VARCHAR(255)   NOT NULL,
	author       VARCHAR(255)   NOT NULL,
	price        DECIMAL(10, 2) NOT NULL,
	published_on DATE,
	quantity     INT            NOT NULL
);