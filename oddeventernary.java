import java.util.Scanner;
public class oddeventernary {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n ,odd ,even;
     
        System.out.println("please enter a number to check ");
        n=sc.nextInt();
       String c= (n%2==0)?"even number ":"odd number ";
       System.out.println(c);
    }
    
}
