public class volumusingclassobj {
    double width,height,depth,vol;
    void getdata(double w,double h,double d ){
        width=w;
        height=h;
        depth=d;
    

    }
    double calculate(){
        vol=width*height*depth;
        return vol;
    }

    
}
class volume{
     public static void main(String args[]){
        volumusingclassobj obj1=new volumusingclassobj();
        obj1.getdata(10,20,30);
        double res1=obj1.calculate();
        System.out.println("volume of small box is "+res1);
        volumusingclassobj obj2=new volumusingclassobj();
        obj1.getdata(15,20,40.5);
        double res2=obj2.calculate();
        System.out.println("volume of mediam box is "+res2);
         volumusingclassobj obj3=new volumusingclassobj();
        obj1.getdata(20,25.5,45.5);
        double res3=obj3.calculate();
        System.out.println("volume of large box is "+res3);
    
    }
}
