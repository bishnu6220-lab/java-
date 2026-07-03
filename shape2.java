import java.util.Scanner;
public class shape2 {
public static void main(String[] args) {
    Scanner sc= new Scanner(System.in);
    int i=1,j,n;
    System.out.println("enter a number");
    n=sc.nextInt();
    for (;n>=1;n--){
        for(j=1;j<=n;j++){
        System.out.print(i+j);
        }
        i=i+1;
        System.out.println();
    }
}
    
}
