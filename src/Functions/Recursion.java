package Functions;

public class Recursion {

    static void infinite(int N){
    if(N>0)
    {
        System.out.println("I am a sample Function...");
        System.out.println(N);
        infinite(--N);
    }
    };

    public static void main(String[] args) {
        int N = 5;
        infinite(N);
    }
}
