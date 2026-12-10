package p2;

public class Task3 {
    public static void main(String[] args){
        double e = 0.03;
        double Ak = 2;

        for (int k = 2; k < 100; k++){
            double Ak1 = 2 + (1.0/Ak);
            double diff = Ak1 - Ak;

            if (Math.abs(diff) < e){
                System.out.println("K = " + k);
                System.out.println("Ak-1 = " + Ak);
                System.out.println("Ak = " + Ak1);
                return;
            }
            else {
                Ak = Ak1;
            }
        }
    }
}
