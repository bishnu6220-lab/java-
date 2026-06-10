import java.util.Scanner;
class Simple
{
    public static void main(String args[])
    {
    Scanner sc= new Scanner(System.in);
    float si,p,t ,r;
     System.out.println("enter principal");
    p=sc.nextFloat();
    System.out.println("enter time");
    t=sc.nextFloat();
    System.out.println("enter rate");
    r=sc.nextFloat();
    si=(p*t*r)/100;
     System.out.println("simple interes is ="+si);
    }
}