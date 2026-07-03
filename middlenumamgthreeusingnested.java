import java.util.Scanner;

public class middlenumamgthreeusingnested {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a, b, c;

        System.out.print("Enter first number: ");
        a = sc.nextInt();

        System.out.print("Enter second number: ");
        b = sc.nextInt();

        System.out.print("Enter third number: ");
        c = sc.nextInt();

        // Finding middle number using nested if
        if (a > b) {
            if (a < c) {
                System.out.println("Middle number is: " + a);
            } else {
                if (b > c) {
                    System.out.println("Middle number is: " + b);
                } else {
                    System.out.println("Middle number is: " + c);
                }
            }
        } else {
            if (a > c) {
                System.out.println("Middle number is: " + a);
            } else {
                if (b < c) {
                    System.out.println("Middle number is: " + b);
                } else {
                    System.out.println("Middle number is: " + c);
                }
            }
        }

        sc.close();
    }
}
