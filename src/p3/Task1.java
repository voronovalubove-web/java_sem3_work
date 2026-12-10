package p3;

import java.util.Arrays;

public class Task1 {
    public static void main(String[] args) {
        int[] arr = {1, 3, -5, 8, 9};

        int[] even = new int[(arr.length + 1) / 2];
        int[] odd = new int[arr.length / 2];
        for (int i = 0; i < arr.length; i += 2) {
            even[i / 2] = arr[i];
        }

        for (int i = 1; i < arr.length; i += 2) {
            odd[i / 2] = arr[i];
        }

        Arrays.sort(even);
        Arrays.sort(odd);

        System.out.print("Четные позиции: ");
        for (int i = 0; i < even.length; i++) {
            System.out.print(even[i]);
            if (i < even.length - 1) {
                System.out.print(" ");
            }
        }

        System.out.println();
        System.out.print("Нечетные позиции: ");
        for (int i = 0; i < odd.length; i++) {
            System.out.print(odd[i]);
            if (i < odd.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }
}
