# PetCare

API REST para gerenciamento de uma clínica veterinária, desenvolvida como projeto acadêmico para a disciplina de **Programação Orientada a Objetos para Web II**.

O sistema permite cadastrar e gerenciar proprietários, pets, consultas veterinárias e usuários, utilizando Java, Spring Boot e PostgreSQL. A aplicação também conta com autenticação e autorização utilizando Spring Security e JWT, além de execução em containers Docker.

## Tecnologias utilizadas

- Java 21
- Spring Boot 4.1.1
- Spring Security
- Spring Data JPA
- Hibernate
- PostgreSQL 17
- Maven
- Flyway
- Swagger / OpenAPI
- Bean Validation
- Lombok
- Auth0 Java JWT
- Docker
- Docker Compose

## Funcionalidades

O sistema possui quatro principais recursos:

### Proprietários

- Cadastro de proprietários;
- Listagem e consulta por UUID;
- Atualização de dados;
- Exclusão;
- Validação de nome, e-mail e telefone;
- Endereço incorporado com `@Embeddable` e `@Embedded`.

### Pets

- Cadastro de pets;
- Listagem e consulta por UUID;
- Busca de pets por proprietário;
- Atualização completa com PUT;
- Atualização parcial com PATCH;
- Exclusão;
- Associação com proprietário.

### Consultas veterinárias

- Cadastro de consultas;
- Listagem e consulta por UUID;
- Atualização;
- Exclusão;
- Associação com pet.

### Usuários

- Cadastro de usuários;
- Listagem de usuários;
- Consulta por ID;
- Armazenamento de senhas criptografadas com BCrypt;
- Autenticação utilizando login e senha;
- Geração e validação de tokens JWT;
- Controle de acesso por permissões.

## Recursos da API

A aplicação utiliza os seguintes recursos do Spring Boot e Spring Data JPA:

- Mapeamento de entidades com JPA e Hibernate;
- Repositórios utilizando `JpaRepository`;
- Relacionamentos `OneToMany` e `ManyToOne`;
- Identificadores UUID para acesso aos recursos clínicos pela API;
- Ocultação dos IDs numéricos nas respostas JSON das entidades clínicas;
- Consultas personalizadas utilizando `@Query`;
- DTO (Data Transfer Object) para controlar os dados retornados;
- Atualização parcial com PATCH;
- Dirty Checking para detectar alterações em entidades gerenciadas;
- Validação de dados com Bean Validation;
- Tratamento personalizado de erros HTTP;
- Respostas HTTP utilizando `ResponseEntity`;
- Migrações do banco de dados com Flyway.

## Segurança e autenticação

A aplicação utiliza **Spring Security** para autenticação e autorização dos usuários.

### Autenticação JWT

O processo de autenticação utiliza JSON Web Token (JWT).

O fluxo funciona da seguinte maneira:

1. O usuário envia seu login e senha para o endpoint `/login`.
2. O Spring Security verifica as credenciais utilizando BCrypt.
3. Após a autenticação, a API gera um token JWT.
4. O cliente utiliza o token nas requisições seguintes.
5. Um filtro intercepta as requisições, valida o token e identifica o usuário autenticado.

O token deve ser enviado no cabeçalho HTTP `Authorization`, utilizando o formato:

```text
Authorization: Bearer SEU_TOKEN
```

Os tokens possuem validade de duas horas.

### Perfis de acesso

A aplicação possui dois perfis de autorização:

| Perfil | Permissões |
|---|---|
| `ROLE_ADMIN` | Gerenciamento de usuários, proprietários, pets e consultas |
| `ROLE_FUNCIONARIO` | Acesso aos proprietários, pets e consultas |

O cadastro e a consulta de usuários são restritos ao perfil administrador.

O endpoint de login permanece público, permitindo que usuários realizem a autenticação.

### Endpoints de autenticação e usuários

| Método HTTP | Endpoint | Descrição | Acesso |
|---|---|---|---|
| POST | `/login` | Autenticar usuário e gerar JWT | Público |
| POST | `/usuarios` | Cadastrar usuário | ADMIN |
| GET | `/usuarios` | Listar usuários | ADMIN |
| GET | `/usuarios/{id}` | Buscar usuário | ADMIN |

