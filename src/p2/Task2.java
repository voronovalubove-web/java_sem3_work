package p2;
import java.util.Scanner;


//public class Task2 {
//    void main(String[] args){;
//        Scanner scaner = new Scanner(System.in);
//        System.out.print("Введите n: ");
//        int n = scaner.nextInt();
//
//        double sum = 0;
//        int sign = 1;
//
//        for (int i = 1; i < n+1; i++){
//            sum += sign*(1.0+i/10.0);
//            sign *= -1;
//        }
//        System.out.printf("%.1f%n", sum);
//
//    }
//
//}

public class Task2 {
    public static void main(String[] args){;
        Scanner scaner = new Scanner(System.in);
        System.out.print("Введите n: ");
        int n = scaner.nextInt();

        int sum = 0;
        int sign = 1;

        for (int i = 1; i < n+1; i++){
            sum += sign*(10+i);
            sign *= -1;
        }
        System.out.print(sum/10.0);

    }

}