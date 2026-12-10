package p3;

public class Task2 {
    public static void main(String[] args) {
        int[] a = {1, 1, 2, 2, 3, 5, 5};

        int count = 1;
        for (int i = 1; i < a.length; i++) {
            if (a[i] != a[i - 1]) {
                count++;
            }
        }

        System.out.println(count);
    }
}
