package Arrays;

public class ContinueKeyword {
    public static void main(String[] args) {
        int arrayOne[] = {10,20,30,40,50,60};

        for (int i =0 ; i < 6;i++)
        {
            if (i == 3){
                continue;
            }
            System.out.println(arrayOne[i]);
        }
    }
}