## Endpoints da API

As rotas de identificação individual de Proprietários, Pets e Consultas utilizam UUID. Os endpoints de Usuários utilizam ID numérico.

### Proprietários

| Método HTTP | Endpoint | Descrição |
|---|---|---|
| POST | `/proprietarios` | Cadastrar proprietário |
| GET | `/proprietarios` | Listar proprietários |
| GET | `/proprietarios/{uuid}` | Buscar proprietário |
| PUT | `/proprietarios/{uuid}` | Atualizar proprietário |
| DELETE | `/proprietarios/{uuid}` | Excluir proprietário |

### Pets

| Método HTTP | Endpoint | Descrição |
|---|---|---|
| POST | `/pets` | Cadastrar pet |
| GET | `/pets` | Listar pets |
| GET | `/pets/{uuid}` | Buscar pet |
| GET | `/pets/proprietario/{uuid}` | Listar pets por proprietário |
| PUT | `/pets/{uuid}` | Atualizar pet |
| PATCH | `/pets/{uuid}` | Atualizar parcialmente um pet |
| DELETE | `/pets/{uuid}` | Excluir pet |

### Consultas

| Método HTTP | Endpoint | Descrição |
|---|---|---|
| POST | `/consultas` | Cadastrar consulta |
| GET | `/consultas` | Listar consultas |
| GET | `/consultas/{uuid}` | Buscar consulta |
| PUT | `/consultas/{uuid}` | Atualizar consulta |
| DELETE | `/consultas/{uuid}` | Excluir consulta |

### Códigos HTTP

| Código | Descrição |
|---|---|
| 200 | Requisição realizada com sucesso |
| 201 | Recurso criado |
| 204 | Recurso excluído com sucesso, sem corpo de resposta |
| 400 | Dados inválidos ou credenciais recusadas pelo endpoint de login |
| 403 | Acesso não autorizado ou permissão insuficiente |
| 404 | Recurso não encontrado |

## Relacionamentos entre entidades

O sistema possui dois relacionamentos bidirecionais:

- **Proprietário e Pet:** um proprietário pode possuir vários pets, enquanto cada pet pertence a um proprietário.
- **Pet e Consulta:** um pet pode possuir várias consultas, enquanto cada consulta está associada a um pet.

Os relacionamentos são implementados utilizando `@OneToMany` e `@ManyToOne`.

## Identificação dos recursos

As entidades clínicas possuem IDs numéricos gerados pelo banco de dados e UUIDs gerados pelo Hibernate.

Os UUIDs são utilizados nas rotas da API para identificar Proprietários, Pets e Consultas. Os IDs numéricos permanecem como chaves primárias internas e não são exibidos nas respostas JSON dessas entidades.

A entidade Usuário utiliza ID numérico para identificação.

Para estabelecer relacionamentos em requisições de cadastro e atualização, o ID numérico da entidade relacionada pode ser enviado no corpo da requisição.

## DTO e atualização parcial

A aplicação utiliza objetos DTO para controlar quais informações são transmitidas pela API.

O `PetDTO` disponibiliza apenas os dados selecionados de um pet:

- UUID;
- Nome;
- Espécie;
- Raça;
- Idade.

A aplicação também possui `PetPatchDTO`, utilizado para receber os campos opcionais nas atualizações parciais de pets.

O `DadosUsuario` permite retornar informações dos usuários sem expor suas senhas.

## Banco de dados

O projeto utiliza **PostgreSQL 17** como banco de dados relacional.

As configurações de conexão estão definidas no arquivo `application.properties`, utilizando variáveis de ambiente.

O projeto utiliza **Flyway** para criação e evolução do esquema do banco de dados por meio de migrations SQL.

O banco utilizado é `petcare_ii`.

## Docker

A aplicação pode ser executada utilizando Docker e Docker Compose, permitindo iniciar a API Spring Boot e o PostgreSQL em containers.

