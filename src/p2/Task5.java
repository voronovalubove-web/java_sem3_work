package p2;

import java.util.Scanner;

public class Task5 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMenu();
            int choice = getMenuChoice(scanner);

            switch (choice) {
                case 1 -> performCalculation(scanner);
                case 2 -> showAboutProgram();
                case 3 -> showAboutDeveloper();
                case 4 -> {
                    System.out.println("Программа завершена.");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Ошибка: выберите пункт от 1 до 4.");
            }
        }
    }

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

    public static void performCalculation(Scanner scanner) {
        int a = readCoefficientA(scanner);
        int b = readInt(scanner, "Введите коэффициент b: ");
        int c = readInt(scanner, "Введите коэффициент c: ");

        int discriminant = calculateDiscriminant(a, b, c);
        printRootsInfo(discriminant);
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

    public static int readCoefficientA(Scanner scanner) {
        while (true) {
            int a = readInt(scanner, "Введите коэффициент a (не равный 0): ");
            if (a != 0) {
                return a;
            }
            System.out.println("Ошибка: коэффициент a не может быть равен 0.");
        }
    }

    public static int calculateDiscriminant(int a, int b, int c) {
        return b * b - 4 * a * c;
    }

    public static void printRootsInfo(int discriminant) {
        System.out.println("Дискриминант = " + discriminant);

        if (discriminant > 0) {
            System.out.println("Уравнение имеет 2 корня");
        } else if (discriminant == 0) {
            System.out.println("Уравнение имеет 1 корень");
        } else {
            System.out.println("Уравнение не имеет действительных корней");
        }
    }

    public static void showAboutProgram() {
        System.out.println("Программа вычисляет дискриминант квадратного уравнения a*x^2 + b*x + c = 0.");
    }

    public static void showAboutDeveloper() {
        System.out.println("Разработчик: Лежнина Л.Д.");
    }
}