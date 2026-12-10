package p3;

import java.util.Arrays;

public class Task4 {
    public static void main(String[] args) {
        int[][] matrix = {
                {1, 2, 3},
                {4, 5, 6},
                {7, 8, 9},
                {10, 11, 12}
        };

        for (int i = 1; i < matrix.length; i += 2) {
            System.out.println(Arrays.toString(matrix[i]));
        }
    }
}
