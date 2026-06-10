package FlowControl;

public class SwitchStatement {
    public static void main(String[] args) {

        int choice = 4;

        switch (choice) {
            case 1 :
                System.out.println("Fan On");
                break;
            case 2 :
                System.out.println("Light On");
                break;
            case 3 :
                System.out.println("Charging On");
                break;
            default:    //----default keyword in switch statement is used to set the default value .
                System.out.println("Please Enter 1,2 or 3");
        }
    }
}
