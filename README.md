# 📬 Notify Scheduler

Um sistema simples de **agendamento de comunicações** desenvolvido em **Java 21** com **Spring Boot** e **Spring Data JPA**, utilizando **MySQL** em **Docker** como banco de dados.

Este projeto faz parte de uma primeira sprint onde o foco é apenas **receber, armazenar e consultar agendamentos de comunicações** (não o envio em si).

---

## 🚀 Tecnologias Utilizadas

<p align="left">
  <img src="https://www.vectorlogo.zone/logos/java/java-icon.svg" alt="Java" width="60" height="60"/>
  <img src="https://www.vectorlogo.zone/logos/springio/springio-icon.svg" alt="Spring Boot" width="60" height="60"/>
  <img src="https://www.vectorlogo.zone/logos/mysql/mysql-icon.svg" alt="MySQL" width="60" height="60"/>
  <img src="https://www.docker.com/wp-content/uploads/2022/03/Moby-logo.png" alt="Docker" width="60" height="60"/>
</p>

---

## 📌 Funcionalidades

1. **Agendar comunicação**
    - Endpoint para receber solicitações de agendamento.
    - Campos obrigatórios:
        - `dateTime` → Data/Hora do envio
        - `destination` → Destinatário
        - `message` → Mensagem a ser entregue
        - `channel` → Canal de envio (`EMAIL`, `SMS`, `PUSH`, `WHATSAPP`)
    - Ao receber a solicitação, os dados são **armazenados no banco** com status inicial `PENDING`.

2. **Consultar status do agendamento**
    - Endpoint que retorna o status atual de um agendamento específico.

3. **Remover agendamento**
    - Endpoint que permite excluir um agendamento salvo no banco de dados.

---

## 🗄️ Estrutura do Banco de Dados

A tabela principal `schedules` contém:

| Campo         | Tipo        | Descrição                                      |
|---------------|------------|------------------------------------------------|
| id            | BIGINT (PK)| Identificador único do agendamento              |
| date_time     | DATETIME   | Data e hora agendadas para o envio             |
| destination   | VARCHAR    | Destinatário                                   |
| message       | TEXT       | Mensagem a ser enviada                         |
| channel       | ENUM       | Canal de envio (EMAIL, SMS, PUSH, WHATSAPP)    |
| status        | ENUM       | Status do envio (PENDING, SENT, FAILED, CANCELED) |
| created_at    | TIMESTAMP  | Data de criação                                |

---

## 📂 Estrutura do Projeto

```text
notify-scheduler/
│-- src/
│   ├── main/java/com/notify/scheduler
│   │   ├── controller/         # Endpoints REST
│   │   ├── entity/             # Entidades JPA
│   │   ├── repository/         # Repositórios JPA
│   │   ├── service/            # Regras de negócio
│   │   └── NotifySchedulerApplication.java
│   └── resources/
│       ├── application.properties
│       └── schema.sql (opcional)
│
│-- docker-compose.yml
│-- README.md



---
```
## 🐳 Subindo o Projeto com Docker

1. Certifique-se de ter **Docker** e **Docker Compose** instalados.  
2. Na raiz do projeto, suba o container:

```bash
docker compose up -d
```

🔗 Endpoints
1️⃣ Criar Agendamento

POST /notifications
Exemplo de body:

```
{
"dateTime": "2025-08-25T15:30:00",
"destination": "usuario@email.com",
"message": "Olá, esta é uma mensagem de teste!",
"channel": "EMAIL"
}
```
2️⃣ Consultar Agendamento

GET /notifications/{id}

3️⃣ Remover Agendamento

DELETE /notifications/{id}

✅ Próximos Passos

Implementar a lógica de envio real (e-mail, SMS, push, WhatsApp).

Criar agendador automático para disparo no horário configurado.

Melhorar logs e monitoramento do sistema.

👨‍💻 Autor

Projeto desenvolvido por João Marcos 🚀