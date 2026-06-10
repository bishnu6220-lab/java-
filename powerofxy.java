import java.util.Scanner;
 class powerofxy {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int x,y,pro=1;
        System.err.println("enter base");
        x=sc.nextInt();
        System.out.println("enter power");
        y=sc.nextInt();
        while (y>0) {
            pro=pro*x;
            y--;


            
        }
        System.out.println("value"+pro);
    }
}
