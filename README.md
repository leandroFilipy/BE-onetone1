# 🔗 Backend One-to-One API 🚀

![Java](https://img.shields.io/badge/Java-Backend-ED8B00?style=for-the-badge&logo=java&logoColor=white)
![Spring](https://img.shields.io/badge/Spring-Boot-green?style=for-the-badge)
![JPA](https://img.shields.io/badge/JPA-Hibernate-blue?style=for-the-badge)
![MySQL](https://img.shields.io/badge/MySQL-Database-orange?style=for-the-badge)

---

# 🚀 Sobre o Projeto

Este projeto é uma **API backend em Java com Spring Boot**, focada na implementação de um relacionamento **One-to-One (1:1)** utilizando **JPA/Hibernate**.

Ele demonstra como duas entidades podem se relacionar de forma direta, onde:

> Cada registro de uma entidade está associado a **apenas um** registro de outra.

---

# 🎯 Objetivo

O projeto foi desenvolvido para praticar:

✔ Relacionamento **One-to-One**  
✔ Mapeamento com **JPA/Hibernate**  
✔ Estruturação de API REST  
✔ Organização em camadas  

---

# 🧠 O que é One-to-One?

No relacionamento **1:1**, cada entidade possui exatamente uma relação com outra.

### 📌 Exemplo:

```
Pessoa → CPF
```

Ou seja:

- Uma pessoa tem um CPF  
- Um CPF pertence a uma pessoa  

---

# 🏗 Estrutura do Projeto

```
src
│
├── controller
├── service
├── repository
├── model
└── dto
```

---

# 📂 Camadas

## 🌐 Controller

Responsável pelos endpoints da API.

Exemplo:

```http
GET /pessoas
POST /pessoas
```

---

## ⚙ Service

Contém a lógica de negócio.

✔ valida dados  
✔ processa informações  

---

## 🗄 Repository

Responsável pelo acesso ao banco.

✔ CRUD automático com Spring Data  

---

## 📦 Model

Define as entidades e o relacionamento.

Exemplo:

```java
@OneToOne
@JoinColumn(name = "cpf_id")
private CPF cpf;
```

---

## 🔄 DTO

Usado para controlar entrada e saída de dados da API.

---

# 🌐 Endpoints

```http
GET /dados
POST /dados
PUT /dados/{id}
DELETE /dados/{id}
```

---

# 🔄 Fluxo da Aplicação

```
Cliente → Controller → Service → Repository → Banco
```

---

# 🛠 Tecnologias Utilizadas

- ☕ Java  
- 🌱 Spring Boot  
- 🗄 JPA / Hibernate  
- 🐬 MySQL  
- 📄 JSON  

---

# 💻 Como Rodar

### 1️⃣ Clonar

```bash
git clone https://github.com/seu-repositorio/backend-onetoone.git
```

---

### 2️⃣ Configurar banco

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/seu_banco
spring.datasource.username=root
spring.datasource.password=senha
```

---

### 3️⃣ Executar

Rodar a aplicação pela classe principal.

---

# 🔥 Possíveis Melhorias

✨ Validações com Bean Validation  
✨ Tratamento de exceções  
✨ Documentação com Swagger  
✨ DTOs mais completos  
✨ Testes automatizados  

---

# 👨‍💻 Autor

**Leandro**

---

# ⭐ Conclusão

Este projeto demonstra de forma prática como implementar um relacionamento **One-to-One** em uma API backend utilizando boas práticas.

---

🔥 Essencial para entender modelagem de banco e sistemas reais!
