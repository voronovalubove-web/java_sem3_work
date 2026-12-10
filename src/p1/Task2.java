package p1;

import java.util.Scanner;

public class Task2 {
    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите x: ");
        double x = scanner.nextDouble();

        double y = Math.pow(Math.cos(x), 3) - Math.sin(2 * x) + 1 / Math.tan(x);

        System.out.println("y = " + y);

    }
}
