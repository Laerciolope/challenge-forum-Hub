# 🧠 Desafio Fórum Hub

Este projeto foi desenvolvido como parte de um **desafio proposto pela Alura**, com o objetivo de construir uma API REST para um fórum educacional. Inspirado no Fórum da Alura, o **Fórum Hub** permite que usuários autenticados criem tópicos de discussão vinculados a cursos, interajam com dúvidas e pratiquem seus conhecimentos técnicos e colaborativos.

O desafio envolve não apenas a criação dos endpoints, mas também a implementação de regras de negócio e segurança, como autenticação via JWT, controle de acesso por autor, e validações específicas para garantir a integridade da aplicação.



## 🚀 Objetivo

Criar uma API REST segura e funcional que permita:
- Cadastro e autenticação de usuários
- Criação, listagem, atualização e exclusão de tópicos
- Associação de tópicos a cursos e autores
- Controle de acesso baseado em autenticação via Bearer Token

## 🛠️ Tecnologias Utilizadas

- Java 17+
- Spring Boot
- Spring Security
- JPA / Hibernate
- H2 / PostgreSQL (configurável)
- Insomnia (para testes de endpoints)
- JWT (JSON Web Token) para autenticação

## 📌 Regras de Negócio

- Apenas usuários autenticados podem criar, editar ou deletar tópicos
- Cada tópico possui:
    - Título
    - Mensagem
    - Curso relacionado
    - Autor (usuário)
    - Data de criação (gerada automaticamente)
- Apenas o autor do tópico pode editá-lo ou removê-lo
- Tópicos estão vinculados a cursos previamente cadastrados

## 🔐 Autenticação

A autenticação é feita via JWT. Após o login, o usuário recebe um token do tipo **Bearer**, que deve ser incluído no cabeçalho das requisições protegidas.

