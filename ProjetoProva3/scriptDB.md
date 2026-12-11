-- Script do banco de dados do Sistema de Biblioteca (PostgreSQL)
-- Caso o banco ainda não exista, conecte em "postgres" e rode:
-- CREATE DATABASE biblioteca;
-- Senha: 123

CREATE TABLE autor (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    nome_mae VARCHAR(100),
    cidade_nascimento VARCHAR(100)
);

CREATE TABLE editora (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL,
    editor_chefe VARCHAR(100),
    ano_fundacao INTEGER
);

CREATE TABLE categoria (
    id SERIAL PRIMARY KEY,
    nome VARCHAR(100) NOT NULL
);

-- Agregação: autor, editora e categoria existem independentemente do livro.
-- Sem ON DELETE CASCADE, o banco impede excluir um registro ainda usado por algum livro.
CREATE TABLE livro (
    id SERIAL PRIMARY KEY,
    issn INTEGER,
    nome VARCHAR(150) NOT NULL,
    resenha TEXT,
    ano_publicacao INTEGER,
    id_autor INTEGER NOT NULL REFERENCES autor (id),
    id_editora INTEGER NOT NULL REFERENCES editora (id),
    id_categoria INTEGER NOT NULL REFERENCES categoria (id)
);

-- Composição: um capítulo só existe dentro de um livro.
-- ON DELETE CASCADE garante que, ao excluir o livro, todos os seus capítulos sejam apagados juntos.
CREATE TABLE capitulo (
    id SERIAL PRIMARY KEY,
    numero INTEGER NOT NULL,
    titulo VARCHAR(150) NOT NULL,
    pagina_inicial INTEGER,
    pagina_final INTEGER,
    resumo TEXT,
    id_livro INTEGER NOT NULL REFERENCES livro (id) ON DELETE CASCADE
);

-- Comando para criação do DB: psql -h localhost -U postgres -d biblioteca -f banco.sql
-- Comando para verificação do DB: \dt