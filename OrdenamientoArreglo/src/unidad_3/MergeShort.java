package unidad_3 ;
import java.util.Random;
public class MergeShort {
    static void mergeSort(int[] arr, int start, int end) {
        if (start >= end) return;
        int mid = (start + end) / 2;
        mergeSort(arr, start, mid);
        mergeSort(arr, mid + 1, end);
        merge(arr, start, mid, end);
    }
    static void merge(int[] arr, int start, int mid, int end) {

        int[] temp = new int[end - start + 1];

        int i = start, j = mid + 1, k = 0;

        while (i <= mid && j <= end) {
            if (arr[i] <= arr[j]) {
                temp[k++] = arr[i++];
            } else {
                temp[k++] = arr[j++];
            }
        }

        while (i <= mid) temp[k++] = arr[i++];
        while (j <= end) temp[k++] = arr[j++];

        for (int t = 0; t < temp.length; t++) {
            arr[start + t] = temp[t];
        }
    }
    public static void main(String[] args) {
        int[] numeros = new int[500000];
        Random random = new Random();
        for (int i = 0; i < numeros.length; i++) {
            numeros[i] = random.nextInt(19999) - 9999;
        }
        mergeSort(numeros, 0, numeros.length - 1);
        System.out.println("Ronaldiño");
        System.out.println("\nPRIMEROS 20 NUMEROS:");
        for (int i = 0; i < 20; i++) {
            System.out.print(numeros[i] + " ");
        }
        System.out.println("\n\nULTIMOS 20 NUMEROS:");
        for (int i = numeros.length - 20; i < numeros.length; i++) {
            System.out.print(numeros[i] + " ");
        }
    }
}
