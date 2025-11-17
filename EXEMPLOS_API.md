# Exemplos de Uso da API - Sistema de Cadastro de Livros

Este arquivo contém exemplos práticos de como usar a API REST.

## Endpoints Disponíveis

### 1. Cadastrar um Novo Livro
```bash
POST http://localhost:8080/api/livros
Content-Type: application/json

{
  "titulo": "Clean Code",
  "autor": "Robert C. Martin",
  "isbn": "978-0132350884",
  "anoPublicacao": 2008,
  "quantidadeEstoque": 10
}
```

**Resposta (201 Created):**
```json
{
  "id": 1,
  "titulo": "Clean Code",
  "autor": "Robert C. Martin",
  "isbn": "978-0132350884",
  "anoPublicacao": 2008,
  "quantidadeEstoque": 10,
  "dataCadastro": "2025-11-17T09:00:00",
  "dataAtualizacao": "2025-11-17T09:00:00"
}
```

### 2. Listar Todos os Livros
```bash
GET http://localhost:8080/api/livros
```

**Resposta (200 OK):**
```json
[
  {
    "id": 1,
    "titulo": "Clean Code",
    "autor": "Robert C. Martin",
    "isbn": "978-0132350884",
    "anoPublicacao": 2008,
    "quantidadeEstoque": 10,
    "dataCadastro": "2025-11-17T09:00:00",
    "dataAtualizacao": "2025-11-17T09:00:00"
  },
  {
    "id": 2,
    "titulo": "Domain-Driven Design",
    "autor": "Eric Evans",
    "isbn": "978-0321125217",
    "anoPublicacao": 2003,
    "quantidadeEstoque": 5,
    "dataCadastro": "2025-11-17T09:05:00",
    "dataAtualizacao": "2025-11-17T09:05:00"
  }
]
```

### 3. Buscar Livro por ID
```bash
GET http://localhost:8080/api/livros/1
```

**Resposta (200 OK):**
```json
{
  "id": 1,
  "titulo": "Clean Code",
  "autor": "Robert C. Martin",
  "isbn": "978-0132350884",
  "anoPublicacao": 2008,
  "quantidadeEstoque": 10,
  "dataCadastro": "2025-11-17T09:00:00",
  "dataAtualizacao": "2025-11-17T09:00:00"
}
```

### 4. Buscar Livro por ISBN
```bash
GET http://localhost:8080/api/livros/isbn/978-0132350884
```

**Resposta (200 OK):**
```json
{
  "id": 1,
  "titulo": "Clean Code",
  "autor": "Robert C. Martin",
  "isbn": "978-0132350884",
  "anoPublicacao": 2008,
  "quantidadeEstoque": 10,
  "dataCadastro": "2025-11-17T09:00:00",
  "dataAtualizacao": "2025-11-17T09:00:00"
}
```

### 5. Atualizar Livro
```bash
PUT http://localhost:8080/api/livros/1
Content-Type: application/json

{
  "titulo": "Clean Code - Edição Atualizada",
  "autor": "Robert C. Martin",
  "isbn": "978-0132350884",
  "anoPublicacao": 2008,
  "quantidadeEstoque": 15
}
```

**Resposta (200 OK):**
```json
{
  "id": 1,
  "titulo": "Clean Code - Edição Atualizada",
  "autor": "Robert C. Martin",
  "isbn": "978-0132350884",
  "anoPublicacao": 2008,
  "quantidadeEstoque": 15,
  "dataCadastro": "2025-11-17T09:00:00",
  "dataAtualizacao": "2025-11-17T09:10:00"
}
```

### 6. Remover Livro
```bash
DELETE http://localhost:8080/api/livros/1
```

**Resposta (204 No Content)**

## Tratamento de Erros

### Livro Não Encontrado (404)
```json
{
  "status": 404,
  "message": "Livro não encontrado com ID: 999",
  "timestamp": "2025-11-17T09:15:00"
}
```

### ISBN Duplicado (409)
```json
{
  "status": 409,
  "message": "Já existe um livro cadastrado com o ISBN: 978-0132350884",
  "timestamp": "2025-11-17T09:15:00"
}
```

### Erro de Validação (400)
```json
{
  "status": 400,
  "message": "Erro de validação",
  "timestamp": "2025-11-17T09:15:00",
  "errors": {
    "titulo": "Título é obrigatório",
    "isbn": "ISBN é obrigatório",
    "anoPublicacao": "Ano de publicação inválido"
  }
}
```

## Testando com cURL

### Cadastrar Livro
```bash
curl -X POST http://localhost:8080/api/livros \
  -H "Content-Type: application/json" \
  -d "{\"titulo\":\"Clean Code\",\"autor\":\"Robert C. Martin\",\"isbn\":\"978-0132350884\",\"anoPublicacao\":2008,\"quantidadeEstoque\":10}"
```

### Listar Livros
```bash
curl http://localhost:8080/api/livros
```

### Buscar por ID
```bash
curl http://localhost:8080/api/livros/1
```

### Atualizar Livro
```bash
curl -X PUT http://localhost:8080/api/livros/1 \
  -H "Content-Type: application/json" \
  -d "{\"titulo\":\"Clean Code - Updated\",\"autor\":\"Robert C. Martin\",\"isbn\":\"978-0132350884\",\"anoPublicacao\":2008,\"quantidadeEstoque\":15}"
```

### Remover Livro
```bash
curl -X DELETE http://localhost:8080/api/livros/1
```

## Testando com PowerShell

### Cadastrar Livro
```powershell
$body = @{
    titulo = "Clean Code"
    autor = "Robert C. Martin"
    isbn = "978-0132350884"
    anoPublicacao = 2008
    quantidadeEstoque = 10
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/api/livros" -Method POST -Body $body -ContentType "application/json"
```

### Listar Livros
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/livros" -Method GET
```

### Buscar por ID
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/livros/1" -Method GET
```

### Atualizar Livro
```powershell
$body = @{
    titulo = "Clean Code - Updated"
    autor = "Robert C. Martin"
    isbn = "978-0132350884"
    anoPublicacao = 2008
    quantidadeEstoque = 15
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/api/livros/1" -Method PUT -Body $body -ContentType "application/json"
```

### Remover Livro
```powershell
Invoke-RestMethod -Uri "http://localhost:8080/api/livros/1" -Method DELETE
```

