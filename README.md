# 🔐 API de Autenticação de Usuários

Uma API RESTful robusta para cadastro, autenticação e gerenciamento de usuários, com foco em segurança e boas práticas de arquitetura.

## 🚀 Tecnologias Utilizadas

* **Java 21**
* **Spring Boot 3** (Web, Data JPA, Security, Validation)
* **JWT (JSON Web Token)** para autenticação *stateless*
* **MySQL** para persistência de dados
* **MapStruct & Lombok** para mapeamento de DTOs e produtividade
* **BCrypt** para criptografia de senhas

## 🏗️ Arquitetura e Boas Práticas

* Separação clara de responsabilidades (Controller, Service, Repository, Entity, DTO).
* Tratamento global de exceções (`@RestControllerAdvice`) com retornos JSON padronizados (Erros 400, 401, 404, 500).
* Proteção de rotas sensíveis com `SecurityFilter` e tokens JWT com tempo de expiração.
* Validação de dados de entrada com `jakarta.validation`.

## ⚙️ Como Executar Localmente

1. **Clone o repositório:**
   ```bash
   git clone [https://github.com/kayoJVD/user-authentication-api-2))
2. Configure o Banco de Dados:
Abra o arquivo src/main/resources/application.properties e insira as credenciais do seu MySQL local:

3. Inicie a aplicação:
Rode a classe UserAuthenticationApplication na sua IDE ou use o Maven:
mvn spring-boot:run
📍 Principais Endpoints

  Método,Rota,Descrição,Autenticação
  POST,/v1/users,Cadastra um novo usuário,❌ Pública
  POST,/v1/auth/login,Autentica e retorna o token JWT,❌ Pública
  GET,/v1/users/{id},Busca os dados de um usuário pelo ID,🔒 Requer JWT
  GET,/v1/users,Lista todos os usuários (opcional: busca por email),🔒 Requer JWT
  PUT,/v1/users/{id},Atualiza os dados de um usuário,🔒 Requer JWT
  DELETE,/v1/users/{id},Remove um usuário do sistema,🔒 Requer JWT

Desenvolvido com dedicação para aprofundamento em desenvolvimento Back-end com Java.
