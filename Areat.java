
import java.util.Scanner;

public class Areat {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        float A,b,h;
        System.out.println("enter length");
        b=sc.nextFloat();
        System.out.println("enter breadth");
        h=sc.nextFloat();
        A=(0.5f)*b*h;
        System.out.println("area of triangle is ="+A);

    }
}
/*(1/2)*b*h; is not correct   */
/* (1.0/2.0)*b*h;  is correct*/
/* (b*h)/2;  is correct*/


/*float pi=3.14 is not correct 
float pi=3.14f is correct  */ 
