![Java](https://img.shields.io/badge/Java-17+-blue)
![Spring Boot](https://img.shields.io/badge/SpringBoot-3.x-brightgreen)
![Status](https://img.shields.io/badge/status-em%20desenvolvimento-yellow)
![License](https://img.shields.io/badge/license-MIT-blue)

# 🚀 Task Manager API

API REST desenvolvida em Java com Spring Boot para gerenciamento de tarefas, evoluída com a aplicação de Design Patterns (Singleton, Factory, Strategy e Facade) e boas práticas de desenvolvimento backend.

---

## 📌 Sobre o projeto

Este projeto foi desenvolvido com o objetivo de consolidar conhecimentos em desenvolvimento backend utilizando Java e Spring Boot.

Inicialmente a aplicação consistia em uma API REST para gerenciamento de tarefas com operações CRUD. Posteriormente, o projeto foi evoluído para aplicar padrões de projeto (Design Patterns) e boas práticas de arquitetura, tornando o código mais organizado, desacoplado e de fácil manutenção.

Durante essa evolução foram aplicados:

- Construção de APIs REST
- Arquitetura em camadas
- Programação Orientada a Objetos
- Spring Data JPA
- Design Patterns (Singleton, Factory, Strategy e Facade)
- DTOs para desacoplamento entre API e domínio
- Tratamento global de exceções

---

## 🛠️ Tecnologias utilizadas

* Java 17+
* Spring Boot
* Spring Data JPA
* Spring Web
* Springdoc OpenAPI (Swagger)
* H2 Database
* Maven

---

## 🧠 Conceitos aplicados

- Programação Orientada a Objetos (POO)
- Arquitetura em camadas
- API REST
- CRUD
- DTO (Data Transfer Object)
- Tratamento global de exceções
- Injeção de Dependências (Spring)
- Inversão de Controle (IoC)
- Design Patterns

---

## 🎨 Design Patterns aplicados

O projeto foi evoluído para aplicar alguns dos principais padrões de projeto utilizados no desenvolvimento de aplicações Java com Spring Boot.

| Padrão    | Aplicação no projeto                                                                                                                         |
| --------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| Singleton | Os componentes Spring (`@Service`, `@Repository`, `@Component` e `@RestController`) são gerenciados como Singleton pelo container do Spring. |
| Factory   | A `TaskFactory` centraliza a criação de tarefas, garantindo que todas sejam criadas com status inicial `PENDING`.                            |
| Strategy  | As regras de transição de status foram encapsuladas em estratégias específicas (`PendingStrategy`, `InProgressStrategy` e `DoneStrategy`).   |
| Facade    | A `TaskFacade` atua como ponto único de entrada para os casos de uso da aplicação, desacoplando o Controller da camada de serviço.           |

---
## 🏗️ Arquitetura do projeto

A aplicação segue uma arquitetura em camadas, utilizando padrões de projeto para separar responsabilidades e facilitar a manutenção do código.

```text
                Client
                   │
                   ▼
            TaskController
                   │
                   ▼
              TaskFacade
                   │
                   ▼
              TaskService
         ┌─────────┴──────────┐
         ▼                    ▼
   TaskFactory      StatusStrategyResolver
                              │
                  ┌───────────┼────────────┐
                  ▼           ▼            ▼
          PendingStrategy InProgressStrategy DoneStrategy
                   │
                   ▼
             TaskRepository
```
### Responsabilidades
| Camada         | Responsabilidade                                                                                 |
| -------------- | ------------------------------------------------------------------------------------------------ |
| **Controller** | Recebe as requisições HTTP e delega as operações ao Facade.                                      |
| **Facade**     | Centraliza os casos de uso da aplicação, simplificando a comunicação entre Controller e Service. |
| **Service**    | Implementa as regras de negócio relacionadas às tarefas.                                         |
| **Factory**    | Centraliza a criação de novas tarefas, garantindo um estado inicial consistente.                 |
| **Strategy**   | Define as regras de transição entre os diferentes estados de uma tarefa.                         |
| **Repository** | Realiza a persistência dos dados utilizando Spring Data JPA.                                     |

```md
> **Observação:** Embora o Spring utilize o padrão Singleton internamente para gerenciar seus componentes, os padrões Factory, Strategy e Facade foram implementados explicitamente para demonstrar sua aplicação em um cenário real de desenvolvimento.
```
---

## ⚙️ Como executar o projeto

### Pré-requisitos:

* Java 17+
* Maven (ou usar o wrapper do projeto)

### Passos:

```bash
# Clonar o repositório
git clone https://github.com/laurarrmuniz/task-manager-api-design-patterns

# Entrar na pasta
cd task-manager-api

# Rodar a aplicação
./mvnw spring-boot:run
```

A aplicação estará disponível em:

```
http://localhost:8081
```

---

## 🔗 Endpoints

| Método | Endpoint             | Descrição                    |
| ------ | -------------------- | ---------------------------- |
| POST   | `/tasks`             | Criar uma nova tarefa        |
| GET    | `/tasks`             | Listar tarefas               |
| PATCH  | `/tasks/{id}/status` | Atualizar o status da tarefa |
| DELETE | `/tasks/{id}`        | Remover uma tarefa           |

### 📍 Exemplo POST - Criar tarefa

```json
{
  "title": "Estudar Java",
  "description": "Praticar Design Patterns"
}
```

---

## 📚 Documentação da API

A documentação interativa da API pode ser acessada via Swagger:

http://localhost:8081/swagger-ui/index.html

Permite visualizar e testar todos os endpoints diretamente pelo navegador.

---

## 📸 Exemplos de uso

### Swagger UI
![Swagger](docs/images/img_swagger.png)

---

## 🗄️ Banco de dados

O projeto utiliza o banco em memória H2 para facilitar testes e execução local.

Console disponível em:

```
http://localhost:8081/h2-console
```

---

## 🎯 Objetivo

Este projeto foi desenvolvido com foco em aprendizado e prática de desenvolvimento backend, buscando simular cenários reais de construção de APIs utilizadas em sistemas corporativos.

Além da implementação de uma API REST funcional, o projeto demonstra como padrões de projeto podem ser utilizados para tornar o código mais modular, reutilizável e de fácil manutenção.

---

## 🚀 Próximas melhorias

- Bean Validation
- Testes unitários (JUnit e Mockito)
- Integração com PostgreSQL
- Autenticação com Spring Security
- Docker
- CI/CD com GitHub Actions

---

## 👩‍💻 Autora

Laura Muniz
📍 Uberlândia - MG
🔗 https://github.com/laurarrmuniz
🔗 https://www.linkedin.com/in/laura-rr-muniz/
