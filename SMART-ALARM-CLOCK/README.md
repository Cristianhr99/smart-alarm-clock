# ⏰ Smart Alarm Clock

## 📖 Descripción

Smart Alarm Clock es una aplicación desarrollada en Java que simula un sistema de alarmas inteligentes mediante consola. Su objetivo es mejorar la experiencia de despertar incorporando mecanismos que evitan la desactivación automática de alarmas, permiten gestionar períodos de descanso mediante un modo vacaciones y recopilan estadísticas de uso para analizar el comportamiento del usuario.

El proyecto está construido siguiendo principios de programación orientada a objetos, encapsulación y separación de responsabilidades, priorizando la claridad del diseño y la mantenibilidad del código.

---

## ✨ Características Principales

- Configuración y gestión de múltiples alarmas.
- Perfiles de sonido personalizables.
- Retos matemáticos para desactivar alarmas importantes.
- Modo vacaciones para suspender temporalmente las alarmas.
- Registro de estadísticas de uso.
- Arquitectura modular basada en principios SOLID.
- Simulación completa mediante consola.

---

## 🛠️ Tecnologías Utilizadas

| Tecnología | Uso |
|------------|-----|
| Java SE 17 | Desarrollo de la aplicación |
| Visual Studio Code | Entorno de desarrollo |
| Git y GitHub | Control de versiones |
| Mermaid | Diagramas UML y documentación |

---

## 🚀 Instalación y Ejecución

1. Clone el repositorio o descargue el proyecto.
2. Abra la carpeta raíz en Visual Studio Code.
3. Verifique que Java JDK 17 esté correctamente configurado.
4. Abra `src/Main.java`.
5. Ejecute la aplicación utilizando la opción **Run Java**.

---

## 📁 Estructura del Proyecto

```text
smart-alarm-clock/
├── src/
│   ├── model/
│   │   ├── Alarm.java
│   │   ├── AlarmManager.java
│   │   ├── MathChallenge.java
│   │   ├── SoundProfile.java
│   │   └── SleepStatistics.java
│   └── Main.java
├── docs/
├── tests/
└── README.md
```

---

# 🏗️ Diseño del Sistema

## Alarm
Representa una alarma individual del sistema.

## SoundProfile
Gestiona las propiedades relacionadas con el sonido.

## MathChallenge
Gestiona los desafíos matemáticos utilizados para desactivar alarmas críticas.

## SleepStatistics
Registra información estadística sobre el uso del sistema.

## AlarmManager
Actúa como controlador principal del sistema.

---

# 🔒 Principios de Diseño Aplicados

- Encapsulación mediante atributos privados.
- Principio de Responsabilidad Única (SRP).
- Alta cohesión y bajo acoplamiento.
- Arquitectura modular y extensible.

---

# 📊 Diagrama de Clases UML

```mermaid
classDiagram
    Main ..> AlarmManager
    AlarmManager "1" *--> "*" Alarm
    AlarmManager "1" *--> "1" SleepStatistics
    Alarm --> SoundProfile
    Alarm --> MathChallenge
```

---

# 👤 Diagrama de Casos de Uso

```mermaid
graph TD
Usuario((Usuario))
CU1[Configurar Alarma]
CU2[Activar Modo Vacaciones]
CU3[Desactivar Alarma]
CU4[Resolver Reto Matemático]
CU5[Consultar Estadísticas]

Usuario --> CU1
Usuario --> CU2
Usuario --> CU3
Usuario --> CU5
CU3 -.->|extend| CU4
```

---

# 📋 Caso de Uso Destacado

## CU-04: Resolver Reto Matemático

### Objetivo
Garantizar que el usuario se encuentre despierto antes de desactivar una alarma importante.

### Flujo Principal
1. Se activa una alarma crítica.
2. Se genera una operación matemática.
3. El usuario responde.
4. El sistema valida la respuesta.
5. La alarma se desactiva si la respuesta es correcta.

---

# 🧠 Decisiones de Diseño

- Posible soporte futuro para repetición semanal mediante `Set<DayOfWeek>`.
- Identificadores únicos para evitar alarmas duplicadas.
- Procesamiento secuencial de alarmas simultáneas.
- Desacoplamiento de sonido mediante `SoundProfile`.
- Soporte para Snooze mediante desplazamiento temporal.

---

# ✅ Conclusión

Smart Alarm Clock aplica conceptos de Programación Orientada a Objetos y diseño modular para ofrecer una solución de alarmas inteligente, mantenible y fácilmente ampliable.
