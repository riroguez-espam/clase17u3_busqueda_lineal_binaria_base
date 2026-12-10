public class ResultadoBusqueda {
    private final int indice;
    private final int comparaciones;
    private final long tiempoNanos;

    public ResultadoBusqueda(int indice, int comparaciones, long tiempoNanos) {
        this.indice = indice;
        this.comparaciones = comparaciones;
        this.tiempoNanos = tiempoNanos;
    }

    public int getIndice() {
        return indice;
    }

    public int getComparaciones() {
        return comparaciones;
    }

    public long getTiempoNanos() {
        return tiempoNanos;
    }

    public double getTiempoMilis() {
        return tiempoNanos / 1_000_000.0;
    }
}
