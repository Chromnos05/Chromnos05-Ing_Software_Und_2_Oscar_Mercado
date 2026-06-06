# Taller de Computadores

## Aplicación Java de consola para la gestión de un taller de reparación de computadores

---

## 1. Descripción del proyecto

Aplicación desarrollada en **Java 25** con **Maven** como herramienta de construcción. Implementa un sistema de gestión para un taller de reparación de computadores utilizando **estructuras de datos personalizadas** (lista enlazada, cola FIFO y pila LIFO) construidas manualmente con nodos enlazados, sin usar las colecciones del SDK de Java.

---

## 2. Estructura del proyecto

```
Taller_Computadores/
├── pom.xml
└── src/main/java/com/taller/
    ├── Main.java
    ├── estructuras/
    │   ├── Nodo.java
    │   ├── Lista.java
    │   ├── Cola.java
    │   └── Pila.java
    ├── modelo/
    │   └── EquipoReparacion.java
    └── servicio/
        └── SistemaTaller.java
```

---

## 3. Estructuras de datos personalizadas

### 3.1. Nodo.java

Nodo genéfico con dos atributos:
- `dato` de tipo `Object`: almacena el valor del nodo
- `siguiente` de tipo `Nodo`: referencia al siguiente nodo en la estructura

Proporciona constructor, getters y setters para ambos atributos.

### 3.2. Lista.java

Lista enlazada simple con los siguientes métodos:

| Método | Descripción |
|---|---|
| `agregar(Object)` | Agrega al final |
| `agregarAlInicio(Object)` | Agrega al principio |
| `agregarEnPosicion(int, Object)` | Inserta en una posición específica |
| `eliminarPrimero()` | Elimina el primer elemento |
| `eliminarUltimo()` | Elimina el último elemento |
| `eliminarEnPosicion(int)` | Elimina en una posición específica |
| `buscarDato(int)` | Busca por índice |
| `buscarDato(Object)` | Busca por valor (retorna índice) |
| `contiene(Object)` | Verifica si existe un dato |
| `cuentaElementos()` | Retorna la cantidad de elementos |
| `limpiar()` | Vacía la lista |
| `mostrarAdelante()` | Muestra en orden normal |
| `mostrarAtras()` | Muestra en orden inverso (recursivo) |

### 3.3. Cola.java

Cola FIFO con los siguientes métodos:

| Método | Descripción |
|---|---|
| `encolar(Object)` | Agrega al final |
| `desencolar()` | Retira del frente |
| `peek()` | Consulta el frente sin retirar |
| `tamanio()` | Cantidad de elementos |
| `esVacia()` | Verifica si está vacía |
| `contiene(Object)` | Verifica si existe un dato |
| `limpiar()` | Vacía la cola |
| `mostrar()` | Muestra los elementos |

### 3.4. Pila.java

Pila LIFO con los siguientes métodos:

| Método | Descripción |
|---|---|
| `apilar(Object)` | Agrega a la cima |
| `desapilar()` | Retira de la cima |
| `peek()` | Consulta la cima sin retirar |
| `tamanio()` | Cantidad de elementos |
| `esVacia()` | Verifica si está vacía |
| `contiene(Object)` | Verifica si existe un dato |
| `limpiar()` | Vacía la pila |
| `mostrar()` | Muestra los elementos |
| `buscar(Object)` | Busca un dato y retorna su posición |

---

## 4. Entidad EquipoReparacion

Atributos de la clase:

| Atributo | Tipo | Descripción |
|---|---|---|
| `codigoServicio` | `String` | Identificador único del servicio |
| `nombreCliente` | `String` | Nombre del cliente |
| `descripcionProblema` | `String` | Descripción de la falla |
| `tipoEquipo` | `String` | laptop / desktop / tablet |
| `estado` | `String` | PENDIENTE / PROCESADO / CANCELADO |
| `tecnicoAsignado` | `String` | Técnico responsable |
| `fechaIngreso` | `String` | Fecha y hora de ingreso (automática) |

- `equals()` basado únicamente en `codigoServicio`
- `toString()` con todos los atributos en formato legible
- Estado inicial siempre `PENDIENTE`

---

## 5. Lógica de negocio (SistemaTaller)

Estructuras internas:
- `Lista listaGeneral`: todos los equipos registrados
- `Cola colaPendientes`: equipos pendientes (FIFO)
- `Pila historialProcesados`: equipos procesados (LIFO)

### Operaciones principales:

| Operación | Descripción |
|---|---|
| **Registrar** | Valida código duplicado, agrega a listaGeneral y colaPendientes |
| **Procesar** | Desencola de pendientes, cambia estado a PROCESADO, apila en historial |
| **Deshacer** | Desapila del historial, cambia estado a PENDIENTE, encola en pendientes |
| **Cancelar** | Usa cola auxiliar para reconstruir la cola sin el elemento cancelado |
| **Buscar** | Busca por código en la lista general |
| **Mostrar** | Todos, pendientes, procesados y conteo |

### Cancelación con cola auxiliar:
La cancelación no elimina directamente del centro de la cola. Se desencolan todos los elementos, se reconstruye la cola en una auxiliar omitiendo el cancelado, y luego se restaura. El equipo cancelado permanece en la lista general con estado `CANCELADO`.

---

## 6. Menú de consola

```
========= TALLER DE COMPUTADORES =========
1.  Registrar equipo
2.  Ver todos los equipos registrados
3.  Ver equipos pendientes
4.  Procesar siguiente equipo
5.  Ver historial de equipos procesados
6.  Buscar equipo por código de servicio
7.  Cancelar equipo pendiente
8.  Deshacer último procesamiento
9.  Ver cantidad de equipos
10. Salir
```

Todas las opciones cuentan con manejo de errores mediante `try-catch`.

---

## 7. Estrategia de ramas Git

```
main
 └── develop
      ├── feature/estructuras   → Nodo, Lista, Cola, Pila + pom.xml
      ├── feature/entidad       → EquipoReparacion
      ├── feature/servicio      → SistemaTaller
      └── feature/menu          → Main
```

Cada rama fue mergeada a `develop` con commits descriptivos en español.

---

## 8. Tecnologías utilizadas

- **Java 25** con tipado estático
- **Maven** con `maven-compiler-plugin` 3.13.0
- **Estructuras de datos personalizadas** con nodos enlazados
- **Sin colecciones del SDK** (`ArrayList`, `LinkedList`, `HashMap`, etc.)
- **Sin Stream, lambdas ni programación funcional**
