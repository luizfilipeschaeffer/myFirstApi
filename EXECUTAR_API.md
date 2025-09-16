# 🚀 Como Executar a API

## ✅ Solução do Problema "mvn não reconhecido"

O erro que você está vendo é porque o Maven não está instalado, mas **NÃO PRECISA INSTALAR**! O projeto já inclui o Maven Wrapper.

## 🎯 Comandos Corretos

### Opção 1: Script Automático (Mais Fácil)
```cmd
run.bat
```

### Opção 2: Execução Manual
```cmd
# 1. Iniciar PostgreSQL
docker-compose up -d postgres

# 2. Aguardar PostgreSQL inicializar
timeout /t 10 /nobreak

# 3. Executar aplicação Spring Boot
.\mvnw.cmd spring-boot:run
```

## 🔍 Verificação de Pré-requisitos

```cmd
# Verificar Java (deve ser 17+)
java -version

# Verificar Docker
docker --version

# Verificar Maven Wrapper
.\mvnw.cmd -version
```

## 🌐 Acessar a API

Após executar, acesse:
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

- [QUICK_START.md](QUICK_START.md) - Guia rápido
- [MAVEN_SETUP.md](MAVEN_SETUP.md) - Configuração do Maven
- [README.md](README.md) - Documentação completa
- [WINDOWS_SETUP.md](WINDOWS_SETUP.md) - Configuração para Windows
- [TESTING.md](TESTING.md) - Guia de testes

## 🎉 Resumo

- ✅ **Java 17+** - Obrigatório
- ✅ **Docker Desktop** - Obrigatório
- ❌ **Maven** - NÃO obrigatório (usando Maven Wrapper)
- ✅ **Maven Wrapper** - Já incluído no projeto

**Comando principal:**
```cmd
.\mvnw.cmd spring-boot:run
```
