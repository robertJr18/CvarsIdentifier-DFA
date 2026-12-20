# C Variables Identifier - DFA

Implementación en **Java** de un **Autómata Finito Determinista (AFD)** que decide si una cadena es un **identificador válido de variable en C**:

- comienza con una letra o guion bajo (`_`),
- continúa con letras, dígitos o `_`,
- y **no** es una palabra reservada del lenguaje.

El proyecto muestra cómo una tabla de transición resuelve una tarea típica del **análisis léxico**: reconocer identificadores.

---

## Definición formal del AFD

El autómata se define como la quíntupla **M = (Q, Σ, δ, q₀, F)**:

| Componente | Valor |
|---|---|
| **Q** (estados) | `{ Q_ini, Q_valido, Q_error }` |
| **Σ** (alfabeto) | Tres clases de símbolo (ver abajo) |
| **q₀** (estado inicial) | `Q_ini` |
| **F** (estados de aceptación) | `{ Q_valido }` |
| **δ** (función de transición) | Ver la tabla de transición |

### Alfabeto: clases de símbolo

Cada carácter de entrada se clasifica en una de tres columnas (método `ClasificaSimbolo`):

| Columna | Clase | Caracteres |
|:---:|---|---|
| 0 | **letra** | Letras (`Character.isLetter`) y `_` |
| 1 | **dígito** | Dígitos (`Character.isDigit`) |
| 2 | **otro** | Cualquier otro carácter (espacios, `-`, `$`, `.`, etc.) |

### Tabla de transición

| Estado \ Símbolo | letra / `_` | dígito | otro |
|---|:---:|:---:|:---:|
| → `Q_ini` | `Q_valido` | `Q_error` | `Q_error` |
| \* `Q_valido` | `Q_valido` | `Q_valido` | `Q_error` |
| `Q_error` | `Q_error` | `Q_error` | `Q_error` |

`→` estado inicial · `*` estado de aceptación. `Q_error` es un estado sumidero: cuando el autómata llega a él, la cadena se rechaza sin leer el resto.

### Diagrama del autómata

```mermaid
stateDiagram-v2
    direction LR
    [*] --> Q_ini
    Q_ini --> Q_valido : letra / _
    Q_ini --> Q_error : dígito / otro
    Q_valido --> Q_valido : letra / _ / dígito
    Q_valido --> Q_error : otro
    Q_error --> Q_error : cualquier símbolo
    Q_valido --> [*] : acepta
```

### Filtro de palabras reservadas

Que el AFD acepte una cadena no basta. `EsVariableDeC` también comprueba que la cadena no esté en el conjunto de palabras reservadas de C, que incluye las de C89/C99/C11 (`int`, `while`, `return`, `_Bool`, `_Static_assert`, …):

```
EsVariableDeC(s) = aceptaCadena(s) ∧ s ∉ KEYWORDS
```

La cadena vacía se rechaza.

---

## Estructura del proyecto

```
src/
├── Main.java            # Programa interactivo por consola
└── VarsIdentifier.java  # AFD: estados, matriz de transición y palabras reservadas
```

---

## Cómo compilar y ejecutar

Requisito: JDK 11 o superior (se usa `Set.of`). Probado con JDK 21.

```bash
# Compilar
javac -d out src/*.java

# Ejecutar
java -cp out Main
```

El programa pide cadenas una por una e imprime `VALIDA` o `INVALIDA`. Para salir, presiona **ENTER** en una línea vacía.

---

## Ejemplos

Resultados obtenidos al ejecutar el programa:

| Entrada | Resultado | Motivo |
|---|:---:|---|
| `contador` | VALIDA | Solo letras |
| `_temp` | VALIDA | Empieza con `_` |
| `x1` | VALIDA | Letra seguida de dígito |
| `valor_total2` | VALIDA | Letras, `_` y dígitos |
| `__init` | VALIDA | Varios `_` al inicio |
| `int` | INVALIDA | Palabra reservada |
| `while` | INVALIDA | Palabra reservada |
| `_Bool` | INVALIDA | Palabra reservada (C99) |
| `2abc` | INVALIDA | Empieza con dígito → `Q_error` |
| `mi-variable` | INVALIDA | Contiene `-` → `Q_error` |
| `mi variable` | INVALIDA | Contiene un espacio → `Q_error` |
| `var$` | INVALIDA | Contiene `$` → `Q_error` |

Salida real de la consola con esas entradas, pasadas por la entrada estándar (las entradas no se muestran porque no se escribieron en el teclado):

```
Escribe candidatos a variable C (ENTER para salir):
> VALIDA
> VALIDA
> VALIDA
> VALIDA
> VALIDA
> INVALIDA
> INVALIDA
> INVALIDA
> INVALIDA
> INVALIDA
> INVALIDA
> INVALIDA
>
```

---

## Contexto académico

Proyecto de la asignatura **Compiladores**, **Universidad del Magdalena (UNIMAG)**, período **2025-2**.

**Autor:** Robert González
