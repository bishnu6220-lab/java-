import java.util.Scanner;
class Reverse
{
    public static void main(String args[])
    {
    Scanner sc= new Scanner(System.in);
    int n ,Re=0,R,sum=0;
    System.out.println("enter number");
    n=sc.nextInt();
    while(n!=0){
        R=n%10;
        Re=Re*10+R;
        n=n/10;

    }
    System.out.println("reverse ="+Re);

    }
}