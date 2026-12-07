# Prueba técnica Devsu – Microservicios de clientes y cuentas

Solución con dos microservicios en Spring Boot que se comunican de forma asíncrona con RabbitMQ.

Repositorio: https://github.com/fenix8908/prueba_tecnica_devsu.git

```bash
git clone https://github.com/fenix8908/prueba_tecnica_devsu.git
cd prueba_tecnica_devsu
```

| Microservicio | Puerto | Base de datos | Responsabilidad |
|---|---|---|---|
| `ms-clientes` | 8081 | `clientes_db` (PostgreSQL, puerto 5433) | CRUD de clientes y publicación de eventos |
| `ms-cuentas` | 8082 | `cuentas_db` (PostgreSQL, puerto 5434) | Cuentas, movimientos y reporte de estado de cuenta |

## Tecnologías

- Java 21 y Spring Boot 4
- Spring Data JPA con PostgreSQL 16
- RabbitMQ 3.13
- Spring Security (solo para cifrar contraseñas con BCrypt)
- springdoc-openapi (Swagger UI)
- JUnit 5, AssertJ y Testcontainers
- Docker y Docker Compose

## Arquitectura

Los dos microservicios siguen la misma estructura por capas:

```
dominio/          Entidades, enums y puertos de repositorio
aplicacion/       Servicios con la lógica de negocio y excepciones
infraestructura/
  controller/     Controladores REST y manejo global de errores (ProblemDetail)
  persistencia/   Repositorios JPA que implementan los puertos del dominio
  request/        DTOs de entrada con validaciones
  response/       DTOs de salida
  mensajeria/     Configuración de RabbitMQ, publicador y listener
```

### Comunicación entre microservicios

`ms-cuentas` necesita saber si un cliente existe y está activo antes de crearle una cuenta. En lugar de llamar por HTTP a `ms-clientes`, mantiene una **réplica local** de los clientes, sincronizada por eventos:

1. `ms-clientes` crea, actualiza o elimina un cliente y publica un evento (`cliente.creado`, `cliente.actualizado`, `cliente.eliminado`) en el exchange `devsu.exchange`.
2. `ms-cuentas` escucha la cola `cliente.queue` y actualiza su tabla `clientes`.
3. Si un mensaje no se puede procesar, va a la cola de mensajes muertos `devsu.dlq`.

Así `ms-cuentas` sigue funcionando aunque `ms-clientes` esté caído.

## Levantar el proyecto con Docker

Requisitos: Docker Desktop.

```bash
cd ms-clientes
docker compose up -d --build
```

Se levantan cinco contenedores: `pg-clientes`, `pg-cuentas`, `rabbitmq`, `ms-clientes` y `ms-cuentas`. Los microservicios esperan a que sus bases y RabbitMQ estén listos antes de arrancar.

```bash
docker compose ps
docker compose logs -f ms-cuentas
docker compose down
```

`docker compose down -v` además borra los volúmenes con los datos.

## Base de datos

Las tablas las crea Hibernate al arrancar (`ddl-auto: update`). La carpeta `base-datos/` tiene los scripts con el esquema y datos de ejemplo:

- `clientes_db.sql`: tabla `clientes` con tres clientes de ejemplo
- `cuentas_db.sql`: réplica de clientes, `cuentas` y `movimientos`, con cinco cuentas y cuatro movimientos

Los scripts se pueden ejecutar más de una vez sin duplicar datos. Con los contenedores levantados:

```bash
docker exec -i pg-clientes psql -U devsu -d clientes_db < base-datos/clientes_db.sql
docker exec -i pg-cuentas psql -U devsu -d cuentas_db < base-datos/cuentas_db.sql
```

Clientes de ejemplo:

| Nombre | clienteId | Contraseña |
|---|---|---|
| Jose Lema | `8f1c2a4e-6b3d-4e8a-9c71-2d5f0a7b3e11` | 1234 |
| Marianela Montalvo | `3a7e9b2c-1d4f-4c6a-8e52-9b0d1f3a6c22` | 5678 |
| Juan Osorio | `c5d8f1a3-7e2b-4a9c-b613-4e8a2c7d9f33` | 1245 |

Credenciales de PostgreSQL y RabbitMQ: usuario `devsu`, contraseña `devsu123`.

## Endpoints

Documentación interactiva:

- ms-clientes: http://localhost:8081/swagger-ui.html
- ms-cuentas: http://localhost:8082/swagger-ui.html
- Consola de RabbitMQ: http://localhost:15672

### Clientes (`ms-clientes`)

