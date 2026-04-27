# PruebaTecnicaBahia26-backend

Backend de la prueba tecnica de gestion de pedidos, implementado con Spring Boot, Spring Batch, Spring Data JPA y H2.

La aplicacion permite:

- Crear pedidos con estado inicial `NEW`
- Consultar todos los pedidos o filtrarlos por estado
- Procesar pedidos `NEW` mediante un batch manual

## Tecnologias

- Java 11
- Spring Boot 2.7
- Spring Batch
- Spring Data JPA
- H2
- Maven

## Requisitos

- Java 11
- Maven 3.8 o superior

## Instalacion

1. Clonar el repositorio.
2. Entrar en la carpeta del proyecto.
3. Verificar que `java -version` apunta a Java 11.
4. Instalar dependencias y compilar:

```bash
mvn clean install
```

## Ejecucion

Para arrancar la aplicacion:

```bash
mvn spring-boot:run
```

La API queda disponible en `http://localhost:8080`.

## Endpoints

### Crear pedido

`POST /api/orders`

Ejemplo de body:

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
- `quantity` debe ser mayor que 0

### Listar pedidos

`GET /api/orders`

### Filtrar pedidos por estado

`GET /api/orders?status=NEW`

Estados soportados:

- `NEW`
- `PROCESSED`
- `FAILED`

### Ejecutar el batch

`POST /api/batch/orders/process`

El batch:

- Lee pedidos en estado `NEW`
- Marca como `PROCESSED` los pedidos cuya cantidad no sea multiplo de 5
- Marca como `FAILED` los pedidos cuya cantidad sea multiplo de 5

## Base de datos

La aplicacion usa H2 en memoria. La consola de H2 queda disponible en:

`http://localhost:8080/h2-console`

Configuracion por defecto:

- JDBC URL: `jdbc:h2:mem:ordersdb`
- User: `sa`
- Password: vacio

## Arquitectura

Se ha organizado siguiendo una arquitectura hexagonal basica:

- `domain`: modelo de negocio
- `application`: casos de uso y puertos
- `adapter.in.rest`: entrada REST
- `adapter.out.persistence`: persistencia con JPA
- `adapter.out.batch`: configuracion y ejecucion del batch

## Tests

Para ejecutar los tests:

```bash
mvn test
```
