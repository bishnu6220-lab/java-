import java.util.Scanner;
class Natural
{
    public static void main(String args[]){
        Scanner sc=new Scanner (System.in);
        int i,n,sum=0;
        System.out.println("enter number");
        n=sc.nextInt();
        i=1;
        while (i<=n) 
        {
            sum=sum+i;
        
            i++;
        }
        System.out.println("sum of natural num is="+sum);

    }
}