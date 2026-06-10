import java. util.Scanner;
class Average {
     public static void main(String args[])
    {
    Scanner sc =new Scanner(System.in);
    int a,b,c,av;
     System.out.println("enter first number ");
    a=sc.nextInt();
    System.out.println("enter second  number ");
    b=sc.nextInt();
    System.out.println("enter third  number ");
    c=sc.nextInt();
    av=(a+b+c)/3;
     System.out.println("Average of three number is ="+av);
    }

}
