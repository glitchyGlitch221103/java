// demo.java — the classic first Java program ("Hello World")

// 'public class demo' declares a class named demo.
// NOTE: the file name must match the public class name -> demo.java
public class demo {

    // main() is where the program starts running (the entry point).
    // public       -> callable from anywhere (the JVM needs to reach it)
    // static       -> belongs to the class, so no object is needed to run it
    // void         -> returns nothing
    // String[] args-> command-line arguments passed to the program
    public static void main(String[] args) {

        // System.out = the standard output stream (the console)
        // println    = "print line" -> prints the text, then moves to a new line
        System.out.println("HELLO WORLD!");
    }
}
