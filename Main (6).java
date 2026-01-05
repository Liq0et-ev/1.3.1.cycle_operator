import java.util.Scanner;
import java.lang.Math;
//  241RDB316  Vladislav Ebert
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double from, to, x, y , step;

        try {
            System.out.printf("from: ");
            from = sc.nextDouble();
            System.out.printf("to: ");
            to = sc.nextDouble();
            System.out.printf("step: ");
            step = sc.nextDouble();

            for (x = from; x<=to; x += step ){
                if (x < 1) {
                    System.out.printf("%.2f\tnot defined%n", x);
                } else {
                    y = (x * x + (2 * x * 1) + 1) / Math.sqrt(x - 1);
                    System.out.printf("%.2f\t%.2f%n", x, y);
                }

            }
            }catch(Exception e){
                System.out.println("input-output error");
            }

    }
}