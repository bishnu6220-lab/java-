import java.util.Scanner;
 class primeusingobjclass {

    int n;
    void gatedata()
    {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter number to check");
        n=sc.nextInt();
    }
    void putdata(){
        int i,count=0;
        for(i=1;i<=n;i++){
            if(n%i==0)
                count=count+1;
        }
        if (count==2){
            System.out.println("prime number ");
        }
        else{
            System.out.println("composite number ");
        }
    }
    
}
class demo12 {
    public static void main(String[] args) {
        primeusingobjclass aa= new primeusingobjclass();
        aa.gatedata();
        aa.putdata();
    }
}