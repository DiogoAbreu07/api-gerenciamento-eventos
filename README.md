# API de Gerenciamento de Eventos 🚀

Este projeto é uma API RESTful completa para gerenciamento de eventos, desenvolvida em Java com Spring Boot. A aplicação permite o cadastro e gerenciamento de eventos, locais e participantes, seguindo as melhores práticas de arquitetura em camadas.

Este é um projeto de portfólio que demonstra habilidades em desenvolvimento backend, design de API REST, persistência de dados com JPA e implementação de regras de negócio.

---

## ✨ Funcionalidades Principais

* **Gerenciamento de Eventos (CRUD):** Criar, listar, buscar por ID, atualizar e excluir eventos.
* **Gerenciamento de Locais (CRUD):** Criar e listar locais.
* **Gerenciamento de Participantes (CRUD):** Criar e listar participantes.
* **Inscrição em Eventos:** Endpoint para associar participantes a eventos (relação `ManyToMany`).
* **Regra de Negócio (Capacidade):** A API impede que um participante se inscreva em um evento que já atingiu a capacidade máxima do seu local.
* **Tratamento de Exceções Profissional:** Uso de `@RestControllerAdvice` para retornar mensagens de erro claras e com os status HTTP corretos (404, 400) em vez de erros 500 genéricos.

---

## 🏛️ Arquitetura

O projeto segue uma arquitetura em camadas para garantir a separação de responsabilidades (Separation of Concerns) e facilitar a manutenção:

* **`Controller`:** Camada de API (endpoints) que recebe requisições HTTP e retorna respostas JSON.
* **`Service`:** Camada de serviço que contém toda a lógica de negócio (ex: validação de capacidade).
* **`Repository`:** Camada de acesso a dados, usando interfaces Spring Data JPA para interagir com o banco.
* **`Model`:** Entidades JPA que representam as tabelas do banco de dados.
* **`DTO` (Data Transfer Object):** Objetos usados para transferir dados entre o cliente e a API, evitando a exposição de entidades.
* **`Mapper`:** Classes utilitárias para converter Entidades em DTOs e vice-versa.
* **`Exception`:** Classes customizadas de exceção e um handler global (`@ControllerAdvice`) para erros.

---

## 🛠️ Tecnologias Utilizadas

* **Java 17+**
* **Spring Boot**
* **Spring Web** (API REST)
* **Spring Data JPA** (Persistência de dados)
* **Bean Validation** (Validação de DTOs)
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

### Locais
* `POST /locais`: Cadastra um novo local.
* `GET /locais`: Lista todos os locais.

### Participantes
* `POST /participantes`: Cadastra um novo participante.
* `GET /participantes`: Lista todos os participantes.

### Eventos
* `POST /eventos`: Cadastra um novo evento.
* `GET /eventos`: Lista todos os eventos.
* `GET /eventos/{id}`: Busca um evento por ID.
* `PUT /eventos/{id}`: Atualiza um evento.
* `DELETE /eventos/{id}`: Exclui um evento.

### Inscrições (Lógica ManyToMany)
* `POST /eventos/{eventoId}/participantes/{participanteId}`: Inscreve um participante em um evento (sujeito à regra de capacidade).
* `DELETE /eventos/{eventoId}/participantes/{participanteId}`: Remove um participante de um evento.