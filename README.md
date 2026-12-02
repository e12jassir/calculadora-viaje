# Calculadora de Viaje (`calculadora-viaje`)

Aplicación de consola en Java para estimar tiempo de viaje, combustible necesario, costo del combustible y costo total de un viaje por carretera.

**Asignatura:** Introducción a la Ingeniería de Software — Universidad de Cartagena (Semestre 2026-2)  
**Actividad:** Unidad 4 — Desarrollo colaborativo con Git y GitHub (Ejercicio 13)

---

## Integrantes, Roles y Ramas

| Rol | Integrante | Rama | Funcionalidad |
| :--- | :--- | :--- | :--- |
| **Integrador / Dev 1** | Esteban David Marrugo Jassir | `feature/tiempo-viaje` | Calcular tiempo estimado de viaje |
| **Dev 2** | Cristian Andrés Flórez Arboleda | `feature/combustible-necesario` | Calcular combustible necesario |
| **Dev 3** | Gabriel Antonio Molina Meza | `feature/costo-combustible` | Calcular costo del combustible |
| **Dev 4** | Santiago Orozco | `feature/costo-total-viaje` | Calcular costo total del viaje |

---

## Estructura del Proyecto

```text
calculadora-viaje/
├── README.md
├── .gitignore
└── src/
    ├── Main.java
    ├── CalculadoraViaje.java
    └── CalculadoraViajeCli.java
```

---

## Instrucciones de Ejecución

Compilar desde la raíz del repositorio:

```bash
javac -d out src/*.java
```

Ejecutar la aplicación en consola:

```bash
java -cp out Main
```

---

## Evidencias del Flujo Colaborativo

Ya quedaron integrados los 4 módulos en `main` mediante Pull Request:
- Tiempo de viaje (Esteban) - PR #2
- Combustible necesario (Cristian) - PR #1
- Costo del combustible (Gabriel) - PR #4
- Costo total del viaje (Santiago) - PR #3
