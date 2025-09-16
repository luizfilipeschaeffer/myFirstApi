# Guia de Testes

## Executar Todos os Testes

```bash
mvn test
```

## Executar Testes com Relatório de Cobertura

```bash
mvn clean test jacoco:report
```

## Executar Aplicação em Modo de Teste

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=test
```

## Testes Disponíveis

### 1. Testes de Unidade
- `MyFirstApiApplicationTests` - Teste básico de contexto
- `UserControllerTest` - Testes de integração do controller

### 2. Testes de Integração
- Testes de API REST
- Testes de banco de dados (H2 em memória)

## Estrutura de Testes

```
src/test/
├── java/com/example/myfirstapi/
│   ├── MyFirstApiApplicationTests.java
│   └── controller/
│       └── UserControllerTest.java
└── resources/
    └── application-test.yml
```

## Configuração de Teste

- **Banco de Dados**: H2 em memória
- **Perfil**: `test`
- **Configuração**: `application-test.yml`

## Exemplos de Teste

### Teste de Criação de Usuário
```java
@Test
void shouldCreateUser() throws Exception {
    User user = new User("João Silva", "joao@example.com", "(11) 99999-9999");

    mockMvc.perform(post("/api/users")
                    .contentType(MediaType.APPLICATION_JSON)
                    .content(objectMapper.writeValueAsString(user)))
            .andExpect(status().isCreated())
            .andExpect(jsonPath("$.name").value("João Silva"));
}
```

### Teste de Listagem de Usuários
```java
@Test
void shouldGetAllUsers() throws Exception {
    // Dados de teste
    User user1 = new User("João Silva", "joao@example.com", "(11) 99999-9999");
    User user2 = new User("Maria Santos", "maria@example.com", "(11) 88888-8888");
    
    userRepository.save(user1);
    userRepository.save(user2);

    // Teste
    mockMvc.perform(get("/api/users"))
            .andExpect(status().isOk())
            .andExpect(jsonPath("$").isArray())
            .andExpect(jsonPath("$.length()").value(2));
}
```

## Cobertura de Testes

Para verificar a cobertura de testes:

```bash
mvn clean test jacoco:report
```

O relatório será gerado em: `target/site/jacoco/index.html`

## Executar Testes Específicos

```bash
# Executar apenas um teste
mvn test -Dtest=UserControllerTest

# Executar apenas um método de teste
mvn test -Dtest=UserControllerTest#shouldCreateUser
```

## Debug de Testes

Para executar testes em modo debug:

```bash
mvn test -Dmaven.surefire.debug
```

## Configurações de Teste

### application-test.yml
```yaml
spring:
  datasource:
    url: jdbc:h2:mem:testdb
    username: sa
    password: 
    driver-class-name: org.h2.Driver
  
  jpa:
    hibernate:
      ddl-auto: create-drop
    show-sql: true
    properties:
      hibernate:
        dialect: org.hibernate.dialect.H2Dialect
```
