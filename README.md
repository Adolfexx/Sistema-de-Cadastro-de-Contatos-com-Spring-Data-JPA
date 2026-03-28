# Tarefa API - Demonstracao Spring Data JPA

Projeto composto por duas aplicacoes Spring Boot para demonstracao de persistencia com Spring Data JPA.

## Estrutura

- **tarefa-api-server** (porta 8080) - API REST com Spring Data JPA + H2
- **tarefa-api-client** (porta 8081) - Aplicacao web com Thymeleaf que consome a API

## Pre-requisitos

- Java 21+
- Maven 3.9+

## Como executar

### 1. Iniciar o servidor (primeiro)

```bash
cd tarefa-api-server
./mvnw spring-boot:run
```

O servidor inicia na porta 8080 com 5 tarefas de exemplo.

- API REST: http://localhost:8080/api/tarefas
- Swagger UI: http://localhost:8080/swagger-ui/index.html (documentacao interativa da API)
- Console H2: http://localhost:8080/h2-console (JDBC URL: `jdbc:h2:mem:tarefadb`, user: `sa`, sem senha)

### 2. Iniciar o cliente (depois)

```bash
cd tarefa-api-client
./mvnw spring-boot:run
```

Acesse a interface web em: http://localhost:8081/tarefas

## Endpoints da API

| Metodo | URL                          | Descricao              |
|--------|------------------------------|------------------------|
| GET    | /api/tarefas                 | Listar todas           |
| GET    | /api/tarefas/{id}            | Buscar por ID          |
| GET    | /api/tarefas/pendentes       | Listar pendentes       |
| GET    | /api/tarefas/pesquisa?titulo=| Pesquisar por titulo   |
| POST   | /api/tarefas                 | Criar tarefa           |
| PUT    | /api/tarefas/{id}            | Atualizar tarefa       |
| DELETE | /api/tarefas/{id}            | Deletar tarefa         |

## Tecnologias

- Spring Boot 4.x
- Spring Data JPA
- H2 Database (em memoria)
- SpringDoc OpenAPI (Swagger)
- Thymeleaf
- Bootstrap 5
- RestTemplate
