public class  staticmemberfunction {
    int roll;
    String name;
    static String cname="xyz";
     staticmemberfunction(int x,String y){
        roll=x;
        name=y;

    }
    void display(){
        System.out.println("roll num"+roll+"name is "+name+"college is"+cname);
    }
    static void change(){
        cname="abc";
            }
        
            public static void main(String[] args) {
                 staticmemberfunction aa=new  staticmemberfunction(101,"ram");
                aa.display();
                 staticmemberfunction.change();
                 aa.display();
                
            
        }
}