A configuração utiliza:

- **Dockerfile:** construção da imagem da aplicação utilizando build em múltiplas etapas;
- **Docker Compose:** inicialização e integração dos serviços da API e do PostgreSQL;
- **PostgreSQL 17:** banco de dados executado em container;
- **Volume persistente:** preservação dos dados do banco;
- **Variáveis de ambiente:** configuração das credenciais e conexão com o banco.

### Estrutura Docker

```text
petcare-system-II/
├── Dockerfile
├── .dockerignore
├── docker-compose.yml
├── .env
├── pom.xml
└── src/
```

### Configuração das variáveis de ambiente

Crie um arquivo `.env` na raiz do projeto:

```env
DB_PASSWORD=sua_senha
```

O arquivo `.env` não deve ser versionado no GitHub, pois contém credenciais de acesso ao banco de dados.

### Executar com Docker Compose

Na raiz do projeto, execute:

```powershell
docker compose up -d --build
```

Para verificar os containers:

```powershell
docker compose ps
```

Para acompanhar os logs da API:

```powershell
docker compose logs -f api
```

Para interromper os containers:

```powershell
docker compose stop
```

Para remover os containers e a rede, preservando os dados do volume:

```powershell
docker compose down
```

**Atenção:** o comando `docker compose down -v` também remove o volume persistente e, consequentemente, os dados armazenados no banco Docker.

### Portas utilizadas

| Serviço | Acesso |
|---|---|
| API Spring Boot | `http://localhost:8080` |
| PostgreSQL pelo computador | `localhost:5433` |
| PostgreSQL dentro da rede Docker | `db:5432` |

O banco PostgreSQL executado pelo Docker utiliza um volume próprio e não compartilha automaticamente os registros do banco PostgreSQL instalado localmente.

As migrations do Flyway são executadas automaticamente quando a aplicação inicia.

## Swagger / OpenAPI

A documentação da API é gerada utilizando Springdoc e OpenAPI.

O endereço da interface é:

```text
http://localhost:8080/swagger-ui/index.html
```

A documentação permite visualizar os endpoints, parâmetros, modelos de dados e respostas HTTP.

Como as rotas de documentação não estão liberadas publicamente na configuração atual do Spring Security, seu acesso também está sujeito às regras de autenticação.

## Como executar o projeto localmente

### Pré-requisitos

- Java 21;
- PostgreSQL 17;
- Maven ou Maven Wrapper.

### 1. Configurar o banco de dados

Crie um banco de dados PostgreSQL chamado:

```sql
CREATE DATABASE petcare_ii;
```

### 2. Configurar a senha

Defina a variável de ambiente `DB_PASSWORD` com a senha do usuário PostgreSQL.

No PowerShell:

```powershell
$env:DB_PASSWORD="sua_senha"
```

### 3. Executar a aplicação

Na pasta raiz do projeto, execute pelo Maven Wrapper:

```powershell
.\mvnw.cmd spring-boot:run
```

Também é possível executar a aplicação diretamente pela IDE.

Após a inicialização, o Flyway executará automaticamente as migrations pendentes.

A API ficará disponível em:

```text
http://localhost:8080
```

### 4. Autenticação

Para acessar os endpoints protegidos, primeiro realize a autenticação:

```http
POST http://localhost:8080/login
```

Body:

```json
{
    "login": "admin@petcare.com",
    "senha": "sua_senha"
}
```

Após a autenticação, utilize o JWT retornado no cabeçalho das próximas requisições:

```text
Authorization: Bearer SEU_TOKEN
```

Em uma instalação com banco vazio, é necessário provisionar inicialmente um usuário administrador, pois o cadastro de usuários já exige a permissão `ROLE_ADMIN`. O projeto não cria automaticamente um administrador inicial.

## Projeto acadêmico

Projeto desenvolvido para a disciplina de **Programação Orientada a Objetos para Web II**, com o objetivo de aplicar conceitos de desenvolvimento de APIs REST utilizando Java, Spring Boot, JPA, PostgreSQL, Docker e Spring Security.