package p4;

import java.util.Objects;


abstract class Equation {
    private String name;

    public Equation(String name) {setName(name);}

    public String getName() {return name;}

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Название уравнения не может быть пустым.");
        }
        this.name = name;
    }

    // Общий полиморфный метод
    public abstract String solveInfo();

    @Override
    public String toString() {return "Equation{name='" + name + "'}";    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Equation equation = (Equation) o;
        return Objects.equals(name, equation.name);
    }

    @Override
    public int hashCode() {return Objects.hash(name);    }
}

// Производный класс 1: линейное уравнение b*x + c = 0
class LinearEquation extends Equation {
    private int b;
    private int c;

    public LinearEquation(String name, int b, int c) {
        super(name);
        setB(b);
        this.c = c;
    }

    public int getB() {return b;}

    public void setB(int b) {
        if (b == 0) {
            throw new IllegalArgumentException("Коэффициент b в линейном уравнении не может быть равен 0.");
        }
        this.b = b;
    }

    public int getC() {return c;}

    public void setC(int c) {this.c = c;}

    @Override
    public String solveInfo() {
        double x = -(double) c / b;
        return getName() + " (" + b + "x + " + c + " = 0): 1 корень, x = " + x;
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
    public int hashCode() {return Objects.hash(super.hashCode(), b, c);}
}

// Производный класс 2: квадратное уравнение a*x^2 + b*x + c = 0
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

    public int getA() {return a;}

    public void setA(int a) {
        if (a == 0) {
            throw new IllegalArgumentException("Коэффициент a в квадратном уравнении не может быть равен 0.");
        }
        this.a = a;
    }

    public int getB() {return b;}

    public void setB(int b) {this.b = b;}

    public int getC() {return c;}

    public void setC(int c) {this.c = c;}

    public int calculateDiscriminant() {return b * b - 4 * a * c;}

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
    public int hashCode() {return Objects.hash(super.hashCode(), a, b, c);}
}

public class Task3 {
    public static void main(String[] args) {
        // Пункт 7: переменная родительского типа
        Equation singleEq = new QuadraticEquation("Квадратное 1", 1, -5, 6);
        System.out.println("Переменная родительского типа: " + singleEq.solveInfo());

        // Пункт 7: массив родительского типа с объектами наследников
        Equation[] equations = {
                singleEq,
                new LinearEquation("Линейное 1", 2, -6),
                new QuadraticEquation("Квадратное 2", 1, 2, 1),
                new QuadraticEquation("Квадратное 3", 1, 1, 5)
        };

        // Пункт 8: обработка массива одним циклом (полиморфизм)
        System.out.println("\n--- Полиморфная обработка массива ---");
        for (Equation eq : equations) {
            System.out.println(eq.solveInfo());
        }

        // Пункт 9: демонстрация toString()
        System.out.println("\n--- Демонстрация toString() ---");
        for (Equation eq : equations) {
            System.out.println(eq);
        }

        // Пункт 9: демонстрация equals() и hashCode()
        System.out.println("\n--- Демонстрация equals() и hashCode() ---");
        Equation copyEq = new QuadraticEquation("Квадратное 1", 1, -5, 6);
        Equation otherEq = new LinearEquation("Линейное 1", 2, -6);

        System.out.println("singleEq.equals(copyEq): " + singleEq.equals(copyEq));
        System.out.println("singleEq.hashCode() == copyEq.hashCode(): " + (singleEq.hashCode() == copyEq.hashCode()));
        System.out.println("singleEq.equals(otherEq): " + singleEq.equals(otherEq));
    }
}