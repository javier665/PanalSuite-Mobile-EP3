# Guion de defensa — máximo 10 minutos

> Llevar como apoyo personal los pasos, pero durante la defensa no usar IA ni recursos externos. La pauta indica demo en vivo.

## 0:00–1:00 — Contexto
“PanalSuite permite registrar y gestionar solicitudes operativas. La solución conecta una aplicación Android con microservicios propios y una API externa.”

Mostrar primero:
- Diagrama de flujo.
- Diagrama de arquitectura.
- Tecnologías: Kotlin, Compose, Material 3, MVVM, ViewModel, DataStore, Retrofit, Spring Boot, H2 y JUnit.

## 1:00–3:30 — Demo móvil
1. Mostrar selector de rol.
2. Entrar a Bandeja.
3. Abrir una solicitud.
4. Mostrar descripción, prioridad, estado e historial.
5. Cambiar estado.
6. Guardar y verificar el cambio.
7. Ir a Crear.
8. Intentar enviar formulario incompleto para demostrar validación.
9. Completarlo y crear solicitud.

## 3:30–5:30 — Microservicios
Mostrar los dos servicios ejecutándose:
- solicitudes-service :8081
- usuarios-service :8082

Explicar:
- Controller recibe HTTP.
- JPA Repository persiste.
- H2 almacena.
- Retrofit conecta Android con REST.

Mostrar un GET y un POST/PUT desde la app.

## 5:30–6:30 — API externa
Abrir Resumen y mostrar el indicador de clima.
Explicar que el dato viene de Open-Meteo y no de la base propia.

## 6:30–7:30 — Persistencia y pruebas
Explicar DataStore como respaldo local.
Ejecutar las pruebas JUnit y explicar qué validan.

## 7:30–8:30 — GitHub y APK
Mostrar commits de ambos integrantes, ramas y estructura del repositorio.
Mostrar el proceso de generación del APK release y la configuración de firma.

## 8:30–10:00 — Modificación en vivo
Ejemplo preparado:
- Cambiar el mensaje de una validación.
- Ejecutar la app.
- Demostrar el cambio.
- Explicar que el cambio modifica el comportamiento observable de la aplicación.

## Preguntas que debes dominar
- ¿Por qué MVVM?
- ¿Qué hace ViewModel?
- ¿Qué diferencia hay entre API externa y microservicio propio?
- ¿Qué endpoint usaste para actualizar una solicitud?
- ¿Dónde se guarda la información local?
- ¿Qué hace Retrofit?
- ¿Qué prueba tu test unitario?
- ¿Cómo generarías el APK firmado?
- ¿Cómo demostrarías un CRUD?
- ¿Qué ocurre si el backend está caído?

Respuesta para offline:
“La app conserva los datos en DataStore como respaldo y continúa mostrando la información disponible; cuando existe conectividad vuelve a intentar la sincronización.”
