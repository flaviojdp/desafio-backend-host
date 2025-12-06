CREATE TABLE IF NOT EXISTS JOGADORES(
    id INT AUTO_INCREMENT PRIMARY KEY,
    nome VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    telefone VARCHAR(255),
    codinome VARCHAR(255) NOT NULL,
    grupo_codinome VARCHAR(255) NOT NULL,
    constraint unique_codinome_grupo unique (codinome, grupo_codinome)
);
