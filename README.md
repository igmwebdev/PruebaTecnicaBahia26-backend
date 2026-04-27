# PruebaTecnicaBahia26-backend

Backend de gestion de pedidos construido con Spring Boot, Spring Data JPA, Spring Batch y H2 en memoria.

La aplicacion permite:

- Crear pedidos con estado inicial `NEW`
- Consultar todos los pedidos o filtrarlos por estado
- Ejecutar manualmente un proceso batch para tratar los pedidos `NEW`

## Stack

- Java 11
- Spring Boot 2.7.18
- Spring Web
- Spring Validation
- Spring Data JPA
- Spring Batch
- H2 Database
- Maven

## Requisitos

- Java 11
- Maven 3.8 o superior

## Instalacion

```bash
mvn clean install
```

## Ejecucion

Para arrancar la aplicacion en local:

```bash
mvn spring-boot:run
```

La API queda disponible en `http://localhost:8080`.

Tambien se genera el artefacto:

`target/pruebaTecnicaBahia26-backend-1.0-SNAPSHOT.jar`

## Configuracion

Valores relevantes en `src/main/resources/application.properties`:

- Puerto HTTP: `8080`
- Base de datos: `jdbc:h2:mem:ordersdb`
- Usuario H2: `sa`
- Password H2: vacio
- Batch autoarranque deshabilitado: `spring.batch.job.enabled=false`
- Consola H2: `http://localhost:8080/h2-console`

## API REST

### Crear pedido

`POST /api/orders`

Body:

```json
{
  "customerName": "Laura",
  "product": "Monitor",
  "quantity": 2
}
```

Validaciones:

- `customerName` es obligatorio
- `product` es obligatorio
- `quantity` debe ser mayor o igual que `1`

Respuesta `201 Created`:

```json
{
  "id": 1,
  "customerName": "Laura",
  "product": "Monitor",
  "quantity": 2,
  "status": "NEW",
  "createdAt": "2026-04-27T16:00:00"
}
```

Error de validacion `400 Bad Request`:

```json
{
  "message": "Validation error",
  "errors": {
    "quantity": "must be greater than or equal to 1"
  }
}
```

### Listar pedidos

`GET /api/orders`

Respuesta:

```json
[
  {
    "id": 1,
    "customerName": "Laura",
    "product": "Monitor",
    "quantity": 2,
    "status": "NEW",
    "createdAt": "2026-04-27T16:00:00"
  }
]
```

### Filtrar pedidos por estado

`GET /api/orders?status=NEW`

Estados soportados:

- `NEW`
- `PROCESSED`
- `FAILED`

Si se envia un estado no valido, la API responde con `400 Bad Request`.

### Ejecutar batch

`POST /api/batch/orders/process`

Respuesta:

```json
{
  "executionId": 1,
  "message": "Batch executed"
}
```

Reglas del batch:

- Solo procesa pedidos en estado `NEW`
- Si `quantity` es multiplo de `5`, el pedido pasa a `FAILED`
- En cualquier otro caso, el pedido pasa a `PROCESSED`
- El job se lanza manualmente mediante el endpoint anterior

## CORS

La aplicacion permite peticiones CORS hacia `/api/**` desde:

- `http://localhost:4200`

Metodos permitidos:

- `GET`
- `POST`
- `PUT`
- `DELETE`
- `OPTIONS`

## Arquitectura

El proyecto sigue una estructura hexagonal sencilla:

- `domain`: modelo de dominio
- `application`: casos de uso y puertos
- `adapter.in.rest`: controladores REST, DTOs y manejo de errores
- `adapter.out.persistence`: persistencia con JPA
- `adapter.out.batch`: configuracion y lanzamiento del proceso batch
