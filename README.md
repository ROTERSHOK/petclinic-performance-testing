# Performance Testing — Spring Petclinic with Gatling

Проект по нагрузочному тестированию Spring Boot приложения (Petclinic) с помощью Gatling. Реализованы ступенчатый benchmark и тест стабильности, анализ метрик под нагрузкой 30 RPS.

## Stack

- **Gatling** (Java API) — нагрузочное тестирование
- **Spring Petclinic** — тестируемое приложение на Spring Boot
- **PostgreSQL** — база данных
- **Gradle** — сборка
- **Docker / Docker Compose** — окружение

## Что сделано

### Protocols
Настроен HTTP-протокол `httpProtocolExample`:
- baseUrl = localhost:8080
- acceptHeader = */*
- disableFollowRedirect

### HttpActions
Реализованы 3 HTTP-запроса:

| метод | имя запроса | response code |
|---|---|---|
| `checkGoldWarehouseStock` | GET /warehouses/1 [Gold] | 200 |
| `checkDiamondWarehouseStock` | GET /warehouses/2 [Diamond] | 200 |
| `addNewDiamondGolem` | POST /warehouses/2/golems/new [Diamond] | 302 |

POST использует 4 form-параметра (`id`, `name`, `type`, `size`): 3 хардкодом, `name` — случайное имя через feeder в формате `golem-#{randomName}`

### Feeders
Реализован `randomNameFeeder` (Iterator<Map<String, Object>>):
- пул символов: `ZXCVB12345`
- длина: 20 символов
- переменная в сессии: `randomName`
- используется в POST-запросе в формате `golem-#{randomName}`

### HttpScenario
Написаны 4 сценария:

| сценарий | описание |
|---|---|
| `CheckGoldWarehouseStockScn` | инвентаризация золотого склада |
| `CheckDiamondWarehouseStockScn` | инвентаризация алмазного склада |
| `AddNewDiamondGolemScn` | добавление голема с feeder |
| `CheckBothWarehousesStockAndAddNewDiamondGolemsScn` | смешанный с weights: 40% gold / 30% diamond / 30% golem |

### Simulations
Разработано 5 load-тестов (наследуются от `Simulation`, используют `httpProtocolExample`):

| Тест | Тип | Профиль |
|---|---|---|
| `DebugCheckGoldWarehouseStock` | Debug | 1 atOnceUser |
| `DebugCheckDiamondWarehouseStock` | Debug | 1 atOnceUser |
| `DebugAddNewDiamondGolem` | Debug | 1 atOnceUser |
| `BenchmarkCheckGoldWarehouseStock` | Benchmark | 3 ступени, incrementUsersPerSec(10).times(3).eachLevelLasting(180s), разгон 20s, maxDuration 610s |
| `StabilityCheckBothWarehousesStockAndAddNewDiamondGolems` | Stability | ramp 0→30 за 60s, constant 30 RPS — 600s, maxDuration 670s |

## Результаты

### CASE_1: Benchmark (3 ступени до 30 RPS)

- 11 700 запросов, **0 ошибок**
- p90 = **14 ms**, p95 = **16 ms**, max = 2324 ms (единичные)
- Система прошла все 3 ступени до 30 RPS без единого сбоя

**Вывод:** Тест успешен. NFR выполнен, время отклика низкое. Систему можно эксплуатировать по этому сценарию.

### CASE_2: Stability (смешанный сценарий, 600s)

- 18 053 запроса, **0 ошибок**
- p90 = **10 s**, p95 = **20 s**, max = 55 s
- 24% запросов дольше 1.2s
- Система начала захлёбываться при длительной нагрузке

**Вывод:** Тест неуспешен. Систему нельзя эксплуатировать по этому сценарию без доработок — при длительной работе время отклика не соответствует целевому RPS.

## Запуск

```bash
# Запустить приложение и БД
docker-compose -f spring-petclinic/docker-compose.yml up -d

# Запустить тесты
./gradlew gatlingRun-ru.tbank.answer.simulations.<SimulationName>
```
