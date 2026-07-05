class Bank{
    public void rateofinterest(){
        System.out.println("generally rate of interest is 6%");
    }
}
class SBI extends Bank{
    @Override
    public void rateofinterest(){
        System.out.println("SBI rate of interest id 6.5%");
    }
}
class PNB extends Bank{
    @Override
    public void rateofinterest() {
        System.out.println("PNB rate of intrest is 7%");
    
        
    }
}


public class methodoverriding {
    public static void main(String[] args) {
        Bank obj=new Bank();
        SBI obj1=new SBI();
        PNB obj2=new PNB();
        obj.rateofinterest();
        obj1.rateofinterest();
        obj2.rateofinterest();
    }
    

}
