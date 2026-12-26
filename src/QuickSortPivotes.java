import java.util.Arrays;

public class QuickSortPivotes {
    private final ParticionadorLomuto particionador;

    public QuickSortPivotes(ParticionadorLomuto particionador) {
        this.particionador = particionador;
    }

    // TODO 2: Implementar QuickSort con pivote final y con pivote central.
    // - En ambos metodos: copiar el arreglo original, reiniciar el particionador,
    // ordenar recursivamente y retornar las metricas.
    // - Para pivote central: calcular el indice medio e intercambiarlo con der.

    public MetricasQuickSort ordenarPivoteFinal(int[] original) {
        int[] copia = Arrays.copyOf(original, original.length);
        particionador.reiniciar();

        ordenarFinal(copia, 0, copia.length - 1);

        return new MetricasQuickSort(
                copia,
                particionador.getComparaciones(),
                particionador.getIntercambios());
    }

    public MetricasQuickSort ordenarPivoteCentral(int[] original) {
        int[] copia = Arrays.copyOf(original, original.length);
        particionador.reiniciar();

        ordenarCentral(copia, 0, copia.length - 1);

        return new MetricasQuickSort(
                copia,
                particionador.getComparaciones(),
                particionador.getIntercambios());
    }

    private void ordenarFinal(int[] arr, int izq, int der) {
        if (izq < der) {
            int pivote = particionador.particionar(arr, izq, der);

            ordenarFinal(arr, izq, pivote - 1);
            ordenarFinal(arr, pivote + 1, der);
        }
    }

    private void ordenarCentral(int[] arr, int izq, int der) {
        if (izq < der) {
            int medio = izq + (der - izq) / 2;

            particionador.intercambiar(arr, medio, der);

            int pivote = particionador.particionar(arr, izq, der);

            ordenarCentral(arr, izq, pivote - 1);
            ordenarCentral(arr, pivote + 1, der);
        }
    }
}
