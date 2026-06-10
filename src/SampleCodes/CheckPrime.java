package SampleCodes;

import java.util.Scanner;

public class CheckPrime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        
        boolean isPrime = true;

        if (n <= 1){
            System.out.println("Not prime");
        }

        for (int i = 2; i <= Math.sqrt(n); i++)
        {
            if (n % i == 0){
                isPrime = false;
            }
        }
        if (isPrime){
            System.out.println("Is Prime...");
        } else{
            System.out.println("Not Prime...");
        }
        sc.close();
    }
}
