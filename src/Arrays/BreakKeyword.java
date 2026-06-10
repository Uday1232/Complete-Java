package Arrays;

public class BreakKeyword {
    public static void main(String[] args) {
        int arrayOne[] = {10,20,30,40,50,60};

        for (int i =0 ; i < 6;i++)
        {
            if (i == 4){
                break;
            }
            System.out.println(arrayOne[i]);
        }
    }
}
