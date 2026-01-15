Perfecto 🙌. Te preparo un **README reducido y optimizado para tu repo**, eliminando lo repetido y dejando solo lo esencial, claro y profesional.  

---

# 📘 DuckCompany Person Console App

Aplicación de consola en **Java 21 LTS** que implementa el patrón **MVC (Model–View–Controller)** para la gestión básica de personas.  
Diseñada con **separación clara de responsabilidades**, código moderno y arquitectura preparada para crecer (persistencia, nuevas vistas, etc.).

---

## 🚀 Tecnologías

* **Java 21 LTS**
* Aplicación de **consola**
* **MVC**
* Programación orientada a objetos
* Características modernas de Java: `record`, `enum`, `switch` moderno, inmutabilidad, colecciones inmutables

---

## 📋 Requisitos

* **JDK 21 LTS** instalado  
* IDE recomendado: IntelliJ IDEA / Eclipse / VS Code  
* Compatible con **Windows / Linux / macOS**

Verificar versión:

```bash
java -version
```

Debe mostrar algo similar a `java 21`.

---

## 📂 Estructura del proyecto

```text
src/main/java/org/example
│
├── Main.java
├── controller/PersonController.java
├── service/PersonService.java
├── repository/
│   ├── PersonRepository.java
│   └── InMemoryPersonRepository.java
├── model/
│   ├── Person.java
│   └── Gender.java
└── view/PersonView.java
```

---

## 🧠 Arquitectura

* **Model** → dominio (`Person`, `Gender`) y validaciones  
* **View** → interacción por consola (menú, entrada/salida)  
* **Controller** → coordina acciones entre View y Service  
* **Service** → lógica de negocio  
* **Repository** → acceso a datos (actualmente en memoria, preparado para archivo/BD)

---

## ▶️ Funcionamiento

Al iniciar:

1. Se cargan **5 personas de ejemplo en memoria**  
2. Se muestra un menú interactivo:

```text
DuckCompany, S. A. de C. V.

1. Capturar Persona
2. Mostrar Personas
3. Salir
```

* **Capturar Persona** → solicita nombre, apellido, edad y género, valida y permite múltiples registros  
* **Mostrar Personas** → lista todas las personas (precargadas + capturadas)  
* **Salir** → finaliza el programa  

---

## 💾 Persistencia

* Actual: **en memoria** (datos se pierden al cerrar)  
* Preparado para: archivo (JSON/CSV), base de datos o API externa  
* Sin modificar Controller, Service ni View

---

## 🔜 Mejoras futuras

* Persistencia en archivo/BD  
* Formato de salida en tabla  
* Tests unitarios (JUnit 5)  
* Interfaz gráfica o web  
* Validaciones avanzadas  

---

## 👤 Autor

Proyecto desarrollado como ejercicio de aprendizaje en:

* Java moderno  
* Diseño de software  
* Arquitectura MVC  

---

👉 Este README ya está **reducido y sin repeticiones**, listo para tu repositorio.  

¿Quieres que también lo traduzca al **inglés** y le agregue **badges de GitHub** para hacerlo más profesional?