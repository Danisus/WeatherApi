# Weather API Service

REST API сервис для получения текущей погоды по названию города.  
Интеграция с **OpenWeatherMap API**, ответы на русском языке, температура в °C.

Сервис использует реактивный **WebClient** и кэширование результатов запросов (Caffeine).

## ✨ Основные возможности

- Получение погоды по названию города: `/api/weather?city=Москва`
- Автоматическое кэширование ответов на **10 минут** (ключ — город в нижнем регистре)
- Максимум 200 записей в кэше
- Простой и лёгкий DTO-ответ: название города, температура, описание погоды
- Валидация города через внешний API (если город не найден — OpenWeatherMap вернёт ошибку)

## 🛠 Технологии

- **Java 17**
- **Spring Boot 3** (WebFlux, Cache)
- **WebClient** (реактивный HTTP-клиент)
- **Caffeine** (локальный кэш)
- **OpenWeatherMap API**
- **Lombok**
- **Maven**
- **Docker**
- **H2** (in-memory база, используется только для демонстрации конфигурации, данные не сохраняются)

## 🚀 Запуск проекта

### Вариант 1 — с Docker (рекомендуется)

1. Клонируй репозиторий
   ```bash
   git clone https://github.com/Danisus/weather-api.git
   cd weather-api


Запусти docker-compose up -d

Приложение доступно на http://localhost:8080
Вариант 2 — локально

Укажи API-ключ в application.properties или как env-переменную WEATHER_API_KEY
Собери и запустиBashmvn clean package
java -jar target/WeatherApi-0.0.1-SNAPSHOT.jar

📡 Пример использования
httpGET /api/weather?city=Москва
Ответ:
JSON{
  "name": "Moscow",
  "main": {
    "temp": 5.2
  },
  "weather": [
    {
      "description": "облачно"
    }
  ]
}
Можно использовать в Postman, curl или браузере:
curl "http://localhost:8080/api/weather?city=Санкт-Петербург"
Кэширование работает: повторный запрос к одному и тому же городу в течение 10 минут не вызовет новый запрос к OpenWeatherMap.
📁 Структура проекта
textsrc/main/java/org/example/weatherapi/
├── config/       # CacheConfig (Caffeine), WebClientConfig
├── controller/   # WeatherController
├── dto/          # WeatherResponseDto
├── service/      # WeatherService (@Cacheable)
└── WeatherApiApplication.java

🔮 Что дальше планирую улучшить
Полноценный обработчик ошибок (если город не найден, API-ключ неверный и т.д.)
Расширение DTO (влажность, ветер, иконка погоды)
Rate limiting для защиты от abuse
Тесты (unit + integration с WireMock/Testcontainers)
Swagger/OpenAPI документация
Поддержка координат (lat/lon)
Кэширование через Redis для распределённого варианта

⭐ Если проект полезен — поставь звезду репозиторию!
