# 📘 Futuro do Trabalho -- API REST (FIAP 2025)

API desenvolvida para a *Global Solution 2025 -- O Futuro do Trabalho*,
FIAP.\
Gerencia **Usuários**, **Trilhas (Tracks)** e **Matrículas
(Enrollments)**, incluindo progresso, conclusão e cancelamento.

Construída com **Java 21 + Spring Boot 3** e **H2 Database em memória**.

## 🚀 Tecnologias Utilizadas

  Tecnologia        Uso
  ----------------- --------------------------
  Java 21           Linguagem principal
  Spring Boot 3     API REST
  Spring Data JPA   ORM e repositórios
  H2 Database       Banco em memória
  ModelMapper       Conversão DTO ↔ Entidade
  Lombok            Redução de boilerplate
  JUnit 5           Testes
  Mockito           Mocking

## 📁 Estrutura do Projeto

    src/main/java/com/fiap/futurotrabalho
    │
    ├── domain
    │   ├── User
    │   ├── Track
    │   ├── Enrollment
    │   └── EnrollmentStatus
    │
    ├── dto
    │   ├── UserDTO
    │   ├── TrackDTO
    │   ├── EnrollmentDTO
    │   └── EnrollmentCreateDTO
    │
    ├── resources
    │   ├── UserResource
    │   ├── TrackResource
    │   └── EnrollmentResource
    │
    ├── services
    │   ├── UserService
    │   ├── TrackService
    │   ├── EnrollmentService
    │   └── impl/
    │        ├── UserServiceImpl
    │        ├── TrackServiceImpl
    │        └── EnrollmentServiceImpl
    │
    └── repositories
        ├── UserRepository
        ├── TrackRepository
        └── EnrollmentRepository

## ⚙️ Configuração e Execução

### 1️⃣ Pré-requisitos

-   **Java 21**
-   **Maven 3.9+**

### 2️⃣ Rodar a aplicação

#### Executar via Maven

``` bash
mvn spring-boot:run
```

#### Executar via IntelliJ

Run → FuturotrabalhoApplication.java

### 3️⃣ Banco de Dados H2

Acessar o console:

👉 **http://localhost:8080/h2-console**

Configuração:

    JDBC URL: jdbc:h2:mem:futurotrabalho
    User: sa
    Password:

# 🧠 Endpoints da API + Exemplos Reais de Requisições

## 👤 USERS

### Criar usuário

**POST** `/users`

``` json
{
  "name": "Luiz",
  "email": "luiz@gmail.com"
}
```

### Listar usuários

**GET** `/users`

### Buscar usuário por ID

**GET** `/users/1`

### Atualizar usuário

**PUT** `/users/1`

### Deletar usuário

**DELETE** `/users/1`

## 📚 TRACKS

### Criar trilha

**POST** `/tracks`

``` json
{
  "title": "Java Backend",
  "description": "Trilha completa de Java 21 + Spring Boot 3",
  "duration": 12
}
```

### Listar trilhas

**GET** `/tracks`

### Buscar trilha

**GET** `/tracks/1`

### Atualizar trilha

**PUT** `/tracks/1`

### Deletar trilha

**DELETE** `/tracks/1`

## 🎓 ENROLLMENTS (Matrículas)

### Realizar matrícula

**POST** `/enrollments`

``` json
{
  "userId": 1,
  "trackId": 1
}
```

### Buscar matrícula por ID

**GET** `/enrollments/3`

### Listar matrículas de um usuário

**GET** `/enrollments/users/1`

### Atualizar progresso da trilha

**PATCH** `/enrollments/3/progress?progress=60`

### Concluir matrícula

**PATCH** `/enrollments/3/progress?progress=100`

### Cancelar matrícula

**DELETE** `/enrollments/3`

## 🧪 Testes

Rodar os testes:

``` bash
mvn test
```

## 👤 Desenvolvido com 💡 por:
- **Luiz Felipe Coelho Ramos** | RM: 5550774  
- **Vitor Musolino Teixeira** | RM: 555012  
- **Fernando Gonzales Alexandre** | RM: 555045  
- **Lucas Catroppa Piratininga Dias** | RM: 555450  
- **Gabriel Guerreiro Escobosa Vallejo** | RM: 554973  
