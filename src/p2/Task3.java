package p2;

public class Task3 {
    public static void main(String[] args) {
        double e = 0.03;
        double Ak = 2;
        int k = 2;
        double Ak1 = 2 + (1.0 / Ak);

        while (Math.abs(Ak1 - Ak) >= e && k < 100) {
            Ak = Ak1;
            k++;
            Ak1 = 2 + (1.0 / Ak);
        }

        System.out.println("K = " + k);
        System.out.println("Ak-1 = " + Ak);
        System.out.println("Ak = " + Ak1);
    }
}