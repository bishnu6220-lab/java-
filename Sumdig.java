import java.util.Scanner;
class Sumdig
{
    public static void main(String args[])
    {
    Scanner sc= new Scanner(System.in);
    int n ,R,sum=0;
    System.out.print("enter number");
    n=sc.nextInt();

    while(n>0){
        R=n%10;
    sum= sum+R;
        n=n/10;

    }
    System.out.print("sum of digit present in that number is="+sum);
    }
}