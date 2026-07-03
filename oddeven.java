import java.util.Scanner;
public class oddeven {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int n;
        System.out.println("enter number ");
        n=sc.nextInt();
        if (n%2==0){
            System.err.println("even number ");
        }
        else{
            System.out.println("odd number ");
        }
    }
    

}
