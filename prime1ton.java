import java.util.Scanner;
public class prime1ton {
    public static void main(String args[]){
        Scanner sc= new Scanner(System.in);
        int n,i,j,count,total=0;
        System.out.println("please enter range");
        n=sc.nextInt();
        for(i=1;i<=n;i++){
            count=0;
            for(j=1;j<=i;j++){
                if(i%j==0)
                    count++;

            }
            if (count==2){
            System.out.println(i);
            total=total+1;
            }
        }
        System.out.println("total number is ="+total);

    }
    
}
