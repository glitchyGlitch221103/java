// datatypes.java — the 8 primitive data types in Java
// A primitive type holds a simple value directly (not an object).

public class datatypes {
    public static void main(String[] args) {

        // ---------- INTEGERS (whole numbers, no decimals) ----------
        // byte  : 1 byte  (8 bits)  -> range -128 to 127
        byte  a = 0 ;
        // short : 2 bytes (16 bits) -> range -32,768 to 32,767
        short b = 12 ;
        // int   : 4 bytes (32 bits) -> ~ -2.1 billion to 2.1 billion (the default for whole numbers)
        int   c = 1230 ;
        // long  : 8 bytes (64 bits) -> very large numbers (add an 'L' suffix for big literals, e.g. 12345678L)
        long  d = 12345678L ;


        // ---------- CHARACTER (a single symbol) ----------
        // char : 2 bytes -> one Unicode character, written in SINGLE quotes
        char e = 'a' ;

        // ---------- REAL NUMBERS (with decimals) ----------
        // float  : 4 bytes -> ~7 digits of precision; needs an 'f' suffix on the literal
        float  f = 42.23f ;
        // double : 8 bytes -> ~15 digits of precision (the default for decimals, more accurate than float)
        double g = 728.32893 ;

        // ---------- BOOLEAN (true / false only) ----------
        boolean h = false ;
        boolean i = true ;

        // ---------- FORMATTING DECIMAL PLACES ----------
        float j = 4.567f ;

        // Printing the values:
        // The '+' operator joins ("concatenates") text and values into one String.
        System.out.println("intergers     --> " + a + "," + b + "," + c + "," + d );
        System.out.println("characters    --> " + e  );
        System.out.println("real numbers  --> " + f + "," + g);
        System.out.println("boolen values --> " + h + "," + i  );

        // printf = "print formatted". A format specifier starts with %:
        //   %.Nf -> show a floating value to N decimal places (here N = 20)
        //   %n   -> a newline
        // Note: a float only has ~7 reliable digits, so the extra decimals are just rounding noise.
        System.out.printf("upto n decimal places" + "  ->  " + "%.20f%n" , j);

        // How whole numbers are stored in bits (two's complement):
        // msb = 1 (negative number)   <- the left-most (most significant) bit is the sign
        // lsb = 0 (positive number)   <- the right-most (least significant) bit
    }
}
