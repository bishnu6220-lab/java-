import java.util.Scanner;
class A{
    int a,b;
    void input(){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter first number");
        a= sc.nextInt();
           System.out.println("enter second number");
        b= sc.nextInt();

    }
    void Add(){
        System.out.println("sum of two number is ="+(a+b));
    }
}
class B extends  A {
    int c;
    void getdata(){
        Scanner sc=new Scanner(System.in );
        System.out.println("enter number ");
        c=sc.nextInt();
    }
    void display(){
        System.out.println("sum of theree num extend from A class is="+(a+b+c));
    }

}


public class singleinheritance {
    public static void main(String[] args) {
        B aa=new B();
        aa.input();
        aa.Add();
        aa.getdata();

        aa.display();
    }
    
}
