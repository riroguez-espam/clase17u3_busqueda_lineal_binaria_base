public class BusquedaBinariaRecursiva {

    // TODO 3: Implementar búsqueda binaria recursiva llamando al método auxiliar buscarRecursivo.
    // Mide el tiempo con System.nanoTime() desde buscar() y acumula las comparaciones en contador[0].
    public ResultadoBusqueda buscar(int[] datos, int objetivo) {
        return new ResultadoBusqueda(-1, 0, 0L);
    }

    @SuppressWarnings("unused")
    private int buscarRecursivo(int[] datos, int objetivo, int inicio, int fin, int[] contador) {
        return -1;
    }
}
