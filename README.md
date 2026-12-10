# Taller Sesión 17 (Unidad 3) — Búsqueda Lineal `O(n)` vs Búsqueda Binaria `O(log n)`

**Institución:** ESPAM MFL • Carrera de Desarrollo de Software  
**Asignatura:** Estructuras de Datos y Algoritmos (`CDS-0202`)  
**Docente:** Ing. Luiggi Alexander Jalca Saltos  
**Fecha de Sesión:** Martes `08/12/2026`

---

## 1. Contenido del Repositorio

- `guia_ta_trazas_busqueda_binaria_eda_clase17.md`: **Guía de Trabajo Autónomo (TA)** con ejercicios de trazas manuales iterativas y recursivas para completar e incluir en tu informe PDF.
- `src/ResultadoBusqueda.java`: clase lista que almacena `indice`, `comparaciones` y `tiempoNanos`.
- `src/BusquedaLineal.java`: **`TODO 1`** — búsqueda secuencial `O(n)`.
- `src/BusquedaBinariaIterativa.java`: **`TODO 2`** — búsqueda binaria con bucle `while` `O(log n)`.
- `src/BusquedaBinariaRecursiva.java`: **`TODO 3`** — búsqueda binaria con método auxiliar recursivo `O(log n)`.
- `src/MedidorTiempos.java`: **`TODO 4`** — generador de arreglo ordenado grande y comparativa de tiempos con `System.nanoTime()`.
- `src/Main.java`: programa principal listo para probar los escenarios cortos y el benchmark de `200 000` elementos.

---

## 2. Compilar y Ejecutar en Consola (JDK 17)

El proyecto ya compila y ejecuta desde el primer momento:

```bash
javac -d out src/*.java
java -cp out Main
```

---

## 3. Detalle de los 4 `TODO` a Resolver

1. **`TODO 1` (`BusquedaLineal.java`):** recorre `datos` desde el índice `0`, suma `comparaciones` en cada elemento evaluado, mide con `System.nanoTime()` y retorna `ResultadoBusqueda`.
2. **`TODO 2` (`BusquedaBinariaIterativa.java`):** inicializa `inicio = 0`, `fin = datos.length - 1`, usa `while (inicio <= fin)` con `medio = inicio + (fin - inicio) / 2`, cuenta comparaciones y mide tiempo.
3. **`TODO 3` (`BusquedaBinariaRecursiva.java`):** implementa `buscar()` midiendo tiempo y llama al auxiliar `buscarRecursivo(datos, objetivo, inicio, fin, contador)` con caso base `if (inicio > fin) return -1;`.
4. **`TODO 4` (`MedidorTiempos.java`):** en `generarArregloOrdenado(tamanio)` llena `datos[i] = i * 2` y en `ejecutarComparativa(...)` ejecuta los 3 buscadores mostrando índice, comparaciones y tiempo en milisegundos (`Locale.US`).

### Salida esperada de referencia al completar todo

```text
Prueba corta: buscar 70 en arreglo de 9 elementos
  Lineal           | indice=6 | comparaciones=7 | tiempo=0.xxxx ms
  Binaria Iter.    | indice=6 | comparaciones=2 | tiempo=0.xxxx ms
  Binaria Rec.     | indice=6 | comparaciones=2 | tiempo=0.xxxx ms
Prueba corta: buscar 55 (no existe)
  Lineal           | indice=-1 | comparaciones=9 | tiempo=0.xxxx ms
  Binaria Iter.    | indice=-1 | comparaciones=3 | tiempo=0.xxxx ms
  Binaria Rec.     | indice=-1 | comparaciones=3 | tiempo=0.xxxx ms
Benchmark n=200000, objetivo=399998
  Lineal           | indice=199999 | comparaciones=200000 | tiempo=... ms
  Binaria Iter.    | indice=199999 | comparaciones=18 | tiempo=... ms
  Binaria Rec.     | indice=199999 | comparaciones=18 | tiempo=... ms
Benchmark n=200000, objetivo=399999
  Lineal           | indice=-1 | comparaciones=200000 | tiempo=... ms
  Binaria Iter.    | indice=-1 | comparaciones=18 | tiempo=... ms
  Binaria Rec.     | indice=-1 | comparaciones=18 | tiempo=... ms
```

---

## 4. Flujo Obligatorio de Trabajo en GitHub Público

1. Haz **Fork** o crea tu **repositorio público propio** en GitHub a partir de este repositorio base.
2. Crea un **Issue** por cada `TODO` (`TODO 1`..`TODO 4`).
3. Por cada Issue crea una **rama** desde `main` (ejemplo: `git checkout -b feat/todo1-busqueda-lineal`).
4. Implementa el `TODO`, verifica que compila y corre limpio (`javac -d out src/*.java && java -cp out Main`), haz `commit` y `push`.
5. Abre un **Pull Request** hacia `main` cerrando el Issue correspondiente y fusiónalo.
6. En Moodle entrega tu **informe PDF** (incluyendo las trazas resueltas de `guia_ta_trazas_busqueda_binaria_eda_clase17.md` y capturas de consola) junto con el **enlace público a tu repositorio en GitHub**.
