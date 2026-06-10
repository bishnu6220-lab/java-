public class Welcome {
    public static void main(String[] args) {
        if (args.length==0)
        {
            System.out.println("welcome!");
            System.out.println("no argument were pass ");

        }
        else {
            String Fullname=args[0]+" "+args[1];
            int age =Integer.parseInt(args[2]);
            System.out.println("welcome!"+Fullname+"!");
            System.out.println("You are "+age +"Years old");

        }
    }
    
}
  