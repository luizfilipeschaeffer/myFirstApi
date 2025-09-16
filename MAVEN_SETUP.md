# 🔧 Configuração do Maven

## ❌ Problema: "mvn não é reconhecido"

Se você está vendo o erro:
```
mvn: The term 'mvn' is not recognized as the name of a cmdlet, function, script file, or operable program.
```

## ✅ Soluções

### Solução 1: Usar Maven Wrapper (Recomendado - Mais Fácil)

O projeto já inclui o Maven Wrapper, então você **NÃO precisa instalar Maven**:

```cmd
# Em vez de: mvn spring-boot:run
# Use: .\mvnw.cmd spring-boot:run

.\mvnw.cmd spring-boot:run
```

**Comandos com Maven Wrapper:**
```cmd
# Executar aplicação
.\mvnw.cmd spring-boot:run

# Executar testes
.\mvnw.cmd test

# Compilar projeto
.\mvnw.cmd clean compile

# Instalar dependências
.\mvnw.cmd clean install
```

### Solução 2: Instalar Maven (Opcional)

Se você quiser instalar o Maven mesmo assim:

#### Opção A: Via Chocolatey
```powershell
# Instalar Chocolatey (se não tiver)
Set-ExecutionPolicy Bypass -Scope Process -Force; [System.Net.ServicePointManager]::SecurityProtocol = [System.Net.ServicePointManager]::SecurityProtocol -bor 3072; iex ((New-Object System.Net.WebClient).DownloadString('https://community.chocolatey.org/install.ps1'))

# Instalar Maven
choco install maven

# Verificar instalação
mvn -version
```

#### Opção B: Instalação Manual
1. **Baixar Maven:**
   - Acesse: https://maven.apache.org/download.cgi
   - Baixe: `apache-maven-3.9.5-bin.zip`

2. **Extrair:**
   - Extraia para: `C:\Program Files\Apache\maven`

3. **Configurar PATH:**
   - Abra "Variáveis de Ambiente"
   - Adicione ao PATH: `C:\Program Files\Apache\maven\bin`

4. **Verificar:**
   ```cmd
   mvn -version
   ```

## 🚀 Execução Rápida (Recomendada)

**Use o script automático:**
```cmd
run.bat
```

**Ou execute manualmente:**
```cmd
# 1. Iniciar PostgreSQL
docker-compose up -d postgres

# 2. Aguardar
timeout /t 10 /nobreak

# 3. Executar aplicação
mvnw.cmd spring-boot:run
```

## 📋 Verificação de Pré-requisitos

```cmd
# Verificar Java
java -version
# Deve mostrar Java 17 ou superior

# Verificar Docker
docker --version
# Deve mostrar versão do Docker

# Verificar Maven Wrapper
.\mvnw.cmd -version
# Deve mostrar versão do Maven
```

## 🎯 Resumo

- ✅ **Java 17+** - Obrigatório
- ✅ **Docker Desktop** - Obrigatório  
- ❌ **Maven** - NÃO obrigatório (usando Maven Wrapper)
- ✅ **Maven Wrapper** - Já incluído no projeto

**Comando principal:**
```cmd
.\mvnw.cmd spring-boot:run
```
