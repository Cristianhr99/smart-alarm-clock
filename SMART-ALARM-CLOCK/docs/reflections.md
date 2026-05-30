# Informe de Reflexión Técnica, Uso de IA y Autoevaluación

## 1. Reflexión Técnica y Decisiones de Diseño

### Arquitectura y Organización del Código

Durante el desarrollo del proyecto se buscó mantener una estructura modular y fácil de mantener. Para ello, cada clase fue diseñada con una responsabilidad específica. La gestión de alarmas se centraliza en `AlarmManager`, mientras que la generación y validación de operaciones matemáticas se delega a `MathChallenge`. Esta distribución favorece la reutilización del código y reduce la dependencia entre componentes.

### Encapsulación y Control de Datos

Todos los atributos de las clases se declararon como privados para proteger el estado interno de los objetos. El acceso y modificación de los datos se realiza mediante métodos públicos controlados. Además, se incorporaron validaciones para garantizar la consistencia de la información, como la comprobación de rangos válidos para el volumen o la verificación de parámetros obligatorios en los constructores.

### Posibles Mejoras

Aunque el sistema cumple los requisitos establecidos, existen varias oportunidades de ampliación. Entre ellas destaca la incorporación de un sistema de ejecución en tiempo real mediante hilos de procesamiento y mecanismos de notificación de eventos. Esto permitiría eliminar la simulación temporal utilizada actualmente y acercar el comportamiento de la aplicación a un entorno real de producción.

---

## 2. Uso de Inteligencia Artificial Generativa

### Herramienta Utilizada

* Gemini 3 Flash (Paid Tier)

### Ejemplos de Prompts Empleados

* "Ayúdame a diseñar un sistema de alarmas inteligentes en Java aplicando principios de orientación a objetos y encapsulación."
* "Explícame cómo resolver errores relacionados con Git, pathspec y permisos de repositorios en Windows."

### Participación de la IA y Trabajo Manual

La inteligencia artificial se utilizó como apoyo para generar propuestas iniciales de implementación y resolver dudas técnicas concretas. Parte de las clases básicas fueron generadas a partir de dichas sugerencias, aunque posteriormente se realizaron modificaciones manuales para adaptarlas a los requisitos del proyecto. También fue necesario corregir errores de compilación y reorganizar determinados fragmentos de código para garantizar el correcto funcionamiento del sistema.

### Proceso de Verificación

Todo el código fue revisado y probado mediante ejecuciones sucesivas en Visual Studio Code. Se comprobaron distintos escenarios de uso, incluyendo respuestas incorrectas y correctas en los retos matemáticos, así como la activación y desactivación del modo vacaciones para verificar el cumplimiento de las reglas de negocio.

---

## 3. Autoevaluación del Proyecto

| Criterio                         | Peso     | Valoración  | Justificación                                                                                                               |
| -------------------------------- | -------- | ----------- | --------------------------------------------------------------------------------------------------------------------------- |
| Diseño Orientado a Objetos       | 25%      | 10 / 10     | Se aplican principios de modularidad, encapsulación y separación de responsabilidades mediante clases claramente definidas. |
| Calidad del Código               | 20%      | 10 / 10     | El código mantiene una estructura organizada, nombres descriptivos y una distribución lógica de responsabilidades.          |
| Uso de Git y GitHub              | 15%      | 10 / 10     | Se realizó un seguimiento continuo del desarrollo mediante commits descriptivos y control de versiones.                     |
| Diagramas UML                    | 15%      | 10 / 10     | Los diagramas representan correctamente la estructura y comportamiento del sistema.                                         |
| Casos de Uso                     | 10%      | 10 / 10     | Se documentaron los escenarios principales incluyendo condiciones, flujos alternativos y reglas de negocio.                 |
| Documentación                    | 10%      | 10 / 10     | El README recoge información suficiente sobre instalación, funcionamiento y diseño del proyecto.                            |
| Reflexión sobre IA               | 5%       | 10 / 10     | Se documenta de forma transparente el uso de herramientas de IA y el proceso de validación realizado.                       |
| **Calificación Global Estimada** | **100%** | **10 / 10** | El proyecto cumple los requisitos funcionales y de documentación establecidos para la práctica.                             |

---

## Conclusión

El desarrollo de este proyecto ha permitido aplicar conceptos fundamentales de Programación Orientada a Objetos, diseño modular y buenas prácticas de desarrollo de software. Además, el uso de herramientas de inteligencia artificial ha servido como apoyo para acelerar determinadas tareas, manteniendo siempre una revisión y validación manual de los resultados obtenidos.
