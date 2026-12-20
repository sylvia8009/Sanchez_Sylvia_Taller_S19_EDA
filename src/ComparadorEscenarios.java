public class ComparadorEscenarios {

    // TODO 3: Ejecutar bubble.ordenar(datos) e insertion.ordenar(datos) e imprimir en dos lineas
    // nombre, resultado, comparaciones y movimientos de cada algoritmo.
    public void comparar(String nombreEscenario, int[] datos, BubbleSortOptimizado bubble, InsertionSort insertion) {
        MetricasOrdenamiento resBubble = bubble.ordenar(datos);
        MetricasOrdenamiento resInsertion = insertion.ordenar(datos);

        System.out.println("Escenario " + nombreEscenario + ": " + resBubble.resumenDatos());
        System.out.println("  Bubble Opt. | comp=" + resBubble.getComparaciones() + ", intercambios=" + resBubble.getMovimientos());
        System.out.println("  Insertion   | comp=" + resInsertion.getComparaciones() + ", desplazamientos=" + resInsertion.getMovimientos());
    }
}
