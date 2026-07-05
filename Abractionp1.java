 abstract class car{
    abstract public void fuletype();
      public void color (){
        System.out.println("black color ");
    }

}
class tata extends car {
    public void fuletype(){
        System.out.println("petrol");
    }
}


public class Abractionp1 {
    public static void main(String[] args) {
        tata nexon =new tata();
        nexon.fuletype();
        nexon.color();
    }
    
}
