public class ProblemSolving {

    static boolean isPrime(int num)
    {
        {
            if (num <= 1)
                return false;
        }
        {
            if (num == 2)
                return true;
        }
        {
            for (int i = 2; i < num ; i++)
            {
                if (num % 2 == 0)
                    return false;
            }
        }
        return true;
    }


    public static void main(String[] args) {
        int N = 7;
        boolean result = isPrime(N);
        System.out.println(result);
    }
}
