# Notification System

## Описание
Система состоит из двух микросервисов:

1. **auth-service** — сервис управления пользователями и аутентификации.
2. **notification-service** — сервис отправки уведомлений администраторам по email.

Также используется Postgres для хранения пользователей и Mailhog для тестирования SMTP.

---

## Требования
- Docker & Docker Compose
- Java 17 (для локального запуска через Maven, опционально)

---

## Сборка и запуск

### 1. С помощью Docker Compose
```bash
docker-compose up --build
Сервисы будут доступны на портах:
auth-service: http://localhost:8080
notification-service: http://localhost:8081
Mailhog Web UI: http://localhost:8025
Все контейнеры запускаются в сети по умолчанию, auth-service обращается к notification-service по внутреннему DNS notification-service:8081.
