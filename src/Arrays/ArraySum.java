package Arrays;

public class ArraySum {
    public static void main(String[] args) {
        int arrayOne[] = {10,20,30,40,50};
        int sum = 0;

        for (int k=0; k <= 4; k++) {
            sum = sum + arrayOne[k];
        }
        System.out.println(sum);
    }
}
