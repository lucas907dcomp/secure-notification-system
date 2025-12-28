# 🛡️ Secure Notification System (Fullstack)

Sistema de notificações em tempo real com arquitetura segura, utilizando **Spring Boot 3**, **JWT**, **WebSockets** e **React**.

![Status](https://img.shields.io/badge/Status-Finished-green)
![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.x-green)
![React](https://img.shields.io/badge/React-18-blue)

## 🚀 Tecnologias

### Backend (API)
* **Java 21** & **Spring Boot 3**
* **Spring Security 6** (Stateless Authentication)
* **JWT** (JSON Web Token) para segurança
* **WebSockets (STOMP)** para comunicação Real-Time
* **MongoDB** (Persistência de notificações e usuários)
* **Docker Compose** (Containerização do Banco)

### Frontend (Client)
* **React** + **Vite**
* **Material UI** (Design System)
* **SockJS** & **StompJS** (Cliente WebSocket)
* **Axios** (Integração REST)

---

## ⚙️ Arquitetura

O sistema opera em um modelo Híbrido:
1.  **Autenticação:** O usuário faz login via REST (`/auth/login`) e recebe um Token JWT.
2.  **Handshake:** O Frontend usa o Token para estabelecer uma conexão segura via WebSocket.
3.  **Real-Time:** Quando o Admin envia uma notificação via REST, o Backend salva no MongoDB e dispara via WebSocket para todos os clientes conectados instantaneamente.

---

## 🛠️ Como Rodar Localmente

### Pré-requisitos
* Java 21
* Node.js 18+
* Docker (para o MongoDB)

### 1. Subir o Banco de Dados
Na raiz do projeto (onde está o `docker-compose.yml`):
```bash
  docker-compose up -d
```

### 2. Rodar o Backend (Spring Boot)
No terminal da raiz do projeto:
```bash
  ./mvnw spring-boot:run
```

### 3. Rodar o Frontend (React)
Em um novo terminal, entre na pasta do front:
```bash
  cd notification-front
  npm install
  npm run dev
```
Acesse a aplicação em: `http://localhost:5173`.

---

## 🧪 Como Testar o Tempo Real

1.  Acesse o Frontend (`http://localhost:5173`) e faça login.
2.  Mantenha o navegador aberto na tela de **Dashboard**.
3.  Use o **Postman** (ou Curl) para enviar uma notificação via API:
    * **URL:** `http://localhost:8080/notifications/send`
    * **Method:** `POST`
    * **Auth:** Bearer Token (Use o token retornado no login)
    * **Body (Raw/Text):** `Teste de notificação ao vivo!`
4.  Observe a notificação aparecer instantaneamente na tela do React via WebSocket.

---

## 👨‍💻 Autor

Desenvolvido por **Lucas Aragão**
[GitHub](https://github.com/lucas907dcomp)