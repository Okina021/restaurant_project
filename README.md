# 🍽️ Restaurant Project

> Projeto administrador de pratos de um restaurante (frontend + backend).  
> Permite **adicionar**, **listar** e **excluir** pratos com foto, descrição, nome, peso, preço e status.  
> Categorias (enum): `ENTRADA`, `PRATO_PRINCIPAL`, `SOBREMESA`.

---

## 🧭 Visão geral

Este repositório contém duas partes principais:

- `src/` – backend Java (Spring Boot, Maven)
- `restaurant_frontend/` – frontend (Vite / React or similar — pasta já presente)

O backend expõe uma API REST para gerenciar pratos (produtos) e o frontend consome essa API para permitir operações via UI.

---

## ✅ Funcionalidades

- Criar (adicionar) prato com:
  - `name` (nome)
  - `description` (descrição)
  - `category` (`ENTRADA` | `PRATO_PRINCIPAL` | `SOBREMESA`)
  - `weight` (peso)
  - `price` (preço)
  - `status` (ativo / inativo)
  - `image` (upload de foto)
- Listar todos os pratos
- Excluir prato por ID

---

## 🗂️ Estrutura sugerida do projeto
/
├─ .mvn/
├─ pom.xml
├─ src/ # backend (Spring Boot)
│ ├─ main/
│ │ ├─ java/ # controllers, services, repositories, entities
│ │ └─ resources/ # application.properties
│ └─ test/
├─ restaurant_frontend/ # frontend (vite / npm)
└─ .gitignore


---

## 🔧 Configuração e execução

### Backend (Spring Boot)

1. Vá para a raiz do projeto (onde está o `pom.xml`).
2. Configure o banco em `src/main/resources/application.properties` (exemplo usando PostgreSQL):

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/restaurant_db
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
server.port=8080

