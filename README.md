# 🛒 Techstore — API REST

API REST para gerenciamento de produtos de uma loja virtual, desenvolvida com **Java 21 e Spring Boot**, utilizando PostgreSQL como banco de dados.

O projeto tem como objetivo aplicar conceitos de desenvolvimento Back-End, arquitetura em camadas, persistência de dados, validação de informações, tratamento global de exceções e documentação de APIs.

A aplicação possui operações completas de CRUD (Create, Read, Update e Delete), permitindo cadastrar, consultar, atualizar e excluir produtos.

## 🚀 Tecnologias utilizadas

- **Java 21** — Linguagem de programação.
- **Spring Boot 4.2.0** — Framework para desenvolvimento da API.
- **Spring Web MVC** — Desenvolvimento dos endpoints REST.
- **Spring Data JPA** — Persistência e comunicação com o banco de dados.
- **Hibernate** — Mapeamento objeto-relacional (ORM).
- **Jakarta Bean Validation** — Validação dos dados recebidos pela API.
- **PostgreSQL** — Banco de dados relacional.
- **Aiven** — Hospedagem do banco de dados PostgreSQL.
- **Maven** — Gerenciamento de dependências e compilação.
- **Docker** — Containerização da aplicação.
- **Swagger / OpenAPI** — Documentação e exploração dos endpoints.
- **Insomnia** — Testes das requisições HTTP.
- **Render** — Hospedagem da API.

## 🌐 Aplicação em produção

A API está publicada e pode ser acessada pelos seguintes endereços:

- **API:** https://techstore-glt1.onrender.com
- **Documentação Swagger:** https://techstore-glt1.onrender.com/swagger-ui/index.html

O banco de dados PostgreSQL utilizado pela aplicação está hospedado na plataforma Aiven.

## 📌 Funcionalidades implementadas

- [x] Cadastro de produtos (CREATE).
- [x] Listagem de todos os produtos (READ).
- [x] Consulta de produto por ID.
- [x] Atualização de produtos (UPDATE).
- [x] Exclusão de produtos (DELETE).
- [x] Integração com PostgreSQL.
- [x] Persistência de dados utilizando Spring Data JPA e Hibernate.
- [x] Validação dos dados recebidos pela API.
- [x] Tratamento global de exceções.
- [x] Padronização das respostas de erro.
- [x] Documentação dos endpoints com Swagger/OpenAPI.
- [x] Configuração de variáveis de ambiente para conexão com o banco.
- [x] Containerização utilizando Docker.
- [x] Deploy da aplicação no Render.

## 📂 Estrutura do projeto

```text
Techstore/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── Techstore/
│   │   │       ├── config/
│   │   │       │   └── OpenApiConfig.java
│   │   │       │
│   │   │       ├── controller/
│   │   │       │   └── ProdutoController.java
│   │   │       │
│   │   │       ├── model/
│   │   │       │   └── Produto.java
│   │   │       │
│   │   │       ├── repository/
│   │   │       │   └── ProdutoRepository.java
│   │   │       │
│   │   │       ├── service/
│   │   │       │   └── ProdutoService.java
│   │   │       │
│   │   │       ├── exception/
│   │   │       │   └── GlobalExceptionHandler.java
│   │   │       │
│   │   │       └── TechstoreApplication.java
│   │   │
│   │   └── resources/
│   │       └── application.properties
│   │
│   └── test/
│
├── .gitignore
├── Dockerfile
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

**JSON enviado:**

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

A API possui validações para impedir o cadastro ou a atualização de informações incorretas.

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

Esse tratamento permite apresentar mensagens mais claras quando ocorrem erros de validação ou outras exceções durante o processamento das requisições.

## 📖 Documentação Swagger / OpenAPI

A documentação da API foi implementada utilizando Swagger/OpenAPI.

Por meio da interface Swagger UI, é possível:

- Visualizar os endpoints disponíveis.
- Consultar os métodos HTTP utilizados.
- Verificar os parâmetros e os dados esperados.
- Visualizar os modelos de requisição e resposta.
- Executar requisições diretamente pela interface.

**Acessar documentação:**

https://techstore-glt1.onrender.com/swagger-ui/index.html

## ⚙️ Como executar o projeto localmente

### Pré-requisitos

- Java JDK 21 ou superior.
- Git.
- Acesso a uma instância PostgreSQL.
- Conexão com a internet para baixar as dependências Maven.

### 1. Clonar o repositório

```bash
git clone https://github.com/flaviopcsilva/techstore
```

### 2. Entrar na pasta do projeto

```bash
cd techstore
```

### 3. Configurar as variáveis de ambiente

A aplicação utiliza variáveis de ambiente para armazenar os dados de conexão com o PostgreSQL.

Configure as seguintes variáveis:

| Variável      | Descrição                       |
| ------------- | ------------------------------- |
| `DB_URL`      | Endereço JDBC do banco de dados |
| `DB_USERNAME` | Usuário do banco de dados       |
| `DB_PASSWORD` | Senha do banco de dados         |

Exemplo de configuração do endereço:

```text
DB_URL=jdbc:postgresql://localhost:5432/techstore
```

Configure também o usuário e a senha correspondentes à sua instalação do PostgreSQL.

**Importante:** não coloque senhas ou credenciais reais diretamente no código ou no repositório GitHub.

### 4. Compilar o projeto

No Windows, execute:

```powershell
.\mvnw.cmd clean compile
```

### 5. Executar a aplicação

```powershell
.\mvnw.cmd spring-boot:run
```

A API estará disponível localmente em:

```text
http://localhost:8080
```

### 6. Acessar o Swagger localmente

```text
http://localhost:8080/swagger-ui/index.html
```

## 🐳 Docker

O projeto possui um `Dockerfile` com construção em múltiplas etapas (_multi-stage build_).

Essa configuração permite compilar a aplicação utilizando uma imagem Maven e executar o arquivo JAR em uma imagem menor, baseada no Java Runtime Environment.

Para gerar a imagem Docker:

```bash
docker build -t techstore .
```

Para executar o container:

```bash
docker run -p 8080:8080 techstore
```

A conexão com o PostgreSQL deve ser configurada por meio das variáveis de ambiente necessárias à aplicação.

## ☁️ Deploy e infraestrutura

A aplicação utiliza duas plataformas para disponibilizar o sistema:

- **Render:** hospedagem da API Spring Boot.
- **Aiven:** hospedagem do banco de dados PostgreSQL.

As credenciais e os dados de conexão são configurados por variáveis de ambiente no ambiente de produção, evitando deixar informações sensíveis expostas no código-fonte.

O Dockerfile permite que o Render construa e execute a aplicação em um ambiente containerizado.

## 🧪 Testes

Os endpoints foram testados utilizando o Insomnia e também pela interface Swagger, verificando:

- Cadastro de produtos.
- Consulta de todos os produtos.
- Consulta de produto por ID.
- Atualização de produtos.
- Exclusão de produtos.
- Validação de campos obrigatórios.
- Rejeição de valores inválidos.
- Respostas HTTP de sucesso e erro.
- Integração com o banco de dados PostgreSQL.

## 🎯 Objetivo do projeto

Este projeto faz parte do meu desenvolvimento como programador Back-End, com foco na construção de APIs REST utilizando Java, Spring Boot e PostgreSQL.

O desenvolvimento está sendo realizado de forma incremental, aplicando boas práticas de programação, organização em camadas, persistência de dados, validação de informações, tratamento de exceções, documentação e publicação de aplicações.

---

**Projeto:** Techstore  
**Categoria:** Desenvolvimento Back-End  
**Status:** Em desenvolvimento 🚧
