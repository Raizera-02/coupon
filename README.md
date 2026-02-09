# Coupon API

Projeto desenvolvido como **desafio técnico** com foco em **regras de negócio, domínio bem definido e testes automatizados**, evitando um CRUD simples.

A aplicação expõe uma API para **criação, consulta e deleção (soft delete) de cupons**, respeitando todas as regras especificadas no desafio.

---

## 🛠️ Tecnologias Utilizadas

* **Java 11**
* **Spring Boot 2.7.x**
* **Spring Data JPA**
* **H2 Database (em memória)**
* **Bean Validation (Jakarta Validation)**
* **JUnit 5**
* **Spring Boot Test**
* **Swagger / OpenAPI (springdoc-openapi)**
* **Maven**

---

## 📌 Regras de Negócio Implementadas

### Create Coupon

* Cupom pode ser criado a qualquer momento
* Campos obrigatórios:

  * `code`
  * `description`
  * `discountValue`
  * `expirationDate`
* Código do cupom:

  * Alfanumérico
  * Deve possuir exatamente **6 caracteres**
  * Caracteres especiais são aceitos na entrada, mas **removidos antes de persistir**
* Valor mínimo de desconto: **0.5**
* Não é permitido criar cupom com data de expiração no passado
* Cupom pode ser criado como **publicado** ou não

### Delete Coupon

* Deleção via **soft delete**
* Não é permitido deletar um cupom já deletado
* Informações históricas do cupom são preservadas

---

## 🧠 Arquitetura e Decisões

* As **regras de negócio estão encapsuladas no domínio**, não no controller
* O Service orquestra o fluxo respeitando o comportamento do domínio
* DTOs são utilizados para isolar API e domínio
* Testes validam **comportamento**, não apenas tecnologia
* Banco H2 real é utilizado nos testes de service (sem mocks excessivos)

---

## 🧪 Testes

O projeto possui testes automatizados cobrindo as regras de negócio principais:

* Testes de domínio
* Testes de service com banco H2 real
* Garantia de que regras inválidas não passam (ex: deletar duas vezes, data inválida, desconto abaixo do mínimo)

> Os testes automatizados são considerados a principal forma de validação do comportamento da aplicação.

---

## ▶️ Executando o Projeto

### Pré-requisitos

* Java 11+
* Maven

### Build

```bash
mvn clean package
```

### Executar a aplicação

```bash
java -jar target/coupon-0.0.1-SNAPSHOT.jar
```

---

## 📖 Swagger (Documentação da API)

Após subir a aplicação, a documentação estará disponível em:

```
http://localhost:8080/swagger-ui.html
```

Por meio do Swagger é possível testar:

* Criação de cupom
* Consulta por ID
* Deleção de cupom

---

## 🗄️ H2 Console

Banco de dados em memória utilizado para desenvolvimento e testes.

```
http://localhost:8080/h2-console
```

Configurações padrão:

* JDBC URL: `jdbc:h2:mem:testdb`
* User: `sa`
* Password: (vazio)

---

## 📦 Endpoints Principais

### Criar cupom

`POST /coupon`

### Buscar cupom por ID

`GET /coupon/{id}`

### Deletar cupom

`DELETE /coupon/{id}`

---

## ✅ Considerações Finais

Este projeto foi desenvolvido com foco em:

* Clareza das regras de negócio
* Código organizado e testável
* Testes automatizados como garantia de comportamento
* Simplicidade sem perder qualidade

O objetivo não foi criar múltiplos endpoints, mas sim **garantir que Create e Delete funcionem corretamente e sejam difíceis de quebrar**.

---

## 👤 Autor

Raí Oliveira dos Santos
