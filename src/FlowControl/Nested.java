package FlowControl;

public class Nested
{
    public static void main(String[] args)
    {
//     -------Nested-------

//        int a = 10;
//        int b = 10;
//
//        if (a <= b)
//        {
//            System.out.println("Condition 1 pass");
//            if (a % 2 == 0)
//            {
//                System.out.println("Condition 2 pass");
//            }
//            else
//            {
//                System.out.println("Condition 2 fail");
//            }
//        }
//        else
//        {
//            System.out.println("Condition 1 fail");
//        }
                  //----If-else ladder (else if)

        int a = 10;
        int b = 10;

        if (a<b){
            System.out.println("1 pass");
        } else if (a>b) {
            System.out.println("2 pass");
        }else if (a==b){
            System.out.println("3 pass");
        }else {
            System.out.println("Fail");
        }

    }
}
