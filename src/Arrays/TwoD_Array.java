package Arrays;

public class TwoD_Array {
    public static void main(String[] args) {

        int arrayOne[] = {10,20,30,40,50};

        int arrayTwo[][] = {//   0  1  2  <- columns
                                {60,70,80}, // 0    <- rows
                                {75,85,95}  //  1
                            };
        System.out.println(arrayTwo[1][1]);
    }
}
