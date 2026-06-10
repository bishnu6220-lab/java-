import java.util.Scanner;
class Area {
    public static void main (String args[])
    {
        int l,b,A;
        Scanner sc =new Scanner (System.in);
        System.out.println("enter length");
        l=sc.nextInt();
        System.out.println("enter bredth");
        b=sc.nextInt();
        A=l*b;
        System.out.println("Area is="+A);
        
    }
}