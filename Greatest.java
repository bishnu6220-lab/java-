import java.util.Scanner;

public class Greatest {
public static void main(String[] args) {
     Scanner sc= new Scanner(System.in);
     int a,b,c;
     System.out.println("enter a first number as a");
    a=sc.nextInt();
    System.out.println("enter a second  number as b");
    b=sc.nextInt();
     System.out.println("enter a third number as b");
    c=sc.nextInt();
    int x=(a>b)?a:b;
    c = (c > x) ? c : x;
    System.out.println(" greater num is "+c);
   
}
}
// one line concept int c=(a>b)?((a>c)?a:c):((b>c)?b:c);