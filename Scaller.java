import java.util.Scanner;
public class Scaller {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
       Double S,a,b,c;
         System.out.println("enter value of a");
        a=sc.nextDouble();
       
         System.out.println("enter value of b");
        b=sc.nextDouble();
         System.out.println("enter value of c");
        c=sc.nextDouble();
         S=(a+b+c)/2;
         Double Area= Math.sqrt(S*(S-a)*(S-b)*(S-c));
         System.out.println("the value of scaller is ="+S);
         
         System.out.println("the value of Area of triangle is ="+Area);



    }
}
