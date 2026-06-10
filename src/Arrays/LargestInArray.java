package Arrays;

public class LargestInArray {
    public static void main(String[] args) {
        int arrayOne[] = {10,20,30,40,50};
        int largest = arrayOne[0];

        for (int i = 1; i < 5; i++)
        {
            if (arrayOne[i]> largest)
            {
                largest = arrayOne[i];
            }
        }
        System.out.println(largest);
    }
}
