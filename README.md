# Cadastro de Pessoas

Projeto desenvolvido com o objetivo de praticar a integração entre **Java**, **JDBC** e **MySQL**, utilizando 
o **MySQL Workbench** para criação e gerenciamento do banco de dados.

## Funcionalidades

- Cadastrar pessoas
- Listar todas as pessoas
- Listar maiores de idade
- Listar menores de idade
- Atualizar dados de uma pessoa
- Excluir pessoas

## Tecnologias utilizadas

- Java
- JDBC
- MySQL
- MySQL Workbench

## Objetivo

Este projeto foi desenvolvido como prática de estudos para aprender:

- Conexão com banco de dados utilizando JDBC
- Operações CRUD (Create, Read, Update e Delete)
- Consultas SQL
- Utilização de `PreparedStatement` e `ResultSet`
- Organização básica de um projeto Java integrado ao MySQL

## Estrutura do projeto

```
src/
├── AdicionarPessoas.java
├── AtualizarPessoa.java
├── DeletarPessoa.java
├── FabricaConexao.java
├── Main.java
├── Menu.java
├── Pessoa.java
└── VerPessoas.java
```

## Observação

O arquivo `pessoas.properties` não está incluído no repositório por conter as credenciais de acesso ao 
banco de dados.