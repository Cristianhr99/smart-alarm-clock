# Planificación de Pruebas - Smart Alarm Clock

Este documento recoge los escenarios de prueba previstos para verificar el correcto funcionamiento de los componentes principales del sistema. Aunque la validación inicial se ha realizado mediante simulaciones ejecutadas desde `Main.java`, estas pruebas servirán como base para una futura automatización mediante pruebas unitarias.

## Objetivos de las Pruebas

* Verificar el comportamiento correcto de las alarmas.
* Comprobar el cumplimiento de las reglas de negocio.
* Validar la generación y resolución de retos matemáticos.
* Garantizar la estabilidad de los componentes principales ante situaciones límite.

---

## 1. Gestión de Alarmas

### Caso de Prueba PT-01: Registro de una nueva alarma

**Objetivo:** Confirmar que una alarma válida se almacena correctamente en el sistema.

**Procedimiento:**

1. Crear una instancia de `Alarm`.
2. Añadirla mediante `addAlarm()`.
3. Consultar la lista de alarmas activas.

**Resultado esperado:**

* El número de alarmas activas aumenta en una unidad.

---

### Caso de Prueba PT-02: Inserción de referencia nula

**Objetivo:** Verificar la protección frente a datos inválidos.

**Procedimiento:**

1. Ejecutar `addAlarm(null)`.

**Resultado esperado:**

* El sistema lanza una excepción del tipo `IllegalArgumentException`.

---

## 2. Validación del Modo Vacaciones

### Caso de Prueba PT-03: Bloqueo temporal de alarmas

**Objetivo:** Comprobar que el modo vacaciones impide la activación de alarmas programadas.

**Procedimiento:**

1. Registrar una alarma activa.
2. Activar el modo vacaciones mediante `setVacationMode(true)`.
3. Simular la hora de activación de la alarma.
4. Ejecutar `checkAlarms()`.

**Resultado esperado:**

* No se devuelve ninguna alarma en la lista de alarmas activadas.

---

## 3. Retos Matemáticos

### Caso de Prueba PT-04: Comprobación de respuestas

**Objetivo:** Validar el funcionamiento del sistema de desafíos matemáticos.

**Procedimiento:**

1. Crear una instancia de `MathChallenge`.
2. Obtener la operación generada.
3. Introducir una respuesta correcta.
4. Introducir una respuesta incorrecta.

**Resultado esperado:**

* `verifyAnswer()` devuelve `true` para la solución correcta.
* `verifyAnswer()` devuelve `false` para cualquier valor incorrecto.

---

## Resumen

Los escenarios definidos cubren las funcionalidades principales del sistema: gestión de alarmas, aplicación de reglas de negocio y validación de retos matemáticos. La automatización de estas pruebas permitirá detectar errores de forma temprana y facilitar futuras ampliaciones del proyecto.
