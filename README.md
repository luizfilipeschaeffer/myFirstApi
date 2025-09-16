# My First API

API Spring Boot com PostgreSQL e Swagger para gerenciamento de usuários.

## Tecnologias Utilizadas

- **Java 17**
- **Spring Boot 3.2.0**
- **PostgreSQL** (banco de dados)
- **JPA/Hibernate** (ORM)
- **Swagger/OpenAPI 3** (documentação)
- **Maven** (gerenciamento de dependências)

## Pré-requisitos

- Java 17 ou superior
- Maven 3.6 ou superior
- PostgreSQL 12 ou superior

## Configuração do Banco de Dados

1. Instale e configure o PostgreSQL
2. Crie um banco de dados chamado `myfirstapi`:
   ```sql
   CREATE DATABASE myfirstapi;
   ```
3. Configure as credenciais no arquivo `application.yml` se necessário

## Como Executar

1. Clone o repositório
2. Navegue até o diretório do projeto
3. Execute o comando:
   ```bash
   mvn spring-boot:run
   ```

A API estará disponível em: `http://localhost:8080`

## Documentação da API

A documentação interativa da API está disponível através do Swagger UI:

- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **API Docs JSON**: http://localhost:8080/api-docs

## Endpoints Disponíveis

### Health Check
- `GET /api/health` - Verificar status da API
- `GET /api/health/info` - Informações da API

### Usuários
- `GET /api/users` - Listar todos os usuários
- `GET /api/users/{id}` - Buscar usuário por ID
- `POST /api/users` - Criar novo usuário
- `PUT /api/users/{id}` - Atualizar usuário
- `DELETE /api/users/{id}` - Deletar usuário

## Exemplo de Uso

### Criar um usuário
```bash
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{
    "name": "João Silva",
    "email": "joao@example.com",
    "phone": "(11) 99999-9999"
  }'
```

### Listar usuários
```bash
curl -X GET http://localhost:8080/api/users
```

## Estrutura do Projeto

```
src/
├── main/
│   ├── java/com/example/myfirstapi/
│   │   ├── MyFirstApiApplication.java
│   │   ├── config/
│   │   │   └── SwaggerConfig.java
│   │   ├── controller/
│   │   │   ├── UserController.java
│   │   │   └── HealthController.java
│   │   ├── model/
│   │   │   └── User.java
│   │   ├── repository/
│   │   │   └── UserRepository.java
│   │   └── service/
│   │       └── UserService.java
│   └── resources/
│       └── application.yml
└── test/
```

## Desenvolvimento

Para contribuir com o projeto:

1. Faça um fork do repositório
2. Crie uma branch para sua feature
3. Faça commit das suas mudanças
4. Faça push para a branch
5. Abra um Pull Request
