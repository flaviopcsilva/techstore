# 🛒 Techstore — API REST

API REST para gerenciamento de produtos de uma loja virtual, desenvolvida com Java e Spring Boot, utilizando PostgreSQL como banco de dados.

O projeto tem como objetivo aplicar conceitos de desenvolvimento Back-End, arquitetura em camadas, persistência de dados, validação de informações e tratamento de exceções.

## 🚀 Tecnologias utilizadas

- **Java 21** — Linguagem de programação.
- **Spring Boot 4.2.0** — Framework para desenvolvimento da API.
- **Spring Data JPA** — Persistência e comunicação com o banco de dados.
- **Hibernate** — Mapeamento objeto-relacional (ORM).
- **PostgreSQL** — Banco de dados relacional.
- **Aiven** — Hospedagem do banco de dados PostgreSQL.
- **Maven** — Gerenciamento de dependências e compilação.
- **Insomnia** — Testes das requisições HTTP.

## 📌 Funcionalidades implementadas

- [x] Cadastro de produtos (CREATE).
- [x] Listagem de produtos (READ).
- [x] Consulta de produto por ID.
- [x] Atualização de produtos (UPDATE).
- [x] Exclusão de produtos (DELETE).
- [x] Integração com PostgreSQL.
- [x] Validação dos dados recebidos pela API.
- [x] Tratamento global de exceções.
- [x] Padronização das respostas de erro.

## 📂 Estrutura do projeto

```text
Techstore/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── Techstore/
│   │   │       ├── controller/
│   │   │       ├── model/
│   │   │       ├── repository/
│   │   │       ├── service/
│   │   │       ├── exception/
│   │   │       └── TechstoreApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## 🔗 Endpoints da API

A API disponibiliza os seguintes endpoints:

| Método HTTP | Endpoint         | Descrição               |
| ----------- | ---------------- | ----------------------- |
| GET         | `/produtos`      | Lista todos os produtos |
| GET         | `/produtos/{id}` | Busca produto por ID    |
| POST        | `/produtos`      | Cadastra um produto     |
| PUT         | `/produtos/{id}` | Atualiza um produto     |
| DELETE      | `/produtos/{id}` | Exclui um produto       |

## 📝 Exemplo de cadastro

**Requisição:**

```http
POST /produtos
Content-Type: application/json
```

**JSON:**

```json
{
  "nome": "Teclado Mecânico",
  "descricao": "Teclado mecânico RGB",
  "preco": 199.9,
  "quantidade": 10
}
```

**Resposta esperada:**

HTTP 201 Created.

```json
{
  "id": 1,
  "nome": "Teclado Mecânico",
  "descricao": "Teclado mecânico RGB",
  "preco": 199.9,
  "quantidade": 10
}
```

## 🛡️ Validação de dados

A API possui validações para impedir o cadastro de informações incorretas.

Regras implementadas:

- Nome obrigatório.
- Nome limitado a 150 caracteres.
- Preço obrigatório.
- Preço não pode ser negativo.
- Quantidade não pode ser negativa.

As validações são realizadas utilizando Jakarta Bean Validation e a anotação `@Valid`.

## ⚠️ Tratamento de exceções

A aplicação possui tratamento global de exceções utilizando `@RestControllerAdvice`.

As respostas de erro são organizadas em JSON, facilitando a identificação dos problemas durante a utilização da API.

## ⚙️ Como executar o projeto

### Pré-requisitos

- Java JDK 21 ou superior.
- PostgreSQL.
- Git.

### 1. Clonar o repositório

```bash
git clone URL_DO_SEU_REPOSITORIO
```

### 2. Entrar na pasta do projeto

```bash
cd techstore
```

### 3. Configurar o banco de dados

Configure a conexão com o PostgreSQL no arquivo `src/main/resources/application.properties`.

Utilize suas próprias credenciais e mantenha senhas e informações privadas fora do GitHub.

### 4. Compilar o projeto

No Windows:

```powershell
.\mvnw.cmd clean compile
```

### 5. Executar a aplicação

```powershell
.\mvnw.cmd spring-boot:run
```

A API estará disponível em:

```text
http://localhost:8080
```

## 🧪 Testes

Os endpoints foram testados utilizando o Insomnia, verificando:

- Cadastro de produtos.
- Consulta de produtos.
- Atualização de produtos.
- Exclusão de produtos.
- Validação de campos obrigatórios.
- Rejeição de valores inválidos.
- Respostas HTTP de sucesso e erro.

## 🎯 Objetivo do projeto

Este projeto faz parte do meu desenvolvimento como programador Back-End, com foco na construção de APIs REST utilizando Java, Spring Boot e PostgreSQL.

O desenvolvimento está sendo realizado de forma incremental, aplicando boas práticas de programação, organização de código, validação de dados e tratamento de exceções.

---

**Projeto:** Techstore  
**Categoria:** Desenvolvimento Back-End  
**Status:** Em desenvolvimento 🚧
