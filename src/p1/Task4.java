package p1;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Task4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Программа вычисляет дискриминант квадратного уравнения a*x^2 + b*x + c = 0");

        int a, b, c;

        try {
            System.out.print("Введите коэффициент a:");
            a = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Ошибка: коэффициент a должен быть целым числом");
            return;
        }

        try {
            System.out.print("Введите коэффициент b:");
            b = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Ошибка: коэффициент b должен быть целым числом");
            return;
        }

        try {
            System.out.print("Введите коэффициент c:");
            c = scanner.nextInt();
        } catch (InputMismatchException e) {
            System.out.println("Ошибка: коэффициент c должен быть целым числом");
            return;
        }

        if (a == 0) {
            System.out.println("Ошибка: коэффициент a не может быть равен 0");
            return;
        }

        int discriminant = (b * b) - (4 * a * c);

        System.out.println("Дискриминант = " + discriminant);
    }
}