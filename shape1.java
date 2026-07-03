import java.util.Scanner;
public class shape1 {
public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    int i,j,n;
    System.out.println("enter a number");
    n=sc.nextInt();
    for (i=1;i<=n;i++){
        for(j=1;j<=i;j++){
        System.err.print(i+j);
        }
        System.out.println();
    }
}
    
}
