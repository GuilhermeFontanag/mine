![GitHub](https://img.shields.io/badge/github-%23121011.svg?style=for-the-badge&logo=github&logoColor=white)  ![Spring](https://img.shields.io/badge/spring-%236DB33F.svg?style=for-the-badge&logo=spring&logoColor=white) ![MySQL](https://img.shields.io/badge/mysql-%234479A1.svg?style=for-the-badge&logo=mysql&logoColor=white) ![Git](https://img.shields.io/badge/git-%23F05033.svg?style=for-the-badge&logo=git&logoColor=white)  ![HTML5](https://img.shields.io/badge/html5-%23E34F26.svg?style=for-the-badge&logo=html5&logoColor=white) ![CSS](https://img.shields.io/badge/css-%23663399.svg?style=for-the-badge&logo=css&logoColor=white)



#  Mine — API de Gerenciamento de Jogos

API REST desenvolvida com **Spring Boot** para o cadastro, listagem e remoção de jogos, utilizando **Spring Data JPA** para persistência de dados em banco **MySQL**.

---

## Dependencias Utilizadas

- **Spring Web** (`spring-boot-starter-webmvc`)
- **Spring Data JPA** (`spring-boot-starter-data-jpa`)
- **MySQL Driver** (`mysql-connector-j`)

---

## Estrutura do Projeto

```text
src/main/java/com/_dt2/mine/
├── controllers/
│   └── GameController.java    # Endpoints REST da aplicação
├── entities/
│   └── Game.java              # Entidade JPA mapeada para o banco de dados
└── repositories/
    └── GameRepository.java    # Interface JpaRepository para acesso aos dados
```

---

##  Modelo de Dados (`Game`)

| Campo           | Tipo     | Descrição                                    |
| --------------- | -------- | -------------------------------------------- |
| ID            | `int`    | Identificador único (gerado automaticamente) |
| nome          | `String` | Nome do jogo                                 |
| genero       | `String` | Gênero do jogo (ex: RPG, Ação, Aventura)     |
| plataforma  | `String` | Plataforma disponível (ex: PC, PS5, Xbox)    |
| imagem     | `String` | URL ou caminho da imagem de capa             |
| anoLancamento | `int`    | Ano de lançamento                            |
| descricao     | `String` | Sinopse ou descrição do jogo                 |

---

##  Endpoints da API

**Base URL:** `/api/jogos`

| Método   | Endpoint          | Descrição                        |
| -------- | ----------------- | -------------------------------- |
| GET    | `/api/jogos`      | Lista todos os jogos cadastrados |
| POST   | `/api/jogos`      | Cadastra um novo jogo            |
| DELETE | `/api/jogos/{id}` | Remove um jogo pelo seu `ID`     |

### Exemplo de requisição (`POST /api/jogos`)

```json
{
  "nome": "The Witcher 3: Wild Hunt",
  "genero": "RPG",
  "plataforma": "PC",
  "imagem": "[https://exemplo.com/witcher3.jpg](https://exemplo.com/witcher3.jpg)",
  "anoLancamento": 2015,
  "descricao": "RPG de mundo aberto focado na história de Geralt de Rívia."
}
```

---

##  Como Executar o Projeto

### Pré-requisitos

- **JDK 25** instalado
- **Maven** instalado (ou uso do wrapper `./mvnw`)
- Servidor **MySQL** em execução

### 1. Configurar o banco de dados

Crie um banco de dados no MySQL e configure as credenciais no arquivo `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/nome_do_banco
spring.datasource.username=seu_usuario
spring.datasource.password=sua_senha

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 2. Executar a aplicação

Na raiz do projeto, execute:

```bash
./mvnw spring-boot:run
```

A API estará disponível em `http://localhost:8080/api/jogos`.