# Demo 

aplication con servicio bloqueante donde la persistencia 
a base de datos se hace con un hilo de forma asincrona

## Requisitos
- Docker & docker-compose
- Java 21 
- Maven 3.9.4

## Levantar con Docker
1. `docker-compose up --build`
2. API disponible en `http://localhost:8080`
3. Swagger UI: `http://localhost:8080/swagger-ui/index.html`

## Endpoints principales
- POST `/api/calc` { "num1": 10, "num2": 20 }
- GET `/api/history?page=0&size=20`

## Tests
`mvn test`

## Notas
- El porcentaje se cachea 30 minutos con Caffeine.
- Si el servicio externo no responde, se intenta usar el valor en caché; si no existe, la API responde 503.
