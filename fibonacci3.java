import java.util.Scanner;
public class fibonacci3 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n,a=0,b=1,c=0;
        System.out.println("enter number");
        n=sc.nextInt();
        while (c<=n) {
            System.out.println(c+"");
            c=a+b;
            a=b;
            b=c;
        
            
        }
    }
    
}
