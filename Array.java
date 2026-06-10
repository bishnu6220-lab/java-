import java.util.Scanner;

public class Array {
public static void main(String args[]){
    Scanner sc = new Scanner (System.in);
    float[]marks={98.5f,60.5f,77.5f};
    System.out.println(marks.length);
    for(int i=0;i< marks.length;i++){
        System.out.println(marks[i]);
    }
    // printing in reverse//
     System.out.println("printing in reverse");
    for(int i=marks.length-1;i>=0;i--){
        System.out.println(marks[i]);

    }
}
    
}
