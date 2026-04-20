# 🌤️ Weather API Service

![Java](https://img.shields.io/badge/Java-17-orange?style=flat-square&logo=java)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3-green?style=flat-square&logo=springboot)
![WebClient](https://img.shields.io/badge/WebClient-reactive-brightgreen?style=flat-square)
![Caffeine](https://img.shields.io/badge/Cache-Caffeine-yellow?style=flat-square)
![Docker](https://img.shields.io/badge/Docker-ready-blue?style=flat-square&logo=docker)

Лёгкий REST API сервис для получения текущей погоды по названию города.
Интеграция с OpenWeatherMap, реактивный WebClient, кэширование через Caffeine.

---

## ✨ Возможности

- 🌡️ Погода по названию города одним запросом
- 🇷🇺 Описание погоды на русском языке, температура в °C
- ⚡ Реактивный **WebClient** (неблокирующий HTTP-клиент)
- 💾 **Кэширование** ответов на 10 минут (Caffeine, до 200 городов)
- 🐳 Готов к запуску через Docker

---

## 🛠 Технологии

- **Java 17**
- **Spring Boot 3** (Web, Cache)
- **WebClient** (Spring WebFlux)
- **Caffeine Cache**
- **OpenWeatherMap API**
- **Lombok**, **Maven**
- **Docker & Docker Compose**

---

## 🚀 Запуск

### С Docker (рекомендуется)

    git clone https://github.com/Danisus/weather-api.git
    cd weather-api

Укажи API-ключ в docker-compose.yml:

    environment:
      WEATHER_API_KEY: your_api_key_here

    docker-compose up -d

Приложение: http://localhost:8080

### Локально

В application.properties:

    weather.api.key=your_api_key_here

    mvn spring-boot:run

> 🔑 Бесплатный API-ключ на openweathermap.org

---

## 📡 Использование

    GET /api/weather?city=Москва

Ответ:

    {
      "city": "Moscow",
      "temperature": 5.2,
      "description": "облачно"
    }

Примеры:

    curl "http://localhost:8080/api/weather?city=Москва"
    curl "http://localhost:8080/api/weather?city=Ufa"
    curl "http://localhost:8080/api/weather?city=London"

> ✅ Повторный запрос к тому же городу в течение 10 минут
> возвращается из кэша без обращения к OpenWeatherMap

---

## 📁 Структура проекта

    src/main/java/org/example/weatherapi/
    ├── config/       # CacheConfig (Caffeine), WebClientConfig
    ├── controller/   # WeatherController
    ├── dto/          # WeatherResponseDto
    ├── service/      # WeatherService (@Cacheable)
    └── WeatherApiApplication.java

---

## 🔮 Планирую добавить

- Обработка ошибок (город не найден, неверный ключ)
- Расширенный DTO (влажность, ветер, ощущаемая температура)
- Rate limiting
- Тесты с WireMock
- Swagger / OpenAPI
- Redis вместо Caffeine
- Поиск по координатам (lat/lon)

