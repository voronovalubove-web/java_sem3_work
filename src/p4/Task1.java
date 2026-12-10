package p4;

import java.util.Locale;

public class Task1 {

    public record Vector2D(double x1, double y1, double x2, double y2) {

        public double dx() {
            return x2 - x1;
        }
        public double dy() {
            return y2 - y1;
        }

        public Vector2D add(Vector2D other) {
            double sumDx = dx() + other.dx();
            double sumDy = dy() + other.dy();
            return new Vector2D(x1, y1, x1 + sumDx, y1 + sumDy);
        }

        public double dotProduct(Vector2D other) {
            return dx() * other.dx() + dy() * other.dy();
        }

        public Vector2D multiply(double scalar) {
            return new Vector2D(x1, y1, x1 + dx() * scalar, y1 + dy() * scalar);
        }

        public double length() {
            return Math.sqrt(dx() * dx() + dy() * dy());
        }

        @Override
        public String toString() {
            return "(" + x1 + ", " + y1 + ") -> (" + x2 + ", " + y2 + ")";
        }
    }

    public static void main(String[] args) {
        Vector2D a = new Vector2D(1, 2, 4, 6);
        Vector2D b = new Vector2D(5, 1, 7, 4);
        Vector2D c = new Vector2D(0, 0, 3, 4);

        System.out.println("Вектор a: " + a);
        System.out.println("Вектор b: " + b);
        System.out.println("Вектор c: " + c);
        System.out.println();

        System.out.println("Составляющие a: dx = " + a.dx() + ", dy = " + a.dy());
        System.out.println("Составляющие b: dx = " + b.dx() + ", dy = " + b.dy());
        System.out.println();

        Vector2D sum = a.add(b);
        System.out.println("a + b = " + sum);
        System.out.println("Ожидаемый результат: (1, 2) -> (6, 9)");
        System.out.println();

        System.out.println("Скалярное произведение a * b = " + a.dotProduct(b));
        System.out.println("Скалярное произведение a * c = " + a.dotProduct(c));
        System.out.println();

        System.out.println("a * 2 = " + a.multiply(2));
        System.out.println("b * 0.5 = " + b.multiply(0.5));
        System.out.println();

        System.out.printf(Locale.ROOT, "Длина a = %.2f%n", a.length());
        System.out.printf(Locale.ROOT, "Длина b = %.2f%n", b.length());
        System.out.printf(Locale.ROOT, "Длина c = %.2f%n", c.length());
    }
}
