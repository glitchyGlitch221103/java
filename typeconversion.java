// typeconversion.java — converting a value from one data type to another

public class typeconversion {
    public static void main(String[] args) {

        // =========================================================
        // 1) IMPLICIT CONVERSION  (WIDENING)
        // =========================================================
        // Happens automatically when the destination type is WIDER
        // (holds more) than the source type, so no data is lost.
        //   byte -> short -> int -> long -> float -> double
        byte a = 89 ;
        int  b = a ;   // byte fits inside int -> done automatically, no cast needed
        System.out.println("converting 'a' to 'b' using implicit conversion ( widening ) ---> " + b );


        // =========================================================
        // 2) EXPLICIT CONVERSION  (NARROWING / CASTING)
        // =========================================================
        // Going from a WIDER type to a NARROWER one may lose data,
        // so Java forces you to write the cast (type) yourself.
        // When the value overflows the target range, it "wraps around":
        //   result = value % (number of values the target type can hold)
        //   byte holds 256 values -> 300 % 256 = 44
        int  c = 300 ;
        byte d = (byte) c ;   // 300 doesn't fit in a byte -> becomes 44
        System.out.println("converting 'c' to 'd' using explicit conversion ( casting ) ---> " + d );


        // ---- Casting a decimal to an int = TRUNCATION ----
        // The fractional part is dropped (NOT rounded).
        //   float  -> int
        //   double -> int
        float  m = 12.3221f ;
        int    n = (int) m ;        // 12.3221 -> 12
        double k = 178.768246 ;
        int    j = (int) k ;        // 178.768246 -> 178
        System.out.println("converting 'm' to 'n' using truncating conversion ( casting ) ---> " + n );
        System.out.println("converting 'k' to 'j' using truncating conversion ( casting ) ---> " + j );

        // NOTE: boolean cannot be converted to/from any other type.


        // =========================================================
        // 3) TYPE PROMOTION (in expressions / arithmetic)
        // =========================================================
        // Rules the compiler applies while evaluating an expression:
        //   - byte, short and char are promoted to int before the maths
        //   - if any operand is long   -> the result is long
        //   - if any operand is float  -> the result is float
        //   - if any operand is double -> the result is double (highest wins)
        byte z = 2 ;
        z = (byte) (z * 2) ;  // z*2 is computed as int, so we must cast back to byte

        byte   q = 8 ;
        short  s = 42 ;
        int    r = 421 ;
        float  p = 42.324f ;
        double t = 1229.52314 ;

        // Each sub-expression is promoted to the widest type it contains.
        // WATCH OUT: r / s is int / int = integer division (421 / 42 = 10, remainder dropped).
        System.out.println( (p * r) + "+" + ( r / s ) + "+" + (t - p) );

        // Here the whole expression is promoted to double (the widest operand).
        double result = (p * r) + ( r / s ) + (t - p) ;
        System.out.println( result );
    }
}
