import java.util.concurrent.Callable;

import controllers.SortMethods;
import models.Results;

public class App {
    public static void main(String[] args) throws Exception {
        int[] arrayOriginal = generate(500000);

        int[] array1000 = new int[1000];
        System.arraycopy(arrayOriginal, 0, array1000, 0, 1000);

        int[] array5000 = new int[5000];
        System.arraycopy(arrayOriginal, 0, array5000, 0, 5000);
        
        int[] array10000 = new int[10000];
        System.arraycopy(arrayOriginal, 0, array10000, 0, 10000);
        
        int[] array100000 = new int[100000];
        System.arraycopy(arrayOriginal, 0, array100000, 0, 100000);

        int[] array250000 = new int[250000];
        System.arraycopy(arrayOriginal, 0, array250000, 0, 250000);

    

        int[][] arrays = {array1000, array5000, array10000, array100000};
        SortMethods sorter = new SortMethods();

        for (int[] array : arrays) {
            int size = array.length;
            Callable<Void> funCallable = () -> {
                sorter.sortBubble(array);
                return null;
            };
            Results result = BenchMarcking.medirTiempo(funCallable, size, "BubbleSort");
            System.out.println(result);

        }

        System.out.println();
        for (int[] array : arrays) {
            int size = array.length;
        
            Callable<Void> funCallable = () -> {
                sorter.sortBubbleOpti(array);
                return null;
            };
            Results result = BenchMarcking.medirTiempo(funCallable, size, "BubbleSortOptimized");
            System.out.println(result);
        }

        System.out.println();
        for (int[] array : arrays) {
            int size = array.length;

            Callable<Void> funCallable = () -> {
                sorter.sortShell(array);
                return null;
            };
            Results result = BenchMarcking.medirTiempo(funCallable, size, "MergeSort");
            System.out.println(result);
        }
        
        System.out.println();
        for (int[] array : arrays) {
            int size = array.length;
            Callable<Void> funCallable = () -> {
                sorter.sortMerge(array);
                return null;
            };
            Results result = BenchMarcking.medirTiempo(funCallable, size, "QuickSort");
            System.out.println(result);
        }
    }

    public static void funcion1() {
        for (int i = 0; i < 100000; i++) {
            String s = "Numero: " + i;
            System.out.println(s);
        }
    }

    public static int[] generate(int size) {
        int[] numeros = new int[size];
        for (int i = 0; i < size; i++) {
            numeros[i] = (int) (Math.random() * 10000);
        }
        return numeros;
    }

}