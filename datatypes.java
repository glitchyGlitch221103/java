public class datatypes {
    public static void main(String[] args) {
        // intergers 
        byte  a = 0 ;
        short b = 12 ;
        int   c = 1230 ;
        long  d = 12345678 ;


        // characters 
        char e = 'a' ;
        
        // real numbers
        float  f = 42.23f ;
        double g = 728.32893 ;

        // boolean 
        boolean h = false ;
        boolean i = true ;

        // upto n decimal places 
        float j = 4.567f ;

        System.out.println("intergers     --> " + a + "," + b + "," + c + "," + d );
        System.out.println("characters    --> " + e  );
        System.out.println("real numbers  --> " + f + "," + g);
        System.out.println("boolen values --> " + h + "," + i  );
        // "%.Nf" shows the value to N decimal places (here N = 20); %n is a newline
        System.out.printf("upto n decimal places" + "  ->  " + "%.20f%n" , j);

        
    }
}
