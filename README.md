# 🚀 Flowly App - Backend API REST

API REST para autenticación de usuarios con Spring Boot + PostgreSQL.

## 🐳 Inicio Rápido

```bash

docker-compose up -d --build

# La API estará en: http://localhost:8080
```

## 📡 Endpoints

| Método | URL | Descripción |
|--------|-----|-------------|
| POST | `/api/auth/register` | Registrar usuario |
| POST | `/api/auth/login` | Hacer login |
| GET | `/api/auth/user/{id}` | Obtener usuario |

## 🧪 Ejemplos

### Registrar
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username": "test", "password": "123456"}'
```

### Login
```bash
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username": "test", "password": "123456"}'
```

### Obtener Usuario
```bash
curl http://localhost:8080/api/auth/user/1
```

## 🗄️ Base de Datos

Para conectarte con DBeaver, pgAdmin, etc:
- Host: `localhost`
- Puerto: `5433`
- Database: `flowly_db`
- Usuario: `flowly_user`
- Password: `flowly_password`

## 🛑 Detener

```bash
docker-compose down
```

## 🛠️ Stack

- Java 17
- Spring Boot 3.5.6
- PostgreSQL 16
- Docker

## ⚠️ Nota

Este código es para desarrollo. En producción falta: BCrypt, JWT, Spring Security.
