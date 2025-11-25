package controllers;

public class SortMethods {

    public void sortBubble(int[] numeros) {
        for (int i = 0; i < numeros.length; i++) {
            for (int j = 0; j < numeros.length; j++) {
                if (numeros[i] > numeros[j]) {
                    int temp = numeros[i];
                    numeros[i] = numeros[j];
                    numeros[j + 1] = temp;
                }
            }
        }
    }

    public void sortBubbleOpti(int[] numeros) {
        boolean swapped;
        for (int i = 0; i < numeros.length - 1; i++) {
            swapped = false;
            for (int j = 0; j < numeros.length - 1 - i; j++) {
                if (numeros[j] > numeros[j + 1]) {
                    int temp = numeros[j];
                    numeros[j] = numeros[j + 1];
                    numeros[j + 1] = temp;
                    swapped = true;
                }
            }
            if (!swapped) {
                break;
            }
        }
    }

    public void sortShell(int[] numeros) {
        int n = numeros.length;
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int temp = numeros[i];
                int j;
                for (j = i; j >= gap && numeros[j - gap] > temp; j -= gap) {
                    numeros[j] = numeros[j - gap];
                }
                numeros[j] = temp;
            }
        }
    }

    public void sortMerge(int[] numeros) {
        if (numeros.length < 2) {
            return;
        }
        int mid = numeros.length / 2;
        int[] left = new int[mid];
        int[] right = new int[numeros.length - mid];

        System.arraycopy(numeros, 0, left, 0, mid);
        System.arraycopy(numeros, mid, right, 0, numeros.length - mid);

        sortMerge(left);
        sortMerge(right);

        merge(numeros, left, right);
    }
    
}
