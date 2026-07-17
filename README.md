# IoT API - Proyecto Final Backend Java Developer

API REST para la recolección, almacenamiento y consulta de datos provenientes de dispositivos IoT (ESP32 y Zigbee) en un entorno minero. Desarrollada con **Java + Spring Boot**, seguridad con **Spring Security (Basic Auth)**, documentación con **Swagger**, y base de datos **PostgreSQL**.

> 🐳 El proyecto está containerizado con Docker: se levanta con un solo comando, sin necesidad de instalar PostgreSQL ni configurar nada manualmente.

---

## Objetivo del Proyecto

Construir una API robusta y segura, capaz de recibir datos desde sensores IoT (vía HTTP, y opcionalmente Kafka), almacenarlos, y permitir su posterior consulta y filtrado por compañía, ubicación y sensor.

---

## Tecnologías Utilizadas

- Java 21
- Spring Boot 3.4
- Spring Security (Basic Auth)
- Spring Data JPA
- PostgreSQL 16
- Swagger / Springdoc OpenAPI
- Docker & Docker Compose
- Maven

---

## Cómo ejecutar el proyecto (Docker)

### Requisitos previos
- [Docker Desktop](https://www.docker.com/products/docker-desktop/) instalado y corriendo.

### Pasos

1. Clona el repositorio y entra a la carpeta del proyecto:
   ```bash
   git clone https://github.com/fabyDiaz/Proyecto-final-e1.git
   cd Proyecto-final-e1
   ```

2. Copia el archivo de variables de entorno de ejemplo y ajústalo si quieres:
   ```bash
   cp .env.example .env
   ```
   Los valores por defecto ya funcionan para levantar el proyecto localmente sin cambiar nada.

3. Levanta todo con un solo comando:
   ```bash
   docker compose up --build
   ```
   Esto construye la imagen de la app, levanta PostgreSQL, crea las tablas, y siembra datos de prueba automáticamente (compañía, ubicación y sensor demo).

4. Verifica que todo esté arriba revisando en los logs de la terminal que aparezcan las líneas:
   ```
   Usuario administrador creado con éxito.
   === DATOS DEMO CREADOS ===
   Company API Key: ...
   Sensor API Key: ...
   ```

5. Listo. La API queda disponible en:
    - **Swagger UI**: http://localhost:8081/swagger-ui.html
    - **API base**: http://localhost:8081/api/v1/

Para detener todo: `Ctrl + C` en la terminal, o `docker compose down` desde otra terminal. Los datos quedan persistidos en un volumen de Docker entre reinicios; si quieres partir desde cero, usa `docker compose down -v`.

---

## Seguridad

- La API usa **autenticación básica (Basic Auth)**.
- Existe un usuario administrador único, creado automáticamente al levantar el proyecto (usuario/clave configurables vía variables de entorno `ADMIN_USERNAME` / `ADMIN_PASSWORD`, con valores demo por defecto — ver `.env.example`). El admin puede crear, editar y eliminar compañías, ubicaciones, sensores y datos.
- Las operaciones de lectura (GET) son públicas.
- Las escrituras de datos de sensores (POST a `/sensor_data`) requieren incluir el `company_api_key` correspondiente, generado automáticamente para la compañía demo (visible en los logs al levantar el proyecto).

---

## Estructura de Datos

- **Admin**: usuario autenticado vía Basic Auth.
- **Company**: representa una empresa minera. Tiene un `company_api_key`.
- **Location**: lugar físico donde están los sensores.
- **Sensor**: contiene metainformación del sensor y una `sensor_api_key`.
- **Sensor Data**: mediciones enviadas por los sensores en formato JSON.

## Arquitectura del proyecto

<img src="assets/arquiecturasistemaiot.drawio.png" alt="Arquitectura" width="600">

---

## Pipeline IoT completo (Kafka) — opcional

Además de esta API, el proyecto contempla un pipeline de simulación de sensores vía Kafka, en repos separados:

- [Kafka Consumer](https://github.com/fabyDiaz/kafka-proyecto-final-tf/tree/consumer-refresh)
- Kafka Producer (simulador de sensores, envía datos cada 30s)

> ⚠️ **Nota**: estos componentes están en desarrollo activo y aún no están 100% sincronizados con la API principal (puertos y API key deben alinearse manualmente por ahora). Para probar la API principal por sí sola, no son necesarios — el flujo de Docker de arriba es autosuficiente.

---

## Documentación adicional

- **Informe Técnico**: [Ver documento](https://drive.google.com/file/d/1n7LQOSlvzCzS6xLwMkueKtIM1VBGkZWs/view?usp=sharing)