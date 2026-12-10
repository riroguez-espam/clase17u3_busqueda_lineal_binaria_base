public class Main {
    public static void main(String[] args) {
        int[] muestra = {10, 20, 30, 40, 50, 60, 70, 80, 90};

        BusquedaLineal lineal = new BusquedaLineal();
        BusquedaBinariaIterativa binIter = new BusquedaBinariaIterativa();
        BusquedaBinariaRecursiva binRec = new BusquedaBinariaRecursiva();
        MedidorTiempos medidor = new MedidorTiempos();

        System.out.println("Prueba corta: buscar 70 en arreglo de 9 elementos");
        MedidorTiempos.imprimirResultado("  Lineal          ", lineal.buscar(muestra, 70));
        MedidorTiempos.imprimirResultado("  Binaria Iter.   ", binIter.buscar(muestra, 70));
        MedidorTiempos.imprimirResultado("  Binaria Rec.    ", binRec.buscar(muestra, 70));

        System.out.println("Prueba corta: buscar 55 (no existe)");
        MedidorTiempos.imprimirResultado("  Lineal          ", lineal.buscar(muestra, 55));
        MedidorTiempos.imprimirResultado("  Binaria Iter.   ", binIter.buscar(muestra, 55));
        MedidorTiempos.imprimirResultado("  Binaria Rec.    ", binRec.buscar(muestra, 55));

        medidor.ejecutarComparativa(200_000, 399_998, lineal, binIter, binRec);
        medidor.ejecutarComparativa(200_000, 399_999, lineal, binIter, binRec);
    }
}
