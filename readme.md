# Projetos de Sistemas Web com SQL - IFTM

Repositório contendo projetos desenvolvidos para a disciplina de Sistemas Web com SQL do curso do IFTM.

## Projetos

### 📦 ERP - Gestão Residencial
Sistema de gestão residencial com controle de pessoas, transações e relatórios financeiros.
- **Stack**: Java, Spring Boot, TypeScript
- **Features**: CRUD de pessoas e transações, geração de relatórios

### 🏦 Gestão Bancária
Sistema de gestão bancária com suporte a Docker e banco de dados.
- **Stack**: Java, Spring Boot, SQL
- **Features**: Operações bancárias, containerização com Docker
- **Setup**: `docker-compose up` ou `./run_locally.sh`

### 📝 Projeto CRUD
Projeto básico de CRUD com Spring Boot e JPA.
- **Stack**: Java, Spring Boot, JPA
- **Módulos**: Cartão, Cliente, Conta

### 📋 Projeto CRUD-JDBC
Projeto de CRUD utilizando JDBC para acesso ao banco de dados.
- **Stack**: Java, Spring Boot, JDBC
- **Database**: MySQL/MariaDB

## Tecnologias Utilizadas
- Java
- Spring Boot
- Maven
- MySQL
- TypeScript
- HTML/CSS

## Estrutura
Cada projeto possui sua própria estrutura Maven com:
- Código fonte em `src/main/java`
- Recursos em `src/main/resources`
- Templates HTML em `templates/`
- Testes em `src/test/java`
