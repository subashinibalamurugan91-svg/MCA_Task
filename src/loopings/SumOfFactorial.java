package loopings;

import java.util.Scanner;

public class SumOfFactorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();   // number of elements
        int sum = 0;

        for (int i = 1; i <= n; i++) {
            int num = sc.nextInt();
            int fact = 1;

            for (int j = 1; j <= num; j++) {
                fact *= j;
            }
            sum += fact;
        }

        System.out.println(sum);
    }
}
