# Notification System

## Описание
Система состоит из двух микросервисов:

1. **auth-service** — сервис управления пользователями и аутентификации.
2. **notification-service** — сервис отправки уведомлений администраторам по email.

Также используется Postgres для хранения пользователей и Mailhog для тестирования SMTP.

---

## Требования
- Docker & Docker Compose
- Java 17

---

## Сборка и запуск

## 1. С помощью Docker Compose
```bash
docker-compose up --build
Сервисы будут доступны на портах:
auth-service: http://localhost:8080
notification-service: http://localhost:8081
Mailhog Web UI: http://localhost:8025 (видны отправленные сообщения)
Все контейнеры запускаются в сети по умолчанию, auth-service обращается к notification-service по внутреннему DNS notification-service:8081.

---
## 2. База данных.
 создается и заполняется данными для тестирования:
 
     !!!! Пароль для всех: (password), что соответствует '$2a$10$XEIy9Wq.Vyx60xv5sEpVruyH4R55dLk/ezKDSz4RJ81NNJN9JGuAG'.
     Первая колонка - это username.
     Последняя - Role.
     id - по порядку с 1 по 5.(используется для запросов)
     
    ('admin', '$2a$10$XEIy9Wq.Vyx60xv5sEpVruyH4R55dLk/ezKDSz4RJ81NNJN9JGuAG', 'admin@example.com', 'Admin', 'Admin', 'ADMIN'),
    ('admin2', '$2a$10$XEIy9Wq.Vyx60xv5sEpVruyH4R55dLk/ezKDSz4RJ81NNJN9JGuAG', 'admin2@example.com', 'Admin2', 'Admin2', 'ADMIN'),
    ('admin3', '$2a$10$XEIy9Wq.Vyx60xv5sEpVruyH4R55dLk/ezKDSz4RJ81NNJN9JGuAG', 'admin3@example.com', 'Admin3', 'Admin3', 'ADMIN'),
    ('user', '$2a$10$XEIy9Wq.Vyx60xv5sEpVruyH4R55dLk/ezKDSz4RJ81NNJN9JGuAG', 'user@example.com', 'User', 'User', 'USER'),
    ('user2', '$2a$10$XEIy9Wq.Vyx60xv5sEpVruyH4R55dLk/ezKDSz4RJ81NNJN9JGuAG', 'user2@example.com', 'User2', 'User2', 'USER');


## 3. Тестирование (через postman)
http://localhost:8025 (видны отправленные сообщения)

    3.1 Создать пользователя
    POST http://localhost:8080/auth/create
    Body:
        {
            "username": "user3",
            "password": "password",
            "email": "user3@example.com",
            "firstName": "User3",
            "lastName": "User3"
        }
        
    Ответ:
        {
            "userId": 6,
            "username": "user3",
            "email": "user3@example.com",
            "firstName": "User3",
            "lastName": "User3",
            "role": "USER"
        }       

    3.2 Аутентификация
        POST http://localhost:8080/auth/login
        Body:
            {
                "username": "user",
                "password": "password"
            }
            
        Ответ:
            !!! указан для примера, в дальнейшем используюем его для остальных запросов к auth-service
            во вкладке  Authorization -> Bearer Token -> наш token
            {
                "token": "eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJ1c2VyIiwiaWF0IjoxNzU4OTAzODI1LCJleHAiOjE3NTg5MDc0MjV9.dMSyOBMAWROtNHSB0H54gYEJSBXQFHl8XtpbJRAikec"
            {
     
     3.3 Получить пользователя по ID
    GET http://localhost:8080/auth/user/4
    Ответ:
        
        {
            "userId": 4,
            "username": "user",
            "password": "$2a$10$XEIy9Wq.Vyx60xv5sEpVruyH4R55dLk/ezKDSz4RJ81NNJN9JGuAG",
            "email": "user@example.com",
            "firstName": "User",
            "lastName": "User",
            "role": "USER"
        }   
        
    3.4 Обновить пользователя
    PATCH http://localhost:8080/auth/user/4
    Body:
        {
            "email": "user31@example.com",
            "firstName": "User13",
            "lastName": "User13"
        }
        
    Ответ:
        {
           No Content 204.
        }      
    
    
    3.5 Удалить пользователя
    DELETE http://localhost:8080/auth/user/4
    Ответ:
        
        {
            No Content 204.
        }    