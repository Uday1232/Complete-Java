package Arrays;

public class IsArmstrong {

    public static void armStrong(int number){
        int orignalNumber = number;
        int length = 0;
        int sum = 0;

        //Counting the length
        int tempNum = number;
        while (tempNum > 0)
        {
            length = length + 1;
            tempNum = tempNum / 10;
        }

        //Accessing the Digits
        tempNum = orignalNumber ;

        
        while (tempNum >0)
        {
            int digit = tempNum % 10;
            int powerResult = power(digit,length);
            sum = sum + powerResult;

            tempNum = tempNum / 10;
        }

        if (sum == orignalNumber){
            System.out.println("This is a ArmStrong Number !");
        }else{
            System.out.println("This is Not a ArmStrong Number !");
        }
    }

    public static int power(int digit , int power)
    {
        int result = 1;

        for (int i = 1; i<=power; i++)
        {
             result = result * digit ;

        }
        return result;
    }


    public static void main(String[] args) {
        int number = 153;
        armStrong(number);
    }
}
