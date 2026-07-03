/**
 * thiskeyword
 */
public class thiskeyword {
    int l,b;
    thiskeyword(int l,int b){
        this.l=l;
        this.b=b;
    }
    int area(){
        return l*b;

    }
    int primeter(){
        return 2*(l+b);
    }

}
class first {
    public static void main(String args[]){
        thiskeyword a=new thiskeyword(10,20);
        System.out.println("area is "+a.area());
        System.out.println("perimeter is"+a.primeter());

    }
}