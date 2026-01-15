# 📘 DuckCompany Person Console App

Aplicación de consola en **Java 21 LTS** que implementa el patrón **MVC (Model–View–Controller)** para la gestión básica de personas.
El proyecto está diseñado con **separación clara de responsabilidades**, código moderno y arquitectura preparada para crecer (persistencia, nuevas vistas, etc.).

---

## 🚀 Tecnologías

* **Java 21 LTS**
* Aplicación de **consola**
* **MVC**
* Programación orientada a objetos
* Características modernas de Java:

    * `record`
    * `enum`
    * `switch` moderno
    * Inmutabilidad
    * Colecciones inmutables

---

## 📋 Requisitos

### Requisitos de sistema

* **JDK 21 LTS** instalado
* IDE recomendado:

    * IntelliJ IDEA
    * Eclipse
    * VS Code con extensión Java
* Sistema operativo:

    * Windows / Linux / macOS

### Verificar versión de Java

```bash
java -version
```

Debe mostrar algo similar a:

```
java 21
```

---

## 📂 Estructura del proyecto

```text
src/main/java/org/example
│
├── Main.java
│
├── controller/
│   └── PersonController.java
│
├── service/
│   └── PersonService.java
│
├── repository/
│   ├── PersonRepository.java
│   └── InMemoryPersonRepository.java
│
├── model/
│   ├── Person.java
│   └── Gender.java
│
└── view/
    └── PersonView.java
```

---

## 🧠 Arquitectura

El proyecto sigue una **arquitectura en capas basada en MVC**:

* **Model**

    * Representa el dominio (`Person`, `Gender`)
    * Contiene validaciones y reglas básicas

* **View**

    * Interacción con el usuario por consola
    * Menú, entrada de datos y salida de información

* **Controller**

    * Orquesta las acciones del usuario
    * Coordina View y Service

* **Service**

    * Lógica de negocio
    * Punto central de la aplicación

* **Repository**

    * Acceso a datos
    * Implementación actual: **memoria**
    * Preparado para archivo o base de datos

---

## ▶️ Cómo funciona la aplicación

Al iniciar el programa:

1. Se cargan **5 personas de ejemplo en memoria**
2. Se muestra un **menú interactivo**:

```text
DuckCompany, S. A. de C. V.

1. Capturar Persona
2. Mostrar Personas
3. Salir
```

### Opciones del menú

#### 1️⃣ Capturar Persona

* Solicita:

    * Nombre
    * Apellido
    * Edad
    * Género
* Valida los datos
* Permite capturar múltiples personas consecutivas

#### 2️⃣ Mostrar Personas

* Muestra todas las personas almacenadas en memoria
* Incluye las personas precargadas y las capturadas por el usuario

#### 3️⃣ Salir

* Finaliza la ejecución del programa

---

## 💾 Persistencia

* Actualmente la información se guarda **en memoria**
* Los datos **se pierden al cerrar la aplicación**
* La arquitectura está preparada para agregar:

    * Persistencia en archivo (JSON / CSV)
    * Base de datos
    * API externa

Sin modificar:

* Controller
* Service
* View

---

## 🧪 Estado del proyecto

* ✔ Funcional
* ✔ Código limpio
* ✔ Java 21 LTS
* ✔ Arquitectura clara
* ✔ Base sólida para crecimiento

---

## 🔜 Posibles mejoras

* Persistencia en archivo
* Formato de salida en tabla
* Tests unitarios (JUnit 5)
* Interfaz gráfica o web
* Validaciones avanzadas

---

## 👤 Autor

Proyecto desarrollado como ejercicio de aprendizaje y práctica de:

* Java moderno
* Diseño de software
* Arquitectura MVC

---

Si quieres, en el próximo mensaje puedo:

* Ajustar el README a **inglés**
* Agregar **badges de GitHub**
* Hacer una **descripción más técnica**
* O escribir el **commit inicial recomendado**

Solo dime 👍
Excelente cierre 👌
Te dejo un **README listo para GitHub**, claro, profesional y alineado a **Java 21 LTS**, MVC y consola.

Puedes **copiar y pegar tal cual** en tu repositorio.

---

# 📘 DuckCompany Person Console App

Aplicación de consola en **Java 21 LTS** que implementa el patrón **MVC (Model–View–Controller)** para la gestión básica de personas.
El proyecto está diseñado con **separación clara de responsabilidades**, código moderno y arquitectura preparada para crecer (persistencia, nuevas vistas, etc.).

---

## 🚀 Tecnologías

* **Java 21 LTS**
* Aplicación de **consola**
* **MVC**
* Programación orientada a objetos
* Características modernas de Java:

    * `record`
    * `enum`
    * `switch` moderno
    * Inmutabilidad
    * Colecciones inmutables

---

## 📋 Requisitos

### Requisitos de sistema

* **JDK 21 LTS** instalado
* IDE recomendado:

    * IntelliJ IDEA
    * Eclipse
    * VS Code con extensión Java
* Sistema operativo:

    * Windows / Linux / macOS

### Verificar versión de Java

```bash
java -version
```

Debe mostrar algo similar a:

```
java 21
```

---

## 📂 Estructura del proyecto

```text
src/main/java/org/example
│
├── Main.java
│
├── controller/
│   └── PersonController.java
│
├── service/
│   └── PersonService.java
│
├── repository/
│   ├── PersonRepository.java
│   └── InMemoryPersonRepository.java
│
├── model/
│   ├── Person.java
│   └── Gender.java
│
└── view/
    └── PersonView.java
```

---

## 🧠 Arquitectura

El proyecto sigue una **arquitectura en capas basada en MVC**:

* **Model**

    * Representa el dominio (`Person`, `Gender`)
    * Contiene validaciones y reglas básicas

* **View**

    * Interacción con el usuario por consola
    * Menú, entrada de datos y salida de información

* **Controller**

    * Orquesta las acciones del usuario
    * Coordina View y Service

* **Service**

    * Lógica de negocio
    * Punto central de la aplicación

* **Repository**

    * Acceso a datos
    * Implementación actual: **memoria**
    * Preparado para archivo o base de datos

---

## ▶️ Cómo funciona la aplicación

Al iniciar el programa:

1. Se cargan **5 personas de ejemplo en memoria**
2. Se muestra un **menú interactivo**:

```text
DuckCompany, S. A. de C. V.

1. Capturar Persona
2. Mostrar Personas
3. Salir
```

### Opciones del menú

#### 1️⃣ Capturar Persona

* Solicita:

    * Nombre
    * Apellido
    * Edad
    * Género
* Valida los datos
* Permite capturar múltiples personas consecutivas

#### 2️⃣ Mostrar Personas

* Muestra todas las personas almacenadas en memoria
* Incluye las personas precargadas y las capturadas por el usuario

#### 3️⃣ Salir

* Finaliza la ejecución del programa

---

## 💾 Persistencia

* Actualmente la información se guarda **en memoria**
* Los datos **se pierden al cerrar la aplicación**
* La arquitectura está preparada para agregar:

    * Persistencia en archivo (JSON / CSV)
    * Base de datos
    * API externa

Sin modificar:

* Controller
* Service
* View

---

## 🧪 Estado del proyecto

* ✔ Funcional
* ✔ Código limpio
* ✔ Java 21 LTS
* ✔ Arquitectura clara
* ✔ Base sólida para crecimiento

---

## 🔜 Posibles mejoras

* Persistencia en archivo
* Formato de salida en tabla
* Tests unitarios (JUnit 5)
* Interfaz gráfica o web
* Validaciones avanzadas

---

## 👤 Autor

Proyecto desarrollado como ejercicio de aprendizaje y práctica de:

* Java moderno
* Diseño de software
* Arquitectura MVC

---

