package Arrays;

import javax.swing.plaf.PanelUI;
import java.security.PublicKey;

public class FibonacciLoops {
    public static void series(int Number)
    {
        int num_1 = 0;
        int num_2 = 1;
        int next ;
        int number = Number;

        for (int i = 1; i < number; i++)
        {
            System.out.print(num_1 + " ");

            next = num_1 + num_2;

            num_1 = num_2 ;

            num_2 = next;

        }
    }

    public static void main(String[] args) {
        int N = 10;
        series(N);
    }
}
