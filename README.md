# Consigna de Práctica: Spring + JUnit + Mockito

## Objetivo

El objetivo de esta práctica es que puedas:

1. Aprender a escribir **tests unitarios** usando **JUnit 5** y **Mockito**, aislando dependencias externas.
2. Validar el **coverage** de tu código usando Jacoco y Maven.

---

## Endpoints disponibles

La aplicación ya cuenta con un **controller** que expone los siguientes endpoints:

| Método | URL                     | Descripción                       |
| ------ | ----------------------- | --------------------------------- |
| GET    | `/api/users`            | Devuelve la lista de usuarios.    |
| GET    | `/api/users/{id}`       | Devuelve un usuario por su ID.    |
| GET    | `/api/users/{id}/posts` | Devuelve los posts de un usuario. |

Estos endpoints utilizan un **service (`UserService`)**, que a su vez obtiene los datos a través de un **repository** que consulta la API pública [JSONPlaceholder](https://jsonplaceholder.typicode.com/).

---

## Clases y tests a completar

### 1. **Controller**

* **Clase**: `java.com.mobydigital.preacademy.junit_mockito.controller.UserController`
* **Test**: `test.controller.junit_mockito.preacademy.mobydigital.com.java.UserControllerTest`
* **Tarea**:

    * Completar el test `getUserById_ShouldReturnOkAndUser()`.
    * Usar `MockMvc` para simular requests a los endpoints.
    * Mockear `UserService` usando `@MockitoBean` para no depender de la API externa.

---

### 2. **Service**

* **Clase**: `java.com.mobydigital.preacademy.junit_mockito.service.UserService`
* **Test**: `test.service.junit_mockito.preacademy.mobydigital.com.java.UserServiceTest`
* **Tarea**:

    * Implementar tests unitarios para los métodos del service (`getAllUsers`, `getUserById`, `getPostsByUser`).
    * Mockear los **repositories** para aislar la lógica del service.
    * Usar `Mockito` (`when(...).thenReturn(...)`) y `Assertions` para validar resultados.
    * Apuntar a lograr un **coverage lo más alto posible**.

---

## Validación del coverage con Jacoco y Maven

La práctica está preparada para que puedas verificar el **coverage de tests** usando Jacoco.

### Pasos:

1. Abrir terminal en la raíz del proyecto.
2. Ejecutar el siguiente comando:

```bash
mvn clean verify
```

3. Maven compilará el proyecto, ejecutará los tests y generará el reporte de Jacoco.
4. El reporte de cobertura se encuentra en:

```
junit-mockito/target/site/jacoco/index.html
```

* Abrir este archivo en un navegador.
* Revisar el **porcentaje de coverage** por clase y por paquete.
* El objetivo es que el **service y el controller** tengan la mayor cobertura posible.

---

## Puntos importantes

* No se debe realizar **llamadas reales a la API externa** durante los tests unitarios.
* Todos los tests deben **aislar dependencias externas** usando Mockito (`@MockitoBean` en controllers, mocks de repositories en services).
* El proyecto ya tiene una estructura base para que completes los tests y observes cómo funcionan los endpoints simulando requests.
* Se recomienda **ejecutar `mvn clean verify` frecuentemente** para ir verificando el coverage mientras desarrollas.

## Para levantar la app

En caso de querer probar los endpoints por postman, la app se levanta con el siguiente comando:

```
mvn spring-boot:run 
```