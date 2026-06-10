package Arrays;

public class example1 {
    public static void main(String[] args) {

        int[] arrayOne = {10,20,30,40,50};

//        for (int i = 0; i <= 4;i++)
//            System.out.println(arrayOne[i]);
//
        int N = 35;
        arrayOne [2] = N;  // <== to uodate the array first declare the variable and then change it with old elements index

        System.out.println(arrayOne[2]);
    }
}
