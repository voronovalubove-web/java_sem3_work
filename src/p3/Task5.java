package p3;

import java.util.Arrays;
import java.util.Scanner;

public class Task5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMenu();
            int choice = getMenuChoice(scanner);

            switch (choice) {
                case 1:
                    performCalculation(scanner);
                    break;
                case 2:
                    showAboutProgram();
                    break;
                case 3:
                    showAboutDeveloper();
                    break;
                case 4:
                    System.out.println("Программа завершена.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Ошибка: выберите пункт от 1 до 4.");
            }
        }
    }

    // --- Методы работы с меню ---

    public static void printMenu() {
        System.out.println("\nГлавное меню");
        System.out.println("1. Выполнить расчёт");
        System.out.println("2. Информация о программе");
        System.out.println("3. Информация о разработчике");
        System.out.println("4. Выход");
        System.out.print("Выберите пункт меню: ");
    }

    public static int getMenuChoice(Scanner scanner) {
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.println("Ошибка: введите число от 1 до 4.");
            System.out.print("Выберите пункт меню: ");
        }
        return scanner.nextInt();
    }

    // --- Основной сценарий расчёта с использованием массива ---

    public static void performCalculation(Scanner scanner) {
        // 1. Ввод параметров в массив
        int[] coefficients = inputCoefficients(scanner);

        // 2. Проверка корректности массива параметров
        if (!isValidCoefficients(coefficients)) {
            System.out.println("Ошибка: некорректные коэффициенты уравнения.");
            return;
        }

        // 3. Вычисление дискриминанта на основе массива
        int discriminant = calculateDiscriminant(coefficients);

        // 4. Вывод исходных данных (из массива) и результата
        printRootsInfo(coefficients, discriminant);
    }

    // --- Метод ввода данных ---

    public static int[] inputCoefficients(Scanner scanner) {
        int[] coeffs = new int[3];
        String[] names = {"a (не равный 0)", "b", "c"};

        for (int i = 0; i < coeffs.length; i++) {
            while (true) {
                coeffs[i] = readInt(scanner, "Введите коэффициент " + names[i] + ": ");
                // Проверка условия для первого элемента массива (коэффициент a)
                if (i == 0 && coeffs[i] == 0) {
                    System.out.println("Ошибка: коэффициент a не может быть равен 0.");
                } else {
                    break;
                }
            }
        }
        return coeffs;
    }

    public static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextInt()) {
                return scanner.nextInt();
            }
            scanner.next();
            System.out.println("Ошибка: введите целое число.");
        }
    }

    // --- Метод проверки данных ---

    public static boolean isValidCoefficients(int[] coeffs) {
        // Проверяем, что массив существует, содержит 3 элемента и a != 0
        return coeffs != null && coeffs.length == 3 && coeffs[0] != 0;
    }

    // --- Метод вычисления ---

    public static int calculateDiscriminant(int[] coeffs) {
        // coeffs[0] = a, coeffs[1] = b, coeffs[2] = c
        return coeffs[1] * coeffs[1] - 4 * coeffs[0] * coeffs[2];
    }

    // --- Метод вывода результатов ---

    public static void printRootsInfo(int[] coeffs, int discriminant) {
        System.out.println("Введённые коэффициенты [a, b, c]: " + Arrays.toString(coeffs));
        System.out.println("Дискриминант = " + discriminant);

        if (discriminant > 0) {
            System.out.println("Уравнение имеет 2 корня");
        } else if (discriminant == 0) {
            System.out.println("Уравнение имеет 1 корень");
        } else {
            System.out.println("Уравнение не имеет действительных корней");
        }
    }

    // --- Справочные методы ---

    public static void showAboutProgram() {
        System.out.println("Программа вычисляет дискриминант квадратного уравнения a*x^2 + b*x + c = 0.");
    }

    public static void showAboutDeveloper() {
        System.out.println("Разработчик: Лежнина Л.Д.");
    }
}