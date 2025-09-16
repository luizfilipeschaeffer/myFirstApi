# Configuração no Windows

## Pré-requisitos

1. **Java 17+**
   - Baixe e instale o Java 17 ou superior
   - Configure a variável de ambiente `JAVA_HOME`

2. **Maven**
   - Baixe e instale o Maven 3.6+
   - Adicione o Maven ao PATH do sistema

3. **Docker Desktop**
   - Instale o Docker Desktop para Windows
   - Certifique-se de que está rodando

## Execução Rápida

### Opção 1: Usando Docker (Recomendado)
```cmd
# 1. Iniciar PostgreSQL
docker-compose up -d postgres

# 2. Aguardar alguns segundos e executar a aplicação
mvn spring-boot:run
```

### Opção 2: Usando o script
```cmd
# Execute o script run.bat
run.bat
```

## Execução Manual

### 1. Configurar PostgreSQL
```cmd
# Iniciar PostgreSQL com Docker
docker-compose up -d postgres

# Verificar se está rodando
docker ps
```

### 2. Executar a Aplicação
```cmd
# Compilar e executar
mvn clean install
mvn spring-boot:run

# Ou executar com perfil específico
mvn spring-boot:run -Dspring-boot.run.profiles=local
```

## Acessar a API

- **API**: http://localhost:8080
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **Health Check**: http://localhost:8080/api/health

## Testar a API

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

### Usando curl (se disponível)
```cmd
# Listar usuários
curl -X GET http://localhost:8080/api/users

# Criar usuário
curl -X POST http://localhost:8080/api/users -H "Content-Type: application/json" -d "{\"name\":\"João Silva\",\"email\":\"joao@example.com\",\"phone\":\"(11) 99999-9999\"}"
```

## Solução de Problemas

### Erro de Conexão com PostgreSQL
- Verifique se o Docker está rodando
- Execute: `docker-compose logs postgres`

### Erro de Porta em Uso
- Altere a porta no `application.yml`:
  ```yaml
  server:
    port: 8081
  ```

### Erro de Java
- Verifique se o Java 17+ está instalado:
  ```cmd
  java -version
  ```

### Erro de Maven
- Verifique se o Maven está instalado:
  ```cmd
  mvn -version
  ```
