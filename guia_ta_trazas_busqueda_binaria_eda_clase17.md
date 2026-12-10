# Guía de Trabajo Autónomo (TA — 1.0h) — Sesión 17 (Unidad 3)

**Asignatura:** Estructuras de Datos y Algoritmos (`CDS-0202`)  
**Docente:** Ing. Luiggi Alexander Jalca Saltos  
**Fecha de Sesión:** Martes `08/12/2026`  
**Tema:** Trazas manuales de Búsqueda Binaria Iterativa y Recursiva

---

## Reglas para hacer una traza paso a paso

Cuando buscas un `objetivo` dentro de un arreglo **ordenado** `datos`:
1. Comienzas con `inicio = 0` y `fin = datos.length - 1`.
2. En cada paso calculas el punto medio: `medio = inicio + (fin - inicio) / 2` (en división entera).
3. Comparas `datos[medio]` con `objetivo`:
   - Si `datos[medio] == objetivo` -> **Encontrado** en el índice `medio`.
   - Si `datos[medio] < objetivo` -> descartas la mitad izquierda y actualizas `inicio = medio + 1`.
   - Si `datos[medio] > objetivo` -> descartas la mitad derecha y actualizas `fin = medio - 1`.
4. Si llegas a `inicio > fin`, el elemento **no existe** y retornas `-1`.

---

## Ejercicio 1 — Búsqueda Binaria Iterativa (caso encontrado)

Tienes el siguiente catálogo ordenado de códigos de productos (`10` elementos):

| Índice | `0` | `1` | `2` | `3` | `4` | `5` | `6` | `7` | `8` | `9` |
| :--- | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: | :---: |
| **Código (`datos`)** | `4` | `9` | `15` | `22` | `31` | `40` | `52` | `68` | `75` | `90` |

**Objetivo a buscar:** `52`

Completa la tabla de trazas hasta encontrar el código:

| Paso | `inicio` | `fin` | `medio` | `datos[medio]` | Decisión (`==`, `<`, `>`) y nuevo rango |
| :---: | :---: | :---: | :---: | :---: | :--- |
| 1 | `0` | `9` | `4` | `31` | `31 < 52`, mover `inicio = 5` |
| 2 | | | | | |
| 3 | | | | | |
| 4 | | | | | |

- **Índice encontrado:** `________` | **Total de comparaciones:** `________`

---

## Ejercicio 2 — Búsqueda Binaria Iterativa (caso no encontrado)

Con el **mismo arreglo** `[4, 9, 15, 22, 31, 40, 52, 68, 75, 90]`, realiza la traza buscando el código **`35`** (que no existe):

| Paso | `inicio` | `fin` | `medio` | `datos[medio]` | Decisión y nuevo rango |
| :---: | :---: | :---: | :---: | :---: | :--- |
| 1 | | | | | |
| 2 | | | | | |
| 3 | | | | | |
| 4 | | | | | |

- **Condición final observada:** `inicio = ____` y `fin = ____` (¿se cumple `inicio > fin`? Sí / No)
- **Valor retornado:** `-1` | **Total de comparaciones:** `________`

---

## Ejercicio 3 — Búsqueda Binaria Recursiva (seguimiento de llamadas)

Considera el arreglo ordenado de `7` precios en dólares: `[10, 20, 30, 40, 50, 60, 70]`.

1. **Caso A — Buscar `20`:** escribe en orden cada llamada recursiva `buscarRecursivo(inicio, fin)` que se abre y qué valor retorna al final:
   - Llamada 1: `buscarRecursivo(0, 6)` -> `medio = ___`, `datos[medio] = ___` -> ...
   - Llamada 2: `buscarRecursivo(___, ___)` -> ...
   - Resultado final: `________`
2. **Caso B — Buscar `65` (ausente):** escribe en orden todas las llamadas recursivas hasta llegar al caso base `inicio > fin`:
   - Llamada 1: `buscarRecursivo(0, 6)` -> ...
   - Llamada 2: ...
   - Llamada 3: ...
   - Caso base (`inicio > fin`): retorna `-1`.

---

## Ejercicio 4 — Preguntas Cortas de Análisis

1. ¿Qué ocurriría si aplicas búsqueda binaria sobre `[50, 10, 40, 20, 30]` buscando `10` sin ordenarlo antes?
2. En un carrito de compras con solo `6` artículos agregados en el orden en que el usuario hizo clic, ¿conviene búsqueda lineal o binaria? ¿Por qué?
3. Si buscas un código dentro de un padrón ordenado de `1 000 000` de estudiantes, ¿cuántas comparaciones como máximo hará la búsqueda binaria frente a la búsqueda lineal?
