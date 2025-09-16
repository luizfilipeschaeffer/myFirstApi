# 🚀 Quick Start - My First API

## ⚡ Execução Rápida (Windows)

### 1. Pré-requisitos
- Java 17+ (obrigatório)
- Docker Desktop (obrigatório)
- ~~Maven 3.6+~~ (não necessário - usando Maven Wrapper)

### 2. Executar em 3 comandos

```cmd
# 1. Iniciar PostgreSQL
docker-compose up -d postgres

# 2. Aguardar 10 segundos
timeout /t 10 /nobreak

# 3. Executar aplicação (usando Maven Wrapper - não precisa instalar Maven)
.\mvnw.cmd spring-boot:run
```

**OU usar o script automático:**
```cmd
run.bat
```

### 3. Acessar a API

- **API**: http://localhost:8080
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **Health Check**: http://localhost:8080/api/health

## 🧪 Testar a API

### Usando PowerShell
```powershell
# Listar usuários
Invoke-RestMethod -Uri "http://localhost:8080/api/users" -Method GET

# Criar usuário
$user = @{
    name = "João Silva"
    email = "joao@example.com"
    phone = "(11) 99999-9999"
} | ConvertTo-Json

Invoke-RestMethod -Uri "http://localhost:8080/api/users" -Method POST -Body $user -ContentType "application/json"
```

### Usando Swagger UI
1. Acesse: http://localhost:8080/swagger-ui.html
2. Clique em "Try it out"
3. Preencha os dados
4. Clique em "Execute"

## 📁 Estrutura do Projeto

```
myFirstApi/
├── src/main/java/com/example/myfirstapi/
│   ├── MyFirstApiApplication.java          # Classe principal
│   ├── config/                             # Configurações
│   │   ├── SwaggerConfig.java
│   │   └── CorsConfig.java
│   ├── controller/                         # Controllers REST
│   │   ├── UserController.java
│   │   ├── HealthController.java
│   │   └── ApiController.java
│   ├── model/                              # Entidades JPA
│   │   └── User.java
│   ├── repository/                         # Repositórios JPA
│   │   └── UserRepository.java
│   ├── service/                            # Lógica de negócio
│   │   └── UserService.java
│   └── exception/                          # Tratamento de erros
│       └── GlobalExceptionHandler.java
├── src/main/resources/
│   ├── application.yml                     # Configuração principal
│   ├── application-local.yml              # Config local
│   ├── application-dev.yml                # Config desenvolvimento
│   ├── application-prod.yml               # Config produção
│   ├── data.sql                           # Dados iniciais
│   └── logback-spring.xml                 # Configuração de logs
├── src/test/                              # Testes
├── docker-compose.yml                     # PostgreSQL
├── pom.xml                                # Dependências Maven
└── README.md                              # Documentação completa
```

## 🔧 Comandos Úteis

```cmd
# Executar aplicação (usando Maven Wrapper)
.\mvnw.cmd spring-boot:run

# Executar com perfil específico
.\mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=local

# Executar testes
.\mvnw.cmd test

# Compilar projeto
.\mvnw.cmd clean compile

# Instalar dependências
.\mvnw.cmd clean install

# Ver logs do PostgreSQL
docker-compose logs postgres

# Parar PostgreSQL
docker-compose down
```

## 🐛 Solução de Problemas

### Erro: "Porta 8080 em uso"
```yaml
# Altere no application.yml
server:
  port: 8081
```

### Erro: "Conexão com PostgreSQL"
```cmd
# Verificar se PostgreSQL está rodando
docker ps

# Reiniciar PostgreSQL
docker-compose restart postgres
```

### Erro: "Java não encontrado"
```cmd
# Verificar versão do Java
java -version

# Deve ser Java 17 ou superior
```

## 📚 Documentação Completa

- [README.md](README.md) - Documentação completa
- [WINDOWS_SETUP.md](WINDOWS_SETUP.md) - Configuração detalhada para Windows
- [TESTING.md](TESTING.md) - Guia de testes

## 🎯 Próximos Passos

1. ✅ API funcionando
2. ✅ Swagger documentado
3. ✅ PostgreSQL configurado
4. ✅ Testes implementados
5. 🔄 Adicionar mais entidades
6. 🔄 Implementar autenticação
7. 🔄 Adicionar validações avançadas
8. 🔄 Implementar cache
