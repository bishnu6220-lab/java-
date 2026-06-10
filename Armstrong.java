import java.util.Scanner;
class Armstrong
{
    public static void main(String args[])
    {
    Scanner sc= new Scanner(System.in);
    int n ,x,R,sum=0;
    System.out.print("enter number");
    n=sc.nextInt();
    x=n;
    while(n>0){
        R=n%10;
    sum= sum+R*R*R;
        n=n/10;

    }
    if(sum == x)
    {
         System.out.println(" number is armstrong");

    }
    else{
        System.out.println(" number is not  armstrong");

    }

    }
}