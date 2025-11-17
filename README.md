# 📚 Sistema de Cadastro de Livros - Biblioteca Municipal

Sistema para gerenciamento de acervo de livros desenvolvido com Spring Boot, implementando operações CRUD completas via API REST.

## 🎯 Sobre o Projeto

Este projeto foi desenvolvido seguindo os princípios de **arquitetura em camadas** (Layered Architecture) e boas práticas de desenvolvimento, atendendo aos requisitos de uma biblioteca municipal para cadastrar e gerenciar seu acervo.

## 🏗️ Arquitetura

O projeto está dividido em 4 camadas distintas:

### 1. **Camada de Domínio** (`domain`)
- **Modelo**: Entidades de negócio (`Livro`)
- **Repositório**: Interfaces de acesso a dados
- **Exceções**: Exceções de negócio personalizadas

### 2. **Camada de Aplicação** (`application`)
- **Serviços**: Lógica de negócio e regras de validação
- **DTOs**: Objetos de transferência de dados
- **Transações**: Gerenciamento transacional com JPA

### 3. **Camada de Infraestrutura** (`infrastructure`)
- **Persistência**: Implementação dos repositórios com Spring Data JPA
- **Configurações**: Configurações do banco de dados H2

### 4. **Camada de Interface** (`interfaces`)
- **REST Controllers**: Endpoints da API
- **Exception Handlers**: Tratamento global de exceções

## 🚀 Tecnologias Utilizadas

- **Java 21**
- **Spring Boot 3.5.7**
- **Spring Data JPA**
- **H2 Database** (banco em memória)
- **Spring Validation**
- **JUnit 5**
- **Mockito**
- **Maven**

## 📋 Requisitos Funcionais Implementados

### RF01 - Cadastrar Livro
- ✅ Cadastro de livros com título, autor, ISBN, ano de publicação e quantidade em estoque
- ✅ Validação de ISBN único

### RF02 - Listar Livros
- ✅ Listagem de todos os livros
- ✅ Busca por ID
- ✅ Busca por ISBN

### RF03 - Atualizar Livro
- ✅ Atualização de dados do livro
- ✅ Validação de ISBN duplicado em outras entradas

### RF04 - Remover Livro
- ✅ Remoção de livros do catálogo
- ✅ Validação de existência antes da remoção

## 🔧 Instalação e Execução

### Pré-requisitos
- Java 17 ou superior instalado
- Maven instalado (ou usar o wrapper incluído no projeto)

### Passos para executar

1. **Clone o repositório**
```bash
git clone <url-do-repositorio>
cd livraria
```

2. **Compile o projeto**
```bash
mvnw clean install
```
*No Linux/Mac, use: `./mvnw clean install`*

3. **Execute a aplicação**
```bash
mvnw spring-boot:run
```
*No Linux/Mac, use: `./mvnw spring-boot:run`*

4. **Acesse a aplicação**
- API REST: `http://localhost:8080/api/livros`
- Console H2: `http://localhost:8080/h2-console`
  - JDBC URL: `jdbc:h2:mem:livrariadb`
  - Username: `sa`
  - Password: *(deixe em branco)*

## 📡 Endpoints da API

### Cadastrar Livro
```http
POST /api/livros
Content-Type: application/json

{
  "titulo": "Clean Code",
  "autor": "Robert C. Martin",
  "isbn": "978-0132350884",
  "anoPublicacao": 2008,
  "quantidadeEstoque": 10
}
```

### Listar Todos os Livros
```http
GET /api/livros
```

### Buscar Livro por ID
```http
GET /api/livros/{id}
```

### Buscar Livro por ISBN
```http
GET /api/livros/isbn/{isbn}
```

### Atualizar Livro
```http
PUT /api/livros/{id}
Content-Type: application/json

{
  "titulo": "Clean Code - Edição Atualizada",
  "autor": "Robert C. Martin",
  "isbn": "978-0132350884",
  "anoPublicacao": 2008,
  "quantidadeEstoque": 15
}
```

### Remover Livro
```http
DELETE /api/livros/{id}
```

## 🧪 Executar Testes

Para executar todos os testes unitários:

```bash
mvnw test
```

O projeto contém **12 testes unitários** cobrindo todas as operações CRUD:
- ✅ Cadastrar livro (sucesso e erro)
- ✅ Listar livros
- ✅ Buscar por ID (sucesso e erro)
- ✅ Buscar por ISBN (sucesso e erro)
- ✅ Atualizar livro (sucesso e erros)
- ✅ Remover livro (sucesso e erro)

## 📊 Estrutura de Pastas

```
livraria/
├── src/
│   ├── main/
│   │   ├── java/com/biblioteca/livraria/
│   │   │   ├── application/           # Camada de Aplicação
│   │   │   │   ├── dto/              # DTOs
│   │   │   │   └── service/          # Serviços (com @Transactional)
│   │   │   ├── domain/               # Camada de Domínio
│   │   │   │   ├── exception/        # Exceções de negócio
│   │   │   │   ├── model/            # Entidades
│   │   │   │   └── repository/       # Interfaces de repositório
│   │   │   ├── infrastructure/       # Camada de Infraestrutura
│   │   │   │   └── persistence/      # Implementação JPA
│   │   │   └── interfaces/           # Camada de Interface
│   │   │       └── rest/             # Controllers REST
│   │   └── resources/
│   │       └── application.properties
│   └── test/
│       └── java/com/biblioteca/livraria/
│           └── application/service/  # Testes unitários
├── pom.xml
└── README.md
```

## 🎓 Conceitos Aplicados

- **Separação em Camadas**: Arquitetura limpa e organizada
- **Inversão de Dependência**: Domínio independente de infraestrutura
- **Transações JPA**: Controle transacional com `@Transactional`
- **Validação de Dados**: Bean Validation (Jakarta Validation)
- **Tratamento de Exceções**: Exception handlers globais
- **Testes Unitários**: Cobertura completa das operações CRUD
- **DTOs**: Separação entre modelo de domínio e API
- **RESTful API**: Seguindo convenções REST

## 👨‍💻 Autor

Desenvolvido como projeto acadêmico para a disciplina de Desenvolvimento de Aplicações Corporativas.

## 📄 Licença

Este projeto é de uso educacional.

