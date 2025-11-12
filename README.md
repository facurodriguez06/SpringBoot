# productos-api

API REST para gestión de productos de un e-commerce básico.  
Trabajo Práctico integrador de **Programación III - Tecnicatura Universitaria en Programación (UTN)**.

## 📝 Descripción

La API permite:

- Crear, listar, consultar, actualizar y eliminar productos.
- Filtrar productos por categoría.
- Actualizar parcialmente el stock de un producto.
- Validar datos de entrada con Bean Validation.
- Manejar errores de forma centralizada con `@ControllerAdvice`.
- Persistir datos con Spring Data JPA + H2.
- Documentar automáticamente los endpoints con Swagger / OpenAPI.

## ⚙ Tecnologías utilizadas

- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- H2 Database
- Bean Validation (Jakarta Validation)
- Lombok
- Spring Boot DevTools
- Springdoc OpenAPI (Swagger UI)
- Maven

## 🚀 Cómo clonar y ejecutar

```bash
git clone https://github.com/tu-usuario/productos-api.git
cd productos-api
mvn spring-boot:run
```

La aplicación se levantará por defecto en: `http://localhost:8080`.

## 🌐 Endpoints principales

| Método | Ruta                         | Descripción                               |
|--------|------------------------------|-------------------------------------------|
| GET    | /api/productos               | Lista todos los productos                 |
| GET    | /api/productos/{id}          | Obtiene un producto por ID                |
| GET    | /api/productos/categoria/{c} | Lista productos por categoría             |
| POST   | /api/productos               | Crea un nuevo producto                    |
| PUT    | /api/productos/{id}          | Actualiza completamente un producto       |
| PATCH  | /api/productos/{id}/stock    | Actualiza solo el stock de un producto    |
| DELETE | /api/productos/{id}          | Elimina un producto                       |

## 📚 Swagger UI

- UI interactiva: `http://localhost:8080/swagger-ui/index.html`
- JSON OpenAPI: `http://localhost:8080/v3/api-docs`

Desde Swagger UI podés:

- Probar los endpoints (GET, POST, PUT, PATCH, DELETE).
- Ver los esquemas de los DTOs.
- Ver códigos de respuesta (200, 201, 400, 404, 500).

## 🗄 Consola H2

- URL: `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:productosdb`
- Usuario: `sa`
- Password: *(vacío)*

Desde la consola H2 podés consultar la tabla `PRODUCTO` y verificar los datos persistidos.

## ✅ Casos de prueba sugeridos (Swagger UI)

1. **Crear productos**
   - Crear al menos 5 productos de distintas categorías.
   - Probar producto sin nombre (debe devolver 400).
   - Probar producto con precio negativo (debe devolver 400).

2. **Listar productos**
   - Listar todos los productos.
   - Filtrar por una categoría específica.

3. **Obtener producto por ID**
   - Buscar un ID existente.
   - Buscar un ID inexistente (debe devolver 404).

4. **Actualizar producto**
   - Actualizar completamente un producto con `PUT`.
   - Actualizar solo el stock con `PATCH`.

5. **Eliminar producto**
   - Eliminar un producto con `DELETE`.
   - Verificar que devuelve 204.
   - Intentar obtenerlo nuevamente (404).

## 🔗 Accesos rápidos

- API base: `http://localhost:8080/api/productos`
- Swagger UI: `http://localhost:8080/swagger-ui/index.html`
- H2 Console: `http://localhost:8080/h2-console`

## 💭 Conclusiones (para completar)

> Aquí podés escribir tus conclusiones personales sobre lo aprendido al desarrollar el TP:
> - Qué te resultó más desafiante.
> - Qué te ayudó a entender mejor APIs REST.
> - Cómo se conecta esto con proyectos reales.

## 👤 Autor

- Nombre: *[Tu Nombre Completo]*
- Legajo: *[Tu Legajo]*
