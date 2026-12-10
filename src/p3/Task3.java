package p3;

import java.util.Arrays;

public class Task3 {
    public static void main(String[] args) {
        int[] a = {1, 5, 3, 8};
        int[] b = {4, 2, 7, 6};

        int[] c = maxArrays(a, b);

        System.out.println(Arrays.toString(c));
    }

    public static int[] maxArrays(int[] a, int[] b) {
        int[] c = new int[a.length];
        for (int k = 0; k < a.length; k++) {
            c[k] = Math.max(a[k], b[k]);
        }
        return c;
    }
}
