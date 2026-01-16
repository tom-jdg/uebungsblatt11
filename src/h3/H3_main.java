package h3;

import java.util.Arrays;

public class H3_main {

    public static void main(String[] args) {
        int[] arr = {12, 5, 8, 3, 1, 9, 2};
        int[] sorted = mergeSort(arr);
        System.out.println(Arrays.toString(sorted));
    }

    public static int[] mergeSort(int[] liste) {
        if (liste.length <= 1) {
            return liste;
        }

        int mid = liste.length / 2;
        int[] linkeListe = Arrays.copyOfRange(liste, 0, mid);
        int[] rechteListe = Arrays.copyOfRange(liste, mid, liste.length);

        linkeListe = mergeSort(linkeListe);
        rechteListe = mergeSort(rechteListe);

        return merge(linkeListe, rechteListe);
    }

    public static int[] merge(int[] linkeListe, int[] rechteListe) {
        int[] result = new int[linkeListe.length + rechteListe.length];
        int i = 0, j = 0, k = 0;

        while (i < linkeListe.length && j < rechteListe.length) {
            if (linkeListe[i] <= rechteListe[j]) {
                result[k++] = linkeListe[i++];
            } else {
                result[k++] = rechteListe[j++];
            }
        }

        while (i < linkeListe.length) {
            result[k++] = linkeListe[i++];
        }

        while (j < rechteListe.length) {
            result[k++] = rechteListe[j++];
        }

        return result;
    }
}