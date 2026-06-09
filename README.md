# Reto de Automatización - SauceDemo (Accenture)

Proyecto de automatización de pruebas web para la plataforma SauceDemo, desarrollado como parte del proceso de selección para QA Automation en Accenture.

## ️ Stack Tecnológico
- **Lenguaje:** Java 21
- **Gestor de dependencias:** Gradle
- **Framework base:** Serenity BDD
- **BDD:** Cucumber
- **Patrón de diseño:** Screenplay

##  Cómo ejecutar las pruebas
Para correr la suite de pruebas desde la terminal y generar el reporte completo, ejecuta el siguiente comando en la raíz del proyecto:

```bash
gradle clean test aggregate


Preguntas Teóricas y Arquitectura

1. ¿Cuál es la diferencia entre TDD y BDD?
TDD (Test-Driven Development) se enfoca en el desarrollo: el programador escribe la prueba unitaria antes de hacer el código, asegurando que a nivel técnico funcione.
BDD (Behavior-Driven Development) va más allá y se enfoca en el comportamiento del negocio: usamos lenguaje natural (Gherkin/Cucumber) para que las pruebas sean entendibles por cualquier persona del equipo (QA, Devs, Product Owners), validando que el sistema haga lo que el usuario realmente necesita.

2. ¿Qué es el patrón Screenplay y por qué usarlo?
Es un patrón de diseño para automatización que evoluciona el clásico Page Object Model (POM). En lugar de centrarse en las “páginas”, se centra en los “Actores” y las acciones (Tasks) que pueden realizar, aplicando principios SOLID. Lo uso porque hace que el código sea mucho más reutilizable, escalable y fácil de leer, separando responsabilidades (UI, Tasks, Questions).

3. ¿Qué es Serenity BDD?
Es un framework open-source que facilita muchísimo la automatización de pruebas, integrándose nativamente con Cucumber y Screenplay. Su mayor ventaja y la razón por la que lo usamos es que genera “Living Documentation” (reportes vivos): unos informes HTML súper detallados y visuales de cada paso que dio el robot, ideales para mostrar evidencia al cliente.

4. Estructura del Proyecto
Organicé el proyecto siguiendo las buenas prácticas de Screenplay para garantizar escalabilidad y fácil mantenimiento:

En src/main/java/com/accenture/qa/:

ui: Contiene los Targets (localizadores exactos de los elementos web).

tasks: Contiene las acciones de alto nivel que hace el actor (ej. HacerLogin, AgregarProducto).

questions: Contiene las aserciones para validar el estado del sistema (ej. ValidarTitulo, ValidarError).

En src/test/java/com/accenture/qa/:

stepdefinitions: Conecta los pasos de Gherkin (.feature) con el código Java.

runners: Las clases que ejecutan las pruebas de Cucumber.

