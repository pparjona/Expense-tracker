# 💰 Expense Tracker API

API RESTful desarrollada con **Java 17** y **Spring Boot 3** para la gestión eficiente de gastos personales. 
Este proyecto implementa principios de **Clean Architecture**, validación de datos y documentación automática.

![Java](https://img.shields.io/badge/Java-17-orange)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.0-green)
![Status](https://img.shields.io/badge/Status-Completed-blue)

## 🚀 Tecnologías Utilizadas

* **Core:** Java 17, Spring Boot 3 (Web).
* **Base de Datos:** H2 Database (In-memory para desarrollo rápido).
* **ORM:** Spring Data JPA / Hibernate.
* **Validación:** Hibernate Validator (JSR 380).
* **Documentación:** OpenAPI 3 (Swagger UI).
* **Herramientas:** Maven, Lombok.

## 📋 Funcionalidades (Endpoints)

La API permite realizar operaciones CRUD completas sobre los gastos:

| Método | Endpoint | Descripción |
| :--- | :--- | :--- |
| `GET` | `/api/expenses` | Listar todos los gastos registrados. |
| `POST` | `/api/expenses` | Registrar un nuevo gasto (con validación). |
| `GET` | `/api/expenses/{id}` | Obtener detalle de un gasto específico. |
| `DELETE` | `/api/expenses/{id}` | Eliminar un gasto por ID. |

## 🛠️ Cómo ejecutar el proyecto

### Prerrequisitos
* JDK 17 o superior.
* Maven.

### Pasos
1.  Clonar el repositorio:
    ```bash
    git clone [https://github.com/tu-usuario/expense-tracker.git](https://github.com/tu-usuario/expense-tracker.git)
    ```
2.  Navegar a la carpeta y ejecutar:
    ```bash
    mvn spring-boot:run
    ```
3.  La aplicación iniciará en el puerto `8080`.

## 📖 Documentación y Pruebas

Una vez iniciada la aplicación, puedes interactuar con ella visualmente a través de **Swagger UI**:

👉 **[http://localhost:8080/swagger-ui.html](http://localhost:8080/swagger-ui.html)**

Ahí podrás probar los endpoints directamente desde el navegador sin necesidad de Postman.

---
Desarrollado por Pablo Arjona García - 19/11/2025
