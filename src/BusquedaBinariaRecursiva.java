public class BusquedaBinariaRecursiva {

    // TODO 3: Implementar búsqueda binaria recursiva llamando al método auxiliar buscarRecursivo.
    // Mide el tiempo con System.nanoTime() desde buscar() y acumula las comparaciones en contador[0].
    public ResultadoBusqueda buscar(int[] datos, int objetivo) {
        long inicioTiempo = System.nanoTime();
        int[] contador = {0};
        int indice = buscarRecursivo(datos, objetivo, 0, datos.length - 1, contador);
        long tiempoNanos = System.nanoTime() - inicioTiempo;
        return new ResultadoBusqueda(indice, contador[0], tiempoNanos);
    }

    private int buscarRecursivo(int[] datos, int objetivo, int inicio, int fin, int[] contador) {
        if (inicio > fin) {
            return -1;
        }

        contador[0]++;
        int medio = inicio + (fin - inicio) / 2;

        if (datos[medio] == objetivo) {
            return medio;
        }

        if (datos[medio] < objetivo) {
            return buscarRecursivo(datos, objetivo, medio + 1, fin, contador);
        }

        return buscarRecursivo(datos, objetivo, inicio, medio - 1, contador);
    }
}
