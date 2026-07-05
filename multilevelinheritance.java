import java.util.Scanner;
class A{
    int a, b ,sum=0;
    void input1(){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter first num");
        a=sc.nextInt();
         System.out.println("enter first num");
        b=sc.nextInt();
    }
        void add(){
        sum=a+b;
        System.out.println("class A sum "+sum);
        }


    
}
class B extends A{
    int c ,sub; 
    void getdata(){
        Scanner sc= new Scanner(System.in);
        System.out.println("enter third number ");
        c=sc.nextInt();
    }
        void subtract(){
        sub= sum-c;
        System.out.println("subtraction of sum of two and third num is ="+sub);
        
    }
}
class C extends B{
    void mul(){
        System.out.println("multification of sum and sub is ="+(sum*sub));
    }
}
public class multilevelinheritance {
    public static void main(String[] args) {
        C ff=new C();
        ff.input1();
        ff.add();
        ff.getdata();
        ff.subtract();
        ff.mul();


    }
    
}
