package FlowControl.Loops;

public class LoopsExample
{
    public static void main(String[] args)
    {
        //-----Sum Of N-numbers ---

//        int i = 10;
//        int sum = 0;
//
//        for (i = 1; i <= 10; i++)
//        {
//            sum = sum + i;
//        }
//        System.out.println(sum);

        //----Sum of Digits of the number-------

        int n = 123;
        int sum = 0;

        for (int i = 1; i <= 3; i++)
        {
            int rem = n % 10; //--->To get the last digit of number(Reminder)
            sum = sum + rem;  //--->Single digit that we get from last operation is stored here..
            n = n / 10;       //---> it makes 123 -->12.3 and stores in int var so it will store only 12
        }
        System.out.println(sum);
    }
}
