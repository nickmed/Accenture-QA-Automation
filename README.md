## Respuestas a las preguntas de la prueba

**a. ¿Cuáles fueron los principales desafíos que enfrentaste al implementar las funcionalidades?**
El principal desafío técnico estuvo en la sincronización de elementos web y la compatibilidad del entorno. Al inicio tuve un problema de incompatibilidad con la versión de ChromeDriver, el cual solucioné actualizando las dependencias de Serenity y sincronizando Gradle. Otro reto interesante fue la automatización del carrito de compras: el badge (contador numérico) no existía en el DOM hasta que se agregaba un producto, lo que me generaba timeouts con las esperas (WaitUntil) estándar. Lo resolví ajustando los localizadores (Targets) a IDs específicos y manejando la interacción para asegurar que el DOM se actualizara antes de la aserción.

**b. ¿Qué técnicas de pruebas se usaron y qué enfoque se le dio a la automatización?**
Utilicé un enfoque BDD (Behavior-Driven Development) para asegurar que las pruebas estuvieran alineadas con el comportamiento esperado por el negocio, escribiendo primero los escenarios en Gherkin. Apliqué técnicas de diseño de pruebas como partición de equivalencia y análisis de valores límite para definir los flujos positivos (usuario estándar) y negativos (usuario bloqueado / locked_out_user). A nivel de arquitectura, el enfoque fue 100% Screenplay, separando las responsabilidades de UI, Tareas (Tasks) y Preguntas (Questions) para garantizar la escalabilidad y evitar código espagueti.

**c. ¿Cómo validaste la experiencia del usuario durante la ejecución de los flujos automatizados?**
No me limité a validar que el código no fallara (status 200 o que los clics funcionaran), sino que enfoqué las aserciones (Questions) en lo que el usuario realmente ve y experimenta en la interfaz. Por ejemplo, en el escenario negativo, validé que el mensaje de error exacto ("Epic sadface: Sorry, this user has been locked out.") apareciera visiblemente en pantalla. En el login exitoso, validé el cambio del título a "Products", y en el carrito, validé que el indicador visual se actualizara a "1", garantizando que la UI responde correctamente a las interacciones.

**d. ¿Qué fue lo que más te llamó la atención o te pareció interesante al realizar esta prueba?**
Lo que más disfruté fue la implementación pura del patrón Screenplay integrado con Serenity BDD. Acostumbrado a ver implementaciones tradicionales de Page Object Model (POM), me parece fascinante cómo Screenplay hace que el código se lea casi como lenguaje natural (ej. "El actor intenta HacerLogin", "El actor debe ver que el contador es 1"). Además, la capacidad de Serenity para generar "Living Documentation" (reportes vivos) me parece la característica más relevante, ya que traduce el esfuerzo técnico en reportes visuales que cualquier Product Owner o cliente puede entender fácilmente.


