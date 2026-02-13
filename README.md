# Food Server

Servidor para servicio de asistencia de ventas.

## Requisitos

* Java 21
* Maven

## Configuración

El proyecto requiere la configuración de variables de entorno para la conexión a la base de datos y el puerto del servidor.
Puedes consultar el archivo `.env.example` para ver las variables requeridas.

Variables necesarias:
* `URL`: URL de conexión a la base de datos (ej. `jdbc:postgresql://localhost:5432/food_db`)
* `USER_DB`: Usuario de la base de datos
* `PASSWORD_DB`: Contraseña de la base de datos
* `PORT`: Puerto del servidor (ej. `8080`)

## Ejecución

Para ejecutar la aplicación utilizando Maven:

```bash
./mvnw spring-boot:run
```

## Documentación API

El proyecto incluye SpringDoc OpenAPI. Una vez iniciada la aplicación, puedes acceder a la documentación de la API en:

http://localhost:8080/swagger-ui.html
