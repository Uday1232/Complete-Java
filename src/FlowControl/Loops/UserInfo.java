package FlowControl.Loops;

public class UserInfo {
    public static void main(String[] args) {
        String userName = "Uday Badhe";
        int userAge = 21;
        String userClg = "PREC, Loni";
        String userEmail = "badheuday@gmail.com";
        String userTech = "B.E Computer";

        int choice = 7;

        switch (choice)
        {
            case 1:
                System.out.println(userName);
                break;

            case 2:
                System.out.println(userAge);
                break;

            case 3:
                System.out.println(userClg);
                break;

            case 4:
                System.out.println(userEmail);
                break;

            case 5:
                System.out.println(userTech);
                break;

            default:
                System.out.println("Invalid Input , Enter the choice between 1 to 5 ");
                break;
        }
    }
}
