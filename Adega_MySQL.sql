-- Adega (MySQL)

CREATE DATABASE IF NOT EXISTS adega
  DEFAULT CHARACTER SET utf8mb4
  DEFAULT COLLATE utf8mb4_0900_ai_ci;

USE adega;

CREATE TABLE IF NOT EXISTS bebida (
  id INT AUTO_INCREMENT PRIMARY KEY,
  nome VARCHAR(100) NOT NULL,
  tipo VARCHAR(20) NOT NULL,
  subtipo VARCHAR(50),
  regiao VARCHAR(100) NOT NULL,
  quantidade_estoque INT NOT NULL,
  preco DECIMAL(10,2) NOT NULL,
  teor_alcoolico DECIMAL(5,2) NOT NULL,
  historia TEXT,
  idade INT
);

CREATE INDEX idx_bebida_tipo ON bebida(tipo);
CREATE INDEX idx_bebida_nome ON bebida(nome);
