package p5;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

abstract class Equation implements Comparable<Equation> {
    private String name;

    public Equation(String name) {
        setName(name);
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название уравнения не может быть пустым.");
        }
        this.name = name;
    }

    // Общий полиморфный метод
    public abstract String solveInfo();

    // Числовой критерий для осмысленной сортировки через Comparable:
    // для линейного уравнения — значение корня x, для квадратного — дискриминант D.
    public abstract double sortMetric();

    @Override
    public int compareTo(Equation other) {
        Objects.requireNonNull(other, "Объект для сравнения не может быть null.");
        int byMetric = Double.compare(this.sortMetric(), other.sortMetric());
        if (byMetric != 0) {
            return byMetric;
        }
        return this.name.compareTo(other.name);
    }

    @Override
    public String toString() {
        return "Equation{name='" + name + "'}";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Equation equation = (Equation) o;
        return Objects.equals(name, equation.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}

// Линейное уравнение b*x + c = 0
class LinearEquation extends Equation {
    private int b;
    private int c;

    public LinearEquation(String name, int b, int c) {
        super(name);
        setB(b);
        this.c = c;
    }

    public int getB() {
        return b;
    }

    public void setB(int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Коэффициент b в линейном уравнении не может быть равен 0.");
        }
        this.b = b;
    }

    public int getC() {
        return c;
    }

    public void setC(int c) {
        this.c = c;
    }

    public double findRoot() {
        return -(double) c / b;
    }

    @Override
    public double sortMetric() {
        return findRoot();
    }

    @Override
    public String solveInfo() {
        return getName() + " (" + b + "x + " + c + " = 0): 1 корень, x = " + findRoot();
    }

    @Override
    public String toString() {
        return "LinearEquation{name='" + getName() + "', b=" + b + ", c=" + c + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        LinearEquation that = (LinearEquation) o;
        return b == that.b && c == that.c;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), b, c);
    }
}

// Квадратное уравнение a*x^2 + b*x + c = 0
class QuadraticEquation extends Equation {
    private int a;
    private int b;
    private int c;

    public QuadraticEquation(String name, int a, int b, int c) {
        super(name);
        setA(a);
        this.b = b;
        this.c = c;
    }

    public int getA() {
        return a;
    }

    public void setA(int a) {
        if (a == 0) {
            throw new IllegalArgumentException("Коэффициент a в квадратном уравнении не может быть равен 0.");
        }
        this.a = a;
    }

    public int getB() {
        return b;
    }

    public void setB(int b) {
        this.b = b;
    }

    public int getC() {
        return c;
    }

    public void setC(int c) {
        this.c = c;
    }

    public int calculateDiscriminant() {
        return b * b - 4 * a * c;
    }

    @Override
    public double sortMetric() {
        return calculateDiscriminant();
    }

    @Override
    public String solveInfo() {
        int d = calculateDiscriminant();
        String rootsText;
        if (d > 0) {
            rootsText = "2 действительных корня";
        } else if (d == 0) {
            rootsText = "1 действительный корень";
        } else {
            rootsText = "нет действительных корней";
        }
        return getName() + " (" + a + "x^2 + " + b + "x + " + c + " = 0): D = " + d + " (" + rootsText + ")";
    }

    @Override
    public String toString() {
        return "QuadraticEquation{name='" + getName() + "', a=" + a + ", b=" + b + ", c=" + c + "}";
    }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        QuadraticEquation that = (QuadraticEquation) o;
        return a == that.a && b == that.b && c == that.c;
    }

    @Override
    public int hashCode() {
        return Objects.hash(super.hashCode(), a, b, c);
    }
}

public class Task1 {
    public static void main(String[] args) {
        // 1. Ссылка абстрактного базового класса на объект наследника
        Equation singleEq = new QuadraticEquation("Квадратное 1", 4, -5, 6);
        System.out.println("Через ссылку Equation: " + singleEq.solveInfo());

        // 2. Список общего типа Equation (вместо массива можно использовать Equation[])
        List<Equation> equations = new ArrayList<>();
        equations.add(singleEq);                                        // D = 1
        equations.add(new LinearEquation("Линейное 1", 2, -6));         // x = 3.0
        equations.add(new QuadraticEquation("Квадратное 2", 1, 2, 1));  // D = 0
        equations.add(new QuadraticEquation("Квадратное 3", 1, 1, 5));  // D = -19
        equations.add(new LinearEquation("Линейное 2", 4, 8));          // x = -2.0

        System.out.println("\n--- До сортировки (полиморфный обход) ---");
        for (Equation eq : equations) {
            System.out.println(eq.solveInfo() + " | metric = " + eq.sortMetric());
        }

        // 3. Сортировка стандартными средствами Java благодаря Comparable<Equation>
        Collections.sort(equations);

        System.out.println("\n--- После Collections.sort() по sortMetric() ---");
        for (Equation eq : equations) {
            System.out.println(eq + " -> metric = " + eq.sortMetric());
        }
    }
}