# 🚀 Rede-OK

Um projeto simples em **Quarkus + Gradle + PostgreSQL**, mostrando como organizar DTOs, Services, Resources e Repositories de forma limpa e funcional.

---

## 📂 Estrutura do Projeto

rede-ok/
 ├── build.gradle
 ├── settings.gradle
 ├── src/
 │   ├── main/
 │   │   ├── java/org/example/
 │   │   │   ├── Client.java
 │   │   │   ├── Address.java
 │   │   │   ├── ClientResource.java   // endpoints de clientes
 │   │   │   ├── AddressResource.java  // sub-recurso de endereços
 │   │   │   ├── ClientRepository.java // consultas no banco
 │   │   │   └── AddressRepository.java
 │   │   └── resources/
 │   │       ├── application.properties
 │   │       └── sql/V1__init.sql
 │   └── test/java/org/example/
 │       └── ClientResourceTest.java
 └── README.md

---

## 🔧 Pré-requisitos

- [Docker Desktop](https://www.docker.com/products/docker-desktop/)  
- [Java 17+](https://adoptium.net/)  
- [Gradle 8+](https://gradle.org/install/) (opcional, já usamos wrapper `gradlew`)  
- [VS Code](https://code.visualstudio.com/) com as extensões:
  - **REST Client** (para testar APIs)
  - **Docker** (opcional, só para visualizar os containers)

---

## 🐘 Subindo o Banco de Dados com Docker

No terminal (PowerShell ou VS Code):

```bash
docker run --name postgres-redeok \
  -e POSTGRES_USER=postgres \
  -e POSTGRES_PASSWORD=postgres \
  -e POSTGRES_DB=redeok \
  -p 5432:5432 \
  -d postgres:15

📌 Isso cria um container postgres-redeok com:

Usuário: postgres

Senha: postgres

Banco: redeok

Porta: 5432

👉 Comandos úteis:

Ver containers rodando:

docker ps

Parar:

docker stop postgres-redeok

Iniciar de novo:

docker start postgres-redeok

▶️ Rodando a Aplicação

Abra o terminal no VS Code.

Vá até a pasta do projeto rede-ok.

Rode o Quarkus em modo dev:

./gradlew quarkusDev   # Linux/Mac
gradlew quarkusDev     # Windows

A aplicação sobe em:
👉 http://localhost:8080

📡 Endpoints disponíveis
Clientes

GET /clientes → Lista todos os clientes

POST /clientes → Cria um cliente

{
  "nome": "João da Silva",
  "email": "joao@email.com"
}

GET /clientes/{id} → Busca cliente por ID

PUT /clientes/{id} → Atualiza cliente

DELETE /clientes/{id} → Remove cliente

Endereços

GET /enderecos → Lista todos os endereços

POST /enderecos → Cria endereço

{
  "rua": "Rua das Flores",
  "cidade": "São Paulo",
  "clienteId": 1
}

🔍 Testando no VS Code (REST Client)

Crie o arquivo api.http na raiz do projeto.

Cole o conteúdo abaixo:

### Listar clientes
GET http://localhost:8080/clientes

### Criar cliente
POST http://localhost:8080/clientes
Content-Type: application/json

{
  "nome": "Maria Oliveira",
  "email": "maria@email.com"
}

### Listar endereços
GET http://localhost:8080/enderecos

### Criar endereço
POST http://localhost:8080/enderecos
Content-Type: application/json

{
  "rua": "Av Paulista",
  "cidade": "São Paulo",
  "clienteId": 1
}

Clique em Send Request acima de cada bloco para testar.

