package FlowControl.Loops;

public class TernaryOperator {
    public static void main(String[] args) {

        int a = 20;
        int b = 10;
        int result = 0;

//        if (a < b){
//            System.out.println(a+b);
//        }else {
//            System.out.println(a-b);
//        }
//               |||| this code of If else can be written easily in one line with the help of Ternary Operator
        //       (If Block) the condition which we have to check is written before the ? <-- symbol
        //       (Else Block) and the else block is written after the : <-- Symbol

        result = a<b ? a+b : a-b;
        System.out.println(result);
    }
}