| Método | Ruta | Descripción |
|---|---|---|
| POST | `/clientes` | Crear cliente |
| GET | `/clientes` | Listar clientes |
| GET | `/clientes/{clienteId}` | Obtener cliente |
| PUT | `/clientes/{clienteId}` | Actualizar cliente |
| PATCH | `/clientes/{clienteId}` | Actualizar parcialmente |
| DELETE | `/clientes/{clienteId}` | Eliminar cliente |

```json
POST /clientes
{
  "nombre": "Jose Lema",
  "genero": "Masculino",
  "edad": 35,
  "identificacion": "1712345678",
  "direccion": "Otavalo sn y principal",
  "telefono": "098254785",
  "contrasena": "1234",
  "estado": true
}
```

### Cuentas (`ms-cuentas`)

| Método | Ruta | Descripción |
|---|---|---|
| POST | `/cuentas` | Crear cuenta |
| GET | `/cuentas` | Listar cuentas |
| GET | `/cuentas/{cuentaId}` | Obtener cuenta |
| PUT | `/cuentas/{cuentaId}` | Actualizar cuenta |
| PATCH | `/cuentas/{cuentaId}` | Actualizar parcialmente |

```json
POST /cuentas
{
  "numeroCuenta": "478758",
  "tipoCuenta": "AHORROS",
  "saldoInicial": 2000,
  "estado": true,
  "clienteId": "8f1c2a4e-6b3d-4e8a-9c71-2d5f0a7b3e11"
}
```

`clienteId` es el identificador de negocio del cliente (UUID), no su id numérico. El cliente debe existir y estar activo.

### Movimientos (`ms-cuentas`)

| Método | Ruta | Descripción |
|---|---|---|
| POST | `/movimientos` | Registrar movimiento |
| GET | `/movimientos` | Listar movimientos |
| GET | `/movimientos/{movimientoId}` | Obtener movimiento |
| PUT | `/movimientos/{movimientoId}` | Modificar el valor del último movimiento de una cuenta |

```json
POST /movimientos
{
  "numeroCuenta": "478758",
  "valor": -575
}
```

- Valor positivo: depósito. Valor negativo: retiro.
- Cada movimiento actualiza el saldo disponible de la cuenta y guarda el saldo resultante.
- Si el retiro supera el saldo disponible responde `422` con el mensaje **"Saldo no disponible"**.
- Solo se puede modificar el último movimiento de cada cuenta, para no tener que recalcular el historial.

### Reporte de estado de cuenta (`ms-cuentas`)

```
GET /reportes?fecha=2026-02-01,2026-02-28&cliente=8f1c2a4e-6b3d-4e8a-9c71-2d5f0a7b3e11
```

- `fecha`: fecha inicial y final separadas por coma (`yyyy-MM-dd`), ambas incluidas.
- `cliente`: `clienteId` del cliente.

Devuelve en JSON las cuentas del cliente con sus saldos y los movimientos de cada una dentro del rango:

```json
{
  "clienteId": "8f1c2a4e-6b3d-4e8a-9c71-2d5f0a7b3e11",
  "cliente": "Jose Lema",
  "fechaInicio": "2026-02-01",
  "fechaFin": "2026-02-28",
  "cuentas": [
    {
      "numeroCuenta": "478758",
      "tipoCuenta": "AHORROS",
      "saldoInicial": 2000.00,
      "saldoDisponible": 1425.00,
      "estado": true,
      "movimientos": [
        { "fecha": "2026-02-10T09:15:00", "tipoMovimiento": "RETIRO", "valor": -575.00, "saldo": 1425.00 }
      ]
    }
  ]
}
```

### Errores

Los errores siguen el formato `ProblemDetail` (RFC 9457):

| Código | Caso |
|---|---|
| 400 | Campos inválidos o rango de fechas inválido |
| 404 | Cliente, cuenta o movimiento no encontrado |
| 409 | Número de cuenta o identificación duplicada |
| 422 | Saldo no disponible, cuenta o cliente inactivo, movimiento no editable |

## Pruebas

Prueba unitaria de la entidad `Cliente`:

```bash
cd ms-clientes
./mvnw test -Dtest=ClienteTest
```

## Ejecutar sin Docker

Con las bases y RabbitMQ levantados (`docker compose up -d postgres-clientes postgres-cuentas rabbitmq` desde `ms-clientes`), cada microservicio se ejecuta con:

```bash
./mvnw spring-boot:run
```

La configuración por defecto apunta a `localhost`. En Docker se sobrescribe con las variables `SPRING_DATASOURCE_URL`, `SPRING_RABBITMQ_HOST` y similares.
