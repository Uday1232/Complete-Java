package Arrays;

public class FibonacciRecursion {
    public static void series(int n,int num1 ,int num2)
    {
        if (n == 0){
            return;
        }
        System.out.println(num1);
        series(n-1,num2,num1+num2);

    }

    public static void main(String[] args) {
        int N = 10;
        series(N,0,1);
    }
}
