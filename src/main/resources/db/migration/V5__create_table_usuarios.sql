CREATE TABLE usuarios (
                          id SERIAL NOT NULL PRIMARY KEY,
                          login VARCHAR(100) UNIQUE NOT NULL,
                          senha VARCHAR(100) NOT NULL,
                          permissao VARCHAR(20)
);