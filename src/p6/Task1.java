package p6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

enum AnalysisMode {
    ROOTS_AND_DISCRIMINANT("Анализ корней и дискриминанта"),
    SORT_BY_METRIC("Сортировка по ключевому показателю"),
    SOLUTION_REPORT("Формирование отчёта по решению");

    private final String description;

    AnalysisMode(String description) { this.description = description; }
    public String getDescription() { return description; }
}

record EquationSpec(String label, double primaryValue, AnalysisMode preferredMode)
        implements Comparable<EquationSpec> {

    EquationSpec {
        if (label == null || label.trim().isEmpty()) throw new IllegalArgumentException("Метка спецификации не может быть пустой.");
        Objects.requireNonNull(preferredMode, "Режим анализа не может быть null.");
    }

    public EquationSpec withPreferredMode(AnalysisMode newMode) { return new EquationSpec(this.label, this.primaryValue, newMode); }

    @Override
    public int compareTo(EquationSpec other) {
        Objects.requireNonNull(other, "Объект для сравнения не может быть null.");
        int byValue = Double.compare(this.primaryValue, other.primaryValue);
        return byValue != 0 ? byValue : this.label.compareTo(other.label);
    }
}

abstract class Equation implements Comparable<Equation> {
    private String name;

    public Equation(String name) { setName(name); }
    public String getName() { return name; }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) throw new IllegalArgumentException("Название уравнения не может быть пустым.");
        this.name = name;
    }

    public abstract String solveInfo();
    public abstract double sortMetric();
    public EquationSpec toSpec(AnalysisMode mode) { return new EquationSpec(getName(), sortMetric(), mode); }

    @Override
    public int compareTo(Equation other) {
        Objects.requireNonNull(other, "Объект для сравнения не может быть null.");
        int byMetric = Double.compare(this.sortMetric(), other.sortMetric());
        return byMetric != 0 ? byMetric : this.name.compareTo(other.name);
    }

    @Override
    public String toString() { return "Equation{name='" + name + "'}"; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return Objects.equals(name, ((Equation) o).name);
    }

    @Override
    public int hashCode() { return Objects.hash(name); }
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

    public int getB() { return b; }

    public void setB(int b) {
        if (b == 0) throw new IllegalArgumentException("Коэффициент b в линейном уравнении не может быть равен 0.");
        this.b = b;
    }

    public int getC() { return c; }
    public void setC(int c) { this.c = c; }
    public double findRoot() { return -(double) c / b; }

    @Override
    public double sortMetric() { return findRoot(); }

    @Override
    public String solveInfo() { return getName() + " (" + b + "x + " + c + " = 0): 1 корень, x = " + findRoot(); }

    @Override
    public String toString() { return "LinearEquation{name='" + getName() + "', b=" + b + ", c=" + c + "}"; }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        LinearEquation that = (LinearEquation) o;
        return b == that.b && c == that.c;
    }

    @Override
    public int hashCode() { return Objects.hash(super.hashCode(), b, c); }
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

    public int getA() { return a; }

    public void setA(int a) {
        if (a == 0) throw new IllegalArgumentException("Коэффициент a в квадратном уравнении не может быть равен 0.");
        this.a = a;
    }

    public int getB() { return b; }
    public void setB(int b) { this.b = b; }
    public int getC() { return c; }
    public void setC(int c) { this.c = c; }
    public int calculateDiscriminant() { return b * b - 4 * a * c; }

    @Override
    public double sortMetric() { return calculateDiscriminant(); }

    @Override
    public String solveInfo() {
        int d = calculateDiscriminant();
        String rootsText = d > 0 ? "2 действительных корня" : (d == 0 ? "1 действительный корень" : "нет действительных корней");
        return getName() + " (" + a + "x^2 + " + b + "x + " + c + " = 0): D = " + d + " (" + rootsText + ")";
    }

    @Override
    public String toString() { return "QuadraticEquation{name='" + getName() + "', a=" + a + ", b=" + b + ", c=" + c + "}"; }

    @Override
    public boolean equals(Object o) {
        if (!super.equals(o)) return false;
        QuadraticEquation that = (QuadraticEquation) o;
        return a == that.a && b == that.b && c == that.c;
    }

    @Override
    public int hashCode() { return Objects.hash(super.hashCode(), a, b, c); }
}

class EquationWorkspace {
    private final List<Equation> equations = new ArrayList<>();

    public void addEquation(Equation equation) { equations.add(Objects.requireNonNull(equation)); }

    public List<String> executeScenario(AnalysisMode mode) {
        List<String> lines = new ArrayList<>();
        lines.add("=== Режим: " + mode.getDescription() + " ===");

        switch (mode) {
            case ROOTS_AND_DISCRIMINANT -> {
                for (Equation eq : equations) lines.add(" • " + eq.solveInfo());
            }
            case SORT_BY_METRIC -> {
                List<EquationSpec> specs = buildSpecs(mode);
                Collections.sort(specs);
                for (EquationSpec spec : specs) {
                    lines.add(" • " + spec.label() + " -> metric = " + spec.primaryValue()
                            + " [" + spec.preferredMode().getDescription() + "]");
                }
            }
            case SOLUTION_REPORT -> {
                List<Equation> sortedEquations = new ArrayList<>(equations);
                Collections.sort(sortedEquations);
                for (Equation eq : sortedEquations) {
                    EquationSpec spec = eq.toSpec(mode);
                    lines.add(" • Отчёт [" + spec.preferredMode().name() + "]: "
                            + eq.solveInfo() + " (metric=" + spec.primaryValue() + ")");
                }
            }
        }
        return lines;
    }

    public List<EquationSpec> buildSpecs(AnalysisMode mode) {
        List<EquationSpec> result = new ArrayList<>();
        for (Equation eq : equations) result.add(eq.toSpec(mode));
        return result;
    }
}

public class Task1 {
    public static void main(String[] args) {
        EquationWorkspace workspace = new EquationWorkspace();
        workspace.addEquation(new QuadraticEquation("Квадратное 1", 1, -5, 6));
        workspace.addEquation(new LinearEquation("Линейное 1", 2, -6));
        workspace.addEquation(new QuadraticEquation("Квадратное 2", 1, 2, 1));
        workspace.addEquation(new QuadraticEquation("Квадратное 3", 1, 1, 5));
        workspace.addEquation(new LinearEquation("Линейное 2", 4, 8));

        for (String line : workspace.executeScenario(AnalysisMode.ROOTS_AND_DISCRIMINANT)) System.out.println(line);
        System.out.println();
        for (String line : workspace.executeScenario(AnalysisMode.SORT_BY_METRIC)) System.out.println(line);
        System.out.println();
        for (String line : workspace.executeScenario(AnalysisMode.SOLUTION_REPORT)) System.out.println(line);

        EquationSpec initialSpec = workspace.buildSpecs(AnalysisMode.ROOTS_AND_DISCRIMINANT).get(0);
        EquationSpec updatedSpec = initialSpec.withPreferredMode(AnalysisMode.SORT_BY_METRIC);
        System.out.println("\nИсходная запись: " + initialSpec);
        System.out.println("Новая запись при изменении свойства: " + updatedSpec);
    }
}