# Лабораторная работа 7 — Docker (сложный вариант)

| Сервис | Образ | Назначение |
|--------|-------|------------|
| web    | nginx:alpine | страница CV и обратный прокси, порт 127.0.0.1:8080 |
| images | nginx:alpine | изображения (/img/) |
| css    | nginx:alpine | таблица стилей (/css/) |
| timers | Temurin 21, многоэтапная сборка | задание ЛР1: три таймера, лог в томе |

```
docker compose up -d --build
docker compose ps -a
docker compose logs timers
docker compose down
```

Сайт: http://localhost:8080
