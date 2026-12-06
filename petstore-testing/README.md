# Petstore API Testing: JUnit 5 vs TestNG

Сравнение JUnit 5 и TestNG на примере публичного Swagger Petstore API.

## Структура
- `junit-tests/` — 38 тестов на JUnit 5 + RestAssured
- `testng-tests/` — 38 тестов на TestNG + RestAssured

## Запуск
```bash
# JUnit 5
cd junit-tests && mvn test

# TestNG
cd testng-tests && mvn test
```

## Результаты выполнения

### JUnit 5
![JUnit 5 Results](screenshots/junit-result.png)

### TestNG
![TestNG Results](screenshots/testng-result.png)