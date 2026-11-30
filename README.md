# PanalSuite Mobile — Evaluación Parcial 3
## Integrante
- **Nombre:** Javier Huaman Arias
- **Asignatura:** Desarrollo de Aplicaciones Móviles (DSY1105).
- **Evaluación:** Evaluación Parcial 3.
- **Modalidad:** Desarrollo individual.
- **Número de equipo:** No asignado.

## 1. Propósito
Aplicación móvil académica para gestionar solicitudes operativas. El flujo completo conecta la app Android con dos microservicios Spring Boot y una API externa.

## 2. Tecnologías y función
- Kotlin + Jetpack Compose: interfaz móvil.
- Material 3: sistema visual.
- MVVM + ViewModel: separación de UI y lógica.
- DataStore Preferences: almacenamiento local y recuperación de datos.
- Retrofit + OkHttp: consumo de REST.
- Spring Boot: microservicios propios.
- H2: base de datos independiente por microservicio.
- JUnit: pruebas unitarias.
- GitHub: control de versiones y colaboración.

## 3. Funcionalidades
- Perfiles: Solicitante, Resolutor y Supervisor.
- Bandeja de solicitudes.
- Crear solicitud con validación.
- CRUD contra microservicio.
- Cambio de estado y trazabilidad.
- Eliminación.
- Persistencia local como respaldo cuando no existe conexión.
- Panel de indicadores.
- Consumo de API externa Open-Meteo para clima de Santiago.
- Indicadores de integración.

## 4. Arquitectura
```mermaid
flowchart LR
    U[Usuario] --> A[Android Kotlin + Compose]
    A --> VM[ViewModel / MVVM]
    VM --> R[Repositorio]
    R --> D[DataStore]
    R --> S[Retrofit]
    S --> MS1[Microservicio Solicitudes :8081]
    MS1 --> DB1[(H2 Solicitudes)]
    S --> MS2[Microservicio Usuarios :8082]
    MS2 --> DB2[(H2 Usuarios)]
    A --> EXT[API externa Open-Meteo]
```

## 5. Flujo principal
```mermaid
flowchart TD
    A[Crear solicitud] --> B[Validación local]
    B -->|válida| C[Retrofit POST]
    C --> D[Spring Boot]
    D --> E[Base H2]
    E --> F[Respuesta JSON]
    F --> G[ViewModel]
    G --> H[UI actualizada]
    G --> I[DataStore como respaldo local]
```

## 6. Endpoints
### Solicitudes
- GET `/api/solicitudes`
- GET `/api/solicitudes/{id}`
- POST `/api/solicitudes`
- PUT `/api/solicitudes/{id}`
- DELETE `/api/solicitudes/{id}`

### Usuarios
- GET `/api/usuarios`
- POST `/api/usuarios`

### API externa
- Open-Meteo: `https://api.open-meteo.com/v1/forecast`
- Parámetros: latitude, longitude, current_weather=true.

## 7. Ejecución
1. Abrir `desarrollo-de-aplicaciones` en Android Studio.
2. Ejecutar los dos microservicios desde `backend/`.
3. Ejecutar la app en un emulador Android.
4. El emulador accede al computador mediante `10.0.2.2`.
5. En dispositivo físico, reemplazar las URLs de `app/build.gradle.kts` por la IP LAN del computador.

## 8. Pruebas
Las pruebas unitarias se encuentran en `app/src/test` y validan reglas de formulario y lógica básica. Ejecutar:
`./gradlew test`

## 9. APK firmado
El proyecto incluye configuración para generar APK release. Para crear una firma académica:
`keytool -genkeypair -v -keystore panalsuite-academica.jks -keyalg RSA -keysize 2048 -validity 10000 -alias panalsuite`
Luego configurar la firma release en Gradle y ejecutar `./gradlew assembleRelease`.

> La defensa exige explicar y demostrar en vivo la modificación de una funcionalidad, por lo que se recomienda practicar el cambio de un endpoint o validación antes de la presentación.
## 10. Archivos de entrega

- [Código fuente de la aplicación](./desarrollo-de-aplicaciones/app/)
- [Microservicios Spring Boot](./desarrollo-de-aplicaciones/backend/)
- [Descargar APK firmado](./app-release.apk)
- [Documento de evidencias](./Evidencias/PanalSuite_Evidencias_AplicacionesMoviles.docx)
- [Pruebas unitarias](./desarrollo-de-aplicaciones/app/src/test/)
- [Documentación técnica](./desarrollo-de-aplicaciones/docs/)

## 11. Resultados de pruebas

- Pruebas unitarias ejecutadas: 47.
- Pruebas exitosas: 47.
- Fallos: 0.
- Tasa de éxito: 100%.
- Cobertura global de instrucciones: 15%.
- Cobertura de dominio: 100%.
- Cobertura de modelos: 98%.
- Cobertura de datos: 67%.

La cobertura global todavía no alcanza el 80% solicitado. Las pruebas instrumentadas de interfaz no se completaron correctamente.
