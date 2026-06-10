
import java.util.Scanner;
public class fibonacciTerm {
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int a=0,b=1,c,term,i=1;
        System.out.println("enter a term yo want print");
        term=sc.nextInt();
        while(i<=term){
            System.out.println(a);
            c=a+b;
            a=b;
            b=c;
            i++;

        }
    }
    
}
