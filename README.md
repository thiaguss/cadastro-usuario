# Cadastro de Usuários - Spring Boot

Este é um projeto simples de **CRUD de Usuários** desenvolvido com **Spring Boot**, para estudo e prática de:

- Estrutura de camadas (`api/controller`, `business/service`, `domain/entities`, `infrastructure/repository`)
- Validação de entrada com **Bean Validation**
- Persistência com **Spring Data JPA**
- Banco de dados em memória com **H2**
- Documentação da API com **Swagger/OpenAPI**
- Uso de **DTOs (`record`)** para entrada e saída de dados
- Tratamento de exceções (`GlobalExceptionHandler`, `ErrorResponse`)
---

## Tecnologias

- [Java 17+](https://openjdk.org/projects/jdk/17/)
- [Spring Boot](https://spring.io/projects/spring-boot)
- [Spring Data JPA](https://spring.io/projects/spring-data-jpa)
- [H2 Database](https://www.h2database.com)
- [Lombok](https://projectlombok.org/)
- [Springdoc OpenAPI (Swagger UI)](https://springdoc.org/)

---

## Configuração do Projeto

### Dependências principais no `pom.xml`
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
	<artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>
<dependency>
	<groupId>org.springframework.boot</groupId>
	<artifactId>spring-boot-starter-web</artifactId>
</dependency>
<dependency>
	<groupId>com.h2database</groupId>
	<artifactId>h2</artifactId>
	<scope>runtime</scope>
</dependency>
<dependency>
	<groupId>org.projectlombok</groupId>
	<artifactId>lombok</artifactId>
    <scope>provided</scope>
</dependency>
<dependency>
     <groupId>org.springframework.boot</groupId>
     <artifactId>spring-boot-starter-validation</artifactId>
</dependency>
<dependency>
     <groupId>org.springdoc</groupId>
     <artifactId>springdoc-openapi-starter-webmvc-ui</artifactId>
     <version>2.8.8</version>
</dependency>
<dependency>
	 <groupId>org.springframework.boot</groupId>
	 <artifactId>spring-boot-starter-test</artifactId>
	 <scope>test</scope>
</dependency>

```
---

## Configuração do ``application.properties``
```properties
# -----------------------------
# DATABASE H2
# -----------------------------

# banco em memória
spring.datasource.url=jdbc:h2:mem:testdb

spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# -----------------------------
# HIBERNATE / JPA
# -----------------------------
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect

# cria/atualiza tabelas automaticamente
spring.jpa.hibernate.ddl-auto=update

# mostra queries no console
spring.jpa.show-sql=true

spring.jpa.properties.hibernate.format_sql=true

# -----------------------------
# H2 CONSOLE
# -----------------------------
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console

# -----------------------------
# LOGGING
# -----------------------------
logging.level.org.hibernate.SQL=DEBUG
logging.level.org.hibernate.type.descriptor.sql.BasicBinder=TRACE
```
---

## Como Rodar

1. **Clone o repositório**:
```bash
git clone https://github.com/thiaguss/cadastro-usuario.git
```
2. **Entre na pasta do projeto:**
```bash
cd cadastro-usuarios
```
3. **Rode a aplicação:**
```bash
mvn spring-boot:run
```
4. **Acesse:**

- API: http://localhost:8080/api/users
- Swagger UI: http://localhost:8080/swagger-ui/index.html
- Console H2: http://localhost:8080/h2-console

---

## Endpoints

### Criar usuário
```http
POST /api/users
```
### Body (DTO):
```json
{
"nome": "Thiago",
"email": "thiago@email.com",
"telefone": "82991066239"
}
```
### Buscar todos usuários
```http
GET /api/users
```

### Buscar usuário por email
```http
GET /api/users/{email}
```
### Atualizar usuário
```http
PUT /api/users/{id}
```

### Body (DTO - parcial):

```json
{
"nome": "Thiago Atualizado",
"email": "thiago.novo@email.com",
"telefone": "82991066240"
}
```
``Apenas os campos enviados são atualizados. O id não é enviado no body.``

### Deletar usuário por email
```http
DELETE /api/users/{email}
```

## Prints de Tela

### Swagger UI

![Swagger UI](docs/images/swagger.png)
#### Documentação interativa disponível em: 
http://localhost:8080/swagger-ui/index.html

### H2 Database
![Swagger UI](docs/images/H2.png)
#### Interface web do banco em memória: 
http://localhost:8080/swagger-ui/index.html
- **JDBC URL:** jdbc:h2:mem:testdb
- **User:** sa
- **Password:** (em branco)

---
## Estrutura de Pacotes

```
com.edu.cadastro_usuario
├── api
│   ├── config
│   │   └── SwaggerConfig.java
│   └── controller
│       └── UserController.java
└── dtos
│       └── UserResquestDTO.java
|       └── UserResponseDTO.java
└── exceptions
│       └── ErrorResponse.java
|       └── GlobalExceptionHandler.java
├── business
│   └── service
│       └── UserService.java
├── domain
│   └── entities
│       └── UserEntity.java
└── infrastructure
    └── repositories
        └── UserEntityRepository.java
```
---
## Observações

- O banco H2 é em **memória** → todos os dados somem ao encerrar a aplicação.
- O projeto usa **DTOs** (``record``) para entrada e saída de dados, garantindo:
  - Separação de camadas
  - Segurança (não expõe ``id``)
  - Validação de entrada com ``@Valid``

---

## Licença

Projeto desenvolvido apenas para estudo