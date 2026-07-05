abstract class dog{ //absract class create
    abstract public void bride();//abstract method creat
    public void dogcolor(){//normal method 
        System.out.println("mixed color ");
    }
}
class petdog extends dog{ //new classs extend abract class
    public void bride(){
        System.out.println("bull dog ");
    }

}
public class Abractionp2 {
    public static void main(String[] args) {
        petdog DD=new petdog();//object crate
        DD.bride();
        DD.dogcolor();// calling normal method
    }
}
