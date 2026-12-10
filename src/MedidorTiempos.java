import java.util.Locale;

public class MedidorTiempos {

    // TODO 4a: Crear un arreglo ordenado de tamaño indicado donde datos[i] = i * 2 (números pares ordenados).
    public int[] generarArregloOrdenado(int tamanio) {
        int[] datos = new int[tamanio];
        for (int i = 0; i < tamanio; i++) {
            datos[i] = i * 2;
        }
        return datos;
    }

    // TODO 4b: Generar el arreglo, ejecutar lineal, binIter y binRec para objetivo y mostrar 3 líneas con Locale.US.
    public void ejecutarComparativa(
            int tamanio,
            int objetivo,
            BusquedaLineal lineal,
            BusquedaBinariaIterativa binIter,
            BusquedaBinariaRecursiva binRec) {
        int[] datos = generarArregloOrdenado(tamanio);

        System.out.println("Benchmark n=" + tamanio + ", objetivo=" + objetivo);
        imprimirResultado("  Lineal          ", lineal.buscar(datos, objetivo));
        imprimirResultado("  Binaria Iter.   ", binIter.buscar(datos, objetivo));
        imprimirResultado("  Binaria Rec.    ", binRec.buscar(datos, objetivo));
    }

    public static void imprimirResultado(String nombre, ResultadoBusqueda res) {
        System.out.println(
            nombre
                + " | indice=" + res.getIndice()
                + " | comparaciones=" + res.getComparaciones()
                + " | tiempo=" + String.format(Locale.US, "%.4f ms", res.getTiempoMilis())
        );
    }
}
