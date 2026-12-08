   
/*
===============================================================
                 JAVA DATA TYPES - COMPLETE NOTES
===============================================================

Java data types are divided into 2 categories:

1. Primitive Data Types
2. Non-Primitive / Reference Data Types

Primitive data types = 8

    Integer types:
        byte
        short
        int
        long

    Floating-point types:
        float
        double

    Character type:
        char

    Boolean type:
        boolean


IMPORTANT:
---------------------------------------------------------------
Java does NOT have unsigned integer primitive types.

For integer types:
    byte   = 8 bits  = 1 byte
    short  = 16 bits = 2 bytes
    int    = 32 bits = 4 bytes
    long   = 64 bits = 8 bytes

For floating-point types:
    float  = 32 bits = 4 bytes
    double = 64 bits = 8 bytes

char:
    16 bits = 2 bytes

boolean:
    Java specification does NOT define an exact memory size
    for boolean. JVM implementation decides how it is stored.

===============================================================
*/


public class DataTypes {

    public static void main(String[] args) {


        // =====================================================
        // 1. BYTE
        // =====================================================

        /*
        byte:
        ---------------------------------------------------------
        Size       : 8 bits = 1 byte
        Range      : -128 to 127
        Default    : 0 (for instance/class variables)
        Wrapper    : Byte
        Literal    : No special suffix
        Shortcut   : byte = smallest integer type

        Range formula for signed integer:
            -2^(n-1) to 2^(n-1) - 1

        For byte:
            n = 8

            -2^7 to 2^7 - 1
            -128 to 127

        Why only 256 values?

            -128 ... -1 = 128 values
               0 ... 127 = 128 values

            Total = 256 values
                  = 2^8
        */

        byte age = 25;

        System.out.println("byte:");
        System.out.println("Value = " + age);
        System.out.println("Minimum = " + Byte.MIN_VALUE);
        System.out.println("Maximum = " + Byte.MAX_VALUE);

        /*
        Output:

        byte:
        Value = 25
        Minimum = -128
        Maximum = 127
        */


        // =====================================================
        // 2. SHORT
        // =====================================================

        /*
        short:
        ---------------------------------------------------------
        Size       : 16 bits = 2 bytes
        Range      : -32,768 to 32,767
        Default    : 0
        Wrapper    : Short
        Shortcut   : short = 2-byte integer

        Formula:

            -2^(16-1) to 2^(16-1)-1

            -2^15 to 2^15 - 1

            -32,768 to 32,767
        */

        short temperature = 30000;

        System.out.println("\nshort:");
        System.out.println("Value = " + temperature);
        System.out.println("Minimum = " + Short.MIN_VALUE);
        System.out.println("Maximum = " + Short.MAX_VALUE);


        // =====================================================
        // 3. INT
        // =====================================================

        /*
        int:
        ---------------------------------------------------------
        Size       : 32 bits = 4 bytes
        Range      : -2,147,483,648
                     to
                     2,147,483,647

        Default    : 0
        Wrapper    : Integer
        Literal    : No suffix required

        int is the MOST COMMON integer type in Java.

        Example:

            int marks = 95;

        Java considers an integer literal like:

            100
            500
            2000000

        as int by default.
        */

        int salary = 50000;

        System.out.println("\nint:");
        System.out.println("Value = " + salary);
        System.out.println("Minimum = " + Integer.MIN_VALUE);
        System.out.println("Maximum = " + Integer.MAX_VALUE);


        // =====================================================
        // 4. LONG
        // =====================================================

        /*
        long:
        ---------------------------------------------------------
        Size       : 64 bits = 8 bytes
        Range      : -9,223,372,036,854,775,808
                     to
                     9,223,372,036,854,775,807

        Default    : 0L
        Wrapper    : Long

        IMPORTANT:
        ---------------------------------------------------------
        Integer literals are int by default.

        Therefore:

            long x = 100;

        is valid because 100 fits inside int and can be
        widened to long.

        But for a value larger than int range:

            long x = 3000000000L;

        L/l suffix is required.

        Prefer uppercase L:

            3000000000L

        rather than:

            3000000000l

        because lowercase l can look like number 1.
        */

        long population = 3000000000L;

        System.out.println("\nlong:");
        System.out.println("Value = " + population);
        System.out.println("Minimum = " + Long.MIN_VALUE);
        System.out.println("Maximum = " + Long.MAX_VALUE);


        // =====================================================
        // 5. FLOAT
        // =====================================================

        /*
        float:
        ---------------------------------------------------------
        Size       : 32 bits = 4 bytes
        Precision  : approximately 6-7 decimal digits
        Wrapper    : Float
        Literal    : f or F

        IMPORTANT:

            float x = 10.5;

        gives ERROR.

        Why?

        Decimal literals are double by default.

            10.5 = double

        But float variable requires float.

        Therefore:

            float x = 10.5f;

        Correct.

        Suffix:
            f
            F

        Example:

            float price = 99.99f;
        */

        float price = 99.99f;

        System.out.println("\nfloat:");
        System.out.println("Value = " + price);
        System.out.println("Minimum positive = " + Float.MIN_VALUE);
        System.out.println("Maximum = " + Float.MAX_VALUE);


        // =====================================================
        // 6. DOUBLE
        // =====================================================

        /*
        double:
        ---------------------------------------------------------
        Size       : 64 bits = 8 bytes
        Precision  : approximately 15-16 decimal digits
        Wrapper    : Double
        Literal    : default for decimal numbers

        Example:

            double pi = 3.141592653589793;

        No suffix is required.

        double is generally preferred over float when greater
        precision is required.

        IMPORTANT:

            double d = 10.5;

        Correct.

        Because decimal literal 10.5 is double by default.
        */

        double pi = 3.141592653589793;

        System.out.println("\ndouble:");
        System.out.println("Value = " + pi);
        System.out.println("Minimum positive = " + Double.MIN_VALUE);
        System.out.println("Maximum = " + Double.MAX_VALUE);


        // =====================================================
        // 7. CHAR
        // =====================================================

        /*
        char:
        ---------------------------------------------------------
        Size       : 16 bits = 2 bytes
        Range      : 0 to 65,535
        Wrapper    : Character
        Literal    : Single quotes

        Example:

            char grade = 'A';

        IMPORTANT:
        ---------------------------------------------------------

        Character uses SINGLE quotes:

            'A'       -> char

        String uses DOUBLE quotes:

            "A"       -> String

        Therefore:

            char c = 'A';       // CORRECT

            char c = "A";       // ERROR


        Java char is based on UTF-16.

        Therefore char can represent UTF-16 code units.

        Examples:

            char c1 = 'A';
            char c2 = '9';
            char c3 = '@';
            char c4 = 'अ';

        Unicode can also be written using:

            char c = '\u0041';

        \u0041 represents 'A'.
        */

        char grade = 'A';

        System.out.println("\nchar:");
        System.out.println("Value = " + grade);
        System.out.println("Numeric value = " + (int) grade);
        System.out.println("Minimum = " + (int) Character.MIN_VALUE);
        System.out.println("Maximum = " + (int) Character.MAX_VALUE);


        // =====================================================
        // 8. BOOLEAN
        // =====================================================

        /*
        boolean:
        ---------------------------------------------------------
        Possible values:

            true
            false

        Wrapper:
            Boolean

        There is NO:

            0 = false
            1 = true

        in Java primitive boolean.

        Unlike C/C++, Java does NOT allow:

            boolean x = 1;      // ERROR
            boolean x = 0;      // ERROR

        Correct:

            boolean x = true;
            boolean y = false;

        IMPORTANT:
        ---------------------------------------------------------
        Java specification does not define a precise storage
        size for boolean.

        Therefore do NOT write:

            boolean = 1 byte

        as an absolute Java language rule.

        JVM implementation determines how boolean is represented.
        */

        boolean isJavaEasy = true;

        System.out.println("\nboolean:");
        System.out.println("Value = " + isJavaEasy);


        // =====================================================
        // 9. STRING
        // =====================================================

        /*
        String is NOT a primitive data type.

        String is a CLASS.

        Example:

            String name = "Utkarsh";

        String belongs to:

            java.lang.String

        java.lang is automatically imported by Java.

        Therefore we don't need:

            import java.lang.String;

        String uses double quotes:

            "Hello"
            "Java"
            "Utkarsh"

        String can contain multiple characters.
        */

        String name = "Utkarsh";

        System.out.println("\nString:");
        System.out.println("Value = " + name);


        // =====================================================
        // 10. NULL
        // =====================================================

        /*
        null is NOT a data type.

        null means:

            "no object/reference is currently associated"

        Example:

            String s = null;

        This is allowed because String is a reference type.

        But:

            int x = null;

        is NOT allowed.

        Primitive types cannot store null.
        */

        String address = null;

        System.out.println("\nReference with null:");
        System.out.println("Address = " + address);


        // =====================================================
        // SUMMARY
        // =====================================================

        /*
        =========================================================
                        QUICK MEMORY TABLE
        =========================================================

        TYPE       SIZE       RANGE / VALUES
        ---------------------------------------------------------

        byte       1 byte     -128 to 127

        short      2 bytes    -32,768 to 32,767

        int        4 bytes    -2^31 to 2^31 - 1

        long       8 bytes    -2^63 to 2^63 - 1

        float      4 bytes    approx. 6-7 decimal digits

        double     8 bytes    approx. 15-16 decimal digits

        char       2 bytes    0 to 65,535

        boolean    JVM         true / false
                   dependent
        =========================================================
        */


        // =====================================================
        // LITERAL SUFFIXES
        // =====================================================

        /*
        =========================================================
                      IMPORTANT SUFFIXES
        =========================================================

        long:

            long x = 100L;

        float:

            float x = 10.5f;

        double:

            double x = 10.5;

        int:

            int x = 100;

        byte:

            byte x = 100;

        short:

            short x = 100;

        char:

            char x = 'A';

        boolean:

            boolean x = true;

        =========================================================
        */


        // =====================================================
        // INTEGER LITERALS
        // =====================================================

        /*
        Java supports different number systems.

        Decimal:

            int x = 10;

        Binary:

            int x = 0b1010;

        Octal:

            int x = 012;

        Hexadecimal:

            int x = 0xA;

        All represent:

            10

        Binary prefix:
            0b

        Octal:
            0

        Hexadecimal:
            0x
        */

        int decimal = 10;
        int binary = 0b1010;
        int octal = 012;
        int hexadecimal = 0xA;

        System.out.println("\nNumber systems:");
        System.out.println(decimal);
        System.out.println(binary);
        System.out.println(octal);
        System.out.println(hexadecimal);


        // =====================================================
        // UNDERSCORES IN NUMBERS
        // =====================================================

        /*
        Java allows underscores to make large numbers easier
        to read.

        Example:

            int population = 1_000_000;

        This is exactly the same as:

            int population = 1000000;

        The underscore has NO mathematical effect.

        It is only for readability.
        */

        int largeNumber = 1_000_000;

        System.out.println("\nUnderscore example:");
        System.out.println(largeNumber);


        // =====================================================
        // SCIENTIFIC NOTATION
        // =====================================================

        /*
        You can represent floating-point values using e/E.

            2.5e3

        means:

            2.5 × 10^3
            = 2500

        Example:

            double x = 2.5e3;
        */

        double scientific = 2.5e3;

        System.out.println("\nScientific notation:");
        System.out.println(scientific);


        // =====================================================
        // SPECIAL FLOATING-POINT VALUES
        // =====================================================

        /*
        Floating-point types can represent special values:

            Positive Infinity
            Negative Infinity
            NaN

        NaN means:

            Not a Number

        Example:

            double x = 0.0 / 0.0;

        produces NaN.
        */

        double nan = 0.0 / 0.0;
        double infinity = 10.0 / 0.0;

        System.out.println("\nSpecial floating values:");
        System.out.println("NaN = " + nan);
        System.out.println("Infinity = " + infinity);


        // =====================================================
        // DEFAULT VALUES
        // =====================================================

        /*
        IMPORTANT:

        Local variables do NOT automatically receive default
        values.

        Example:

            public static void main(String[] args) {
                int x;
                System.out.println(x);
            }

        ERROR because x was not initialized.

        However, instance/class variables receive default values.

        Primitive defaults:

            byte       -> 0
            short      -> 0
            int        -> 0
            long       -> 0L
            float      -> 0.0f
            double     -> 0.0d
            char       -> '\u0000'
            boolean    -> false

        Reference types:

            -> null
        */


        // =====================================================
        // FINAL REVISION
        // =====================================================

        /*
        =========================================================
                   WHAT SHOULD I USE WHEN?
        =========================================================

        Whole numbers:
            Usually use int.

        Very large whole numbers:
            Use long.

        Small whole numbers:
            byte / short when appropriate.

        Decimal numbers:
            Usually double.

        Less precision / memory:
            float.

        Single character:
            char.

        true/false:
            boolean.

        Text:
            String.

        =========================================================


        EASY MEMORY TRICK:

        INTEGER:
            byte -> short -> int -> long
              1      2       4       8 bytes

        DECIMAL:
            float -> double
              4        8 bytes

        CHARACTER:
            char -> 2 bytes

        LOGICAL:
            boolean -> true / false

        TEXT:
            String -> reference type

        =========================================================
        */
    }
}
