# Backend de Gestión para Verdulería

Backend desarrollado en Java con Spring Boot para la gestión de una verdulería.

## Características principales

- **CRUD completo** para las entidades *Producto* y *Categoría*.
- **Relación** `@ManyToOne` entre Producto y Categoría.
- Validaciones de datos con **Hibernate Validator**
- **Excepciones** personalizadas y centralizadas con `@ControllerAdvice`.
- **Persistencia de datos** con Spring Data JPA y MySQL (base de datos relacional).
- **Lombok** para reducir la repetición de código (getters, setters, constructores).

## Arquitectura:
- **Controller**: controla los endpoints
- **Service**: maneja la lógica de negocios
- **Repository**: gestiona el acceso a los datos de la BBDD
- **Model**: representa las entidades en la BBDD

## Instalación y ejecución

Prerrequisitos:

- Java 25
- Maven
- XAMPP

1. Clonar el repositorio
```bash
git clone https://github.com/EstevezFrancisco/2026-TalentoTech-BackEnd-Java-final.git
cd verduleria
```

2. Levantar la base de datos
  - Iniciar XAMP y activar los módulos Apache y MySQL
  - Navegar a `http://localhost/phpmyadmin/`
  - Crear la base de datos `verduleria`
  ```
  CREATE DATABASE verduleria
	DEFAULT CHARACTER SET = 'utf8mb4';
  ```

3. Crear y configurar `application.properties` en `src/main/resources/`
```
spring.application.name=verduleria

spring.datasource.url=jdbc:mysql://localhost:3306/verduleria
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect
```

4. Ejecutar el proyecto desde el IDE o con el comando:
```
./mvnw spring-boot:run
```

5. Esperar la carga automática de los datos de prueba (que se obtienen de `VerduleriaApplication`)

## Endpoints

Base URL: `http://localhost:8080`

### Categoría
|Método|Endpoint|Descripción|
|------|--------|-----------|
|GET|`/categorias`|Lista todas las categorias|
|GET|`/categorias/{id}`|Obtiene una categoría por ID|
|POST|`/categorias`|Crea una nueva categoría|
|PUT|`/categorias/{id}`|Actualiza una categoría|
|DELETE|`/categorias/{id}`|Elimina una categoría|

#### Ejemplo de uso
Válido:
```
#### GET ALL
GET http://localhost:8080/categorias HTTP/1,1

#### GET BY ID
GET http://localhost:8080/categorias/1 HTTP/1,1

#### POST/CREATE
POST http://localhost:8080/categorias HTTP/1,1
Content-Type: application/json

{
    "nombre": "Condimentos y hierbasss",
    "descripcion": "Descripción descriptiva de la categoría descripta"
}

#### PUT/UPDATE
PUT http://localhost:8080/categorias/3 HTTP/1,1
Content-Type: application/json

{
    "nombre": "Condimentos y hierbas",
    "descripcion": "Hierbas frescas, aromáticas y condimentos"
}

#### DELETE
DELETE http://localhost:8080/categorias/3 HTTP/1,1
```

Inválido:
```
#### ERROR GET BY ID
GET http://localhost:8080/categorias/-1 HTTP/1,1

#### ERROR POST/CREATE
POST http://localhost:8080/categorias HTTP/1,1
Content-Type: application/json

{
    "nombre": ""
}

#### ERROR PUT/UPDATE
PUT http://localhost:8080/categorias/-1 HTTP/1,1
Content-Type: application/json

{
    "nombre": "Condimentos y hierbas",
    "descripcion": "Hierbas frescas, aromáticas y condimentos"
}

#### ERROR DELETE
DELETE http://localhost:8080/categorias/-1 HTTP/1,1
```

### Producto

|Método|Endpoint|Descripción|
|------|--------|-----------|
|GET|`/productos`|Lista todos los productos|
|GET|`/productos/{id}`|Obtiene un producto por ID|
|GET|`/productos/nombre/{nombre}`|Busca producto por nombre|
|GET|`/productos/categoria/{categoria}`|Busca producto por categoría|
|GET|`/productos/stock/{stock}`|Busca producto por stock exacto|
|GET|`/productos/stock-maximo/{stock}`|Busca producto por stock menor o igual|
|GET|`/productos/precio-maximo/{precio}`|Busca producto por precio menor o igual|
|POST|`/productos`|Crea un nuevo producto|
|PUT|`/productos/{id}`|Actualiza un producto|
|DELETE|`/productos/{id}`|Elimina un producto|

#### Ejemplo de uso

Válido:
```
#### GET ALL
GET http://localhost:8080/productos HTTP/1,1

#### GET BY NOMBRE
GET http://localhost:8080/productos/nombre/papa HTTP/1,1

#### GET BY CATEGORIA
GET http://localhost:8080/productos/categoria/fruta HTTP/1,1

#### GET BY STOCK EXACTO
GET http://localhost:8080/productos/stock/30 HTTP/1,1

#### GET BY STOCK MAXIMO
GET http://localhost:8080/productos/stock-maximo/60 HTTP/1,1

#### GET BY PRECIO MAXIMO
GET http://localhost:8080/productos/precio-maximo/4000 HTTP/1,1

#### POST/CREATE
POST http://localhost:8080/productos HTTP/1,1
Content-Type: application/json

{
    "nombre": "Cebollla",
    "precio": 8900,
    "stock": 2
}

#### PUT/UPDATE
PUT http://localhost:8080/productos/9 HTTP/1,1
Content-Type: application/json

{
    "nombre": "Cebolla",
    "precio": 2900,
    "stock": 50,
    "categoria": { "id": 1 }
}

#### GET BY ID
GET http://localhost:8080/productos/9 HTTP/1,1

#### DELETE
DELETE http://localhost:8080/productos/9 HTTP/1,1
```

Inválido:
```
#### ERROR GET BY ID
GET http://localhost:8080/productos/-1 HTTP/1,1

#### ERROR POST/CREATE
POST http://localhost:8080/productos HTTP/1,1
Content-Type: application/json

{
    "nombre": "",
    "precio": -8900,
    "stock": -2
}

#### ERROR PUT/UPDATE
PUT http://localhost:8080/productos/2 HTTP/1,1
Content-Type: application/json

{
    "nombre": "",
    "precio": -1,
    "stock": -1
}

#### ERROR DELETE
DELETE http://localhost:8080/productos/-1 HTTP/1,1
```