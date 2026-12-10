package p2;

import java.util.Scanner;

public class Task1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ведите A: ");
        int a = scanner.nextInt();

        System.out.print("Ведите B: ");
        int b = scanner.nextInt();

        if (a > b) {
            return;
        }

        for (int i = b; i >= a; i--) {
            System.out.print(i + " ");
        }
    }
}