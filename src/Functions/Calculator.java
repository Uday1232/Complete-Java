package Functions;

public class Calculator {

    static int addition(int a,int b)
    {
        int sum;
        sum = a + b;
        return sum;
    };

    static int substraction(int a, int b)
    {
        int sub = a - b;
        return sub;
    }

    static int multi(int a, int b)
    {
        int mul = a*b;
        return mul;
    }

    static int division(int a, int b)
    {
        int div = a/b;
        return div;
    }

    public static void main(String[] args) {
        System.out.println("=====Addition=====");
        int result;
        result = addition(10,20);
        System.out.println(result);

        result = addition(50,80);
        System.out.println(result);

        result = addition(30,50);
        System.out.println(result);

        System.out.println("====Substraction====");

        result = substraction(50,20);
        System.out.println(result);

        result = substraction(40,10);
        System.out.println(result);

        result = substraction(85,25);
        System.out.println(result);

        System.out.println("====Multiplication====");

        result = multi(10,10);
        System.out.println(result);

        result = multi(15,10);
        System.out.println(result);

        System.out.println("====Division====");

        result = division(10,2);
        System.out.println(result);

        result = division(10,5);
        System.out.println(result);
    }
}
