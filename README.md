# API de Gerenciamento de Eventos 🚀

Este projeto é uma API RESTful completa para gerenciamento de eventos, desenvolvida em Java com Spring Boot. [cite_start]A aplicação permite o cadastro e gerenciamento de eventos, locais e participantes[cite: 2, 3], seguindo as melhores práticas de arquitetura em camadas.

Este é um projeto de portfólio que demonstra habilidades em desenvolvimento backend, design de API REST, persistência de dados com JPA e implementação de regras de negócio.

---

## ✨ Funcionalidades Principais

* [cite_start]**Gerenciamento de Eventos (CRUD):** Criar, listar, buscar por ID, atualizar e excluir eventos [cite: 41-45].
* [cite_start]**Gerenciamento de Locais (CRUD):** Criar e listar locais[cite: 47, 48].
* [cite_start]**Gerenciamento de Participantes (CRUD):** Criar e listar participantes[cite: 50, 51].
* [cite_start]**Inscrição em Eventos:** Endpoint para associar participantes a eventos (relação `ManyToMany` [cite: 38]).
* [cite_start]**Regra de Negócio (Capacidade):** A API impede que um participante se inscreva em um evento que já atingiu a capacidade máxima do seu local.
* **Tratamento de Exceções Profissional:** Uso de `@RestControllerAdvice` para retornar mensagens de erro claras e com os status HTTP corretos (404, 400) em vez de erros 500 genéricos.

---

## 🏛️ Arquitetura

[cite_start]O projeto segue uma arquitetura em camadas [cite: 4, 6] para garantir a separação de responsabilidades (Separation of Concerns) e facilitar a manutenção:

* **`Controller`:** Camada de API (endpoints) que recebe requisições HTTP e retorna respostas JSON.
* [cite_start]**`Service`:** Camada de serviço que contém toda a lógica de negócio [cite: 58] [cite_start](ex: validação de capacidade ).
* [cite_start]**`Repository`:** Camada de acesso a dados, usando interfaces Spring Data JPA [cite: 3, 56] para interagir com o banco.
* [cite_start]**`Model`:** Entidades JPA que representam as tabelas do banco de dados[cite: 54].
* [cite_start]**`DTO` (Data Transfer Object):** Objetos usados para transferir dados entre o cliente e a API, evitando a exposição de entidades.
* [cite_start]**`Mapper`:** Classes utilitárias para converter Entidades em DTOs e vice-versa[cite: 63].
* **`Exception`:** Classes customizadas de exceção e um handler global (`@ControllerAdvice`) para erros.

---

## 🛠️ Tecnologias Utilizadas

* **Java 17+**
* **Spring Boot**
* **Spring Web** (API REST)
* **Spring Data JPA** (Persistência de dados)
* [cite_start]**Bean Validation** (Validação de DTOs )
* **H2 Database** (Banco de dados em memória para desenvolvimento)
* **Maven** (Gerenciador de dependências)

---

## 🚀 Como Executar o Projeto

**Pré-requisitos:**
* JDK 17 ou superior
* Maven

**Passos:**

1.  **Clone o repositório:**
    ```bash
    git clone [URL-DO-SEU-REPOSITORIO]
    cd eventos
    ```

2.  **Execute a aplicação (via Maven Wrapper):**
    *No Linux/macOS:*
    ```bash
    ./mvnw spring-boot:run
    ```
    *No Windows:*
    ```bash
    mvnw.cmd spring-boot:run
    ```

3.  **Acesse a aplicação:**
    A API estará disponível em `http://localhost:8080`.
    Você pode acessar o console do banco H2 em `http://localhost:8080/h2-console` (use a JDBC URL `jdbc:h2:mem:eventosdb` para conectar).

---

## 🗺️ Endpoints da API

Aqui estão os principais endpoints disponíveis:

### [cite_start]Locais [cite: 46]
* [cite_start]`POST /locais`: Cadastra um novo local[cite: 47].
* [cite_start]`GET /locais`: Lista todos os locais[cite: 48].

### [cite_start]Participantes [cite: 49]
* [cite_start]`POST /participantes`: Cadastra um novo participante[cite: 50].
* [cite_start]`GET /participantes`: Lista todos os participantes[cite: 51].

### [cite_start]Eventos [cite: 40]
* [cite_start]`POST /eventos`: Cadastra um novo evento[cite: 41].
* [cite_start]`GET /eventos`: Lista todos os eventos[cite: 42].
* [cite_start]`GET /eventos/{id}`: Busca um evento por ID[cite: 43].
* [cite_start]`PUT /eventos/{id}`: Atualiza um evento[cite: 44].
* [cite_start]`DELETE /eventos/{id}`: Exclui um evento[cite: 45].

### Inscrições (Lógica ManyToMany)
* `POST /eventos/{eventoId}/participantes/{participanteId}`: Inscreve um participante em um evento (sujeito à regra de capacidade).
* `DELETE /eventos/{eventoId}/participantes/{participanteId}`: Remove um participante de um evento.