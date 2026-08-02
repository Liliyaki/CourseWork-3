# Bank Recommendation System

[![Java](https://img.shields.io/badge/Java-17-blue.svg)](https://adoptium.net/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.1.5-green.svg)](https://spring.io/projects/spring-boot)

##  О проекте

**Bank Recommendation System** — это микросервис для персонализированных рекомендаций банковских продуктов клиентам банка "Стар".

##  Документация

Вся документация доступна в [GitHub Wiki](https://github.com/Liliyaki/CourseWork-3/wiki):

- [Главная страница](https://github.com/Liliyaki/CourseWork-3/wiki)
- [Требования к проекту](https://github.com/Liliyaki/CourseWork-3/wiki/Requirements)
- [Таблица трассировки требований](https://github.com/Liliyaki/CourseWork-3/wiki/Traceability‐Matrix)
- [Архитектура приложения](https://github.com/Liliyaki/CourseWork-3/wiki/Architecture)
- [REST API Документация](https://github.com/Liliyaki/CourseWork-3/wiki/API‐Documentation)

##  Быстрый старт

```bash
# 1. Клонировать репозиторий
git clone https://github.com/Liliyaki/CourseWork-3/pulls

# 2. Запустить PostgreSQL через Docker
docker-compose up -d postgres

# 3. Собрать и запустить приложение
./mvnw clean package
java -jar target/bank-recommendation-system-1.0.0.jar