# PanalSuite Backend

Se incluyen dos microservicios Spring Boot, cada uno con su propia base H2 persistente.

- solicitudes-service: `http://localhost:8081`, CRUD `/api/solicitudes`
- usuarios-service: `http://localhost:8082`, GET `/api/usuarios`

## Ejecución
En cada carpeta:
`./gradlew bootRun`

El H2 queda en `data/` y la consola está habilitada. La app Android usa `10.0.2.2` para acceder al host desde el emulador.

## Arquitectura
Android (MVVM + Retrofit) → microservicios REST → H2.
La API externa Open-Meteo se consume directamente desde la app para mostrar el clima de Santiago.
