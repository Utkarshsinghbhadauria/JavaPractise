
/*
===============================================================================
                         JAVA STRINGS - MASTER REVISION
===============================================================================

WHAT IS A STRING?
-----------------

A String is a sequence of characters.

Examples:

    "Java"
    "Utkarsh"
    "Hello World"

String is NOT a primitive datatype.

It is a CLASS in Java.

    String name = "Utkarsh";

===============================================================================
STRING CREATION
===============================================================================

1. USING STRING LITERAL (Recommended)

    String s1 = "Java";

Stored in String Constant Pool (SCP).

-------------------------------------------------------------------------------

2. USING NEW KEYWORD

    String s2 = new String("Java");

Creates object in Heap memory.

===============================================================================
STRING CONSTANT POOL (SCP)
===============================================================================

Special memory area inside Heap.

Example:

    String s1 = "Java";
    String s2 = "Java";

Only ONE object created.

Both references point to same object.

    s1 ----\
            \
             ---> "Java"
            /
    s2 ----/

===============================================================================
== VS equals()
===============================================================================

==

Compares references (address).

equals()

Compares contents.

Example:

    String s1 = "Java";
    String s2 = "Java";

    s1 == s2          -> true
    s1.equals(s2)     -> true

-------------------------------------------------------------------------------

    String s1 = new String("Java");
    String s2 = new String("Java");

    s1 == s2          -> false
    s1.equals(s2)     -> true

INTERVIEW POINT:

    ==       -> Reference Comparison

    equals() -> Content Comparison

===============================================================================
STRINGS ARE IMMUTABLE
===============================================================================

Immutable = Cannot be changed.

Example:

    String s = "Java";

    s.concat(" Programming");

Original String remains unchanged.

Reason:

    concat() creates new String.

Correct:

    s = s.concat(" Programming");

===============================================================================
WHY STRINGS ARE IMMUTABLE?
===============================================================================

✔ Security
✔ Thread Safety
✔ String Pool optimization
✔ Performance

===============================================================================
COMMON STRING METHODS
===============================================================================

String s = "Java Programming";

length()

    s.length()

Output:

    16

-------------------------------------------------------------------------------

charAt(index)

    s.charAt(0)

Output:

    J

-------------------------------------------------------------------------------

substring(begin)

    s.substring(5)

Output:

    Programming

-------------------------------------------------------------------------------

substring(begin,end)

    s.substring(0,4)

Output:

    Java

-------------------------------------------------------------------------------

toUpperCase()

    JAVA PROGRAMMING

-------------------------------------------------------------------------------

toLowerCase()

    java programming

-------------------------------------------------------------------------------

contains()

    s.contains("Java")

Output:

    true

-------------------------------------------------------------------------------

startsWith()

    s.startsWith("Java")

Output:

    true

-------------------------------------------------------------------------------

endsWith()

    s.endsWith("ing")

Output:

    true

-------------------------------------------------------------------------------

indexOf()

    s.indexOf("P")

Output:

    5

-------------------------------------------------------------------------------

lastIndexOf()

Returns last occurrence.

-------------------------------------------------------------------------------

replace()

    "Java".replace('a','x')

Output:

    Jxvx

-------------------------------------------------------------------------------

trim()

Removes leading and trailing spaces.

    "  Java  ".trim()

Output:

    Java

-------------------------------------------------------------------------------

isEmpty()

    ""

returns true

-------------------------------------------------------------------------------

isBlank()

    "   "

returns true

===============================================================================
STRING COMPARISON
===============================================================================

equals()

Case-sensitive.

    "JAVA".equals("java")

false

-------------------------------------------------------------------------------

equalsIgnoreCase()

    "JAVA".equalsIgnoreCase("java")

true

-------------------------------------------------------------------------------

compareTo()

Lexicographical comparison.

    "ABC".compareTo("ABC") -> 0

    "ABC".compareTo("ABD") -> negative

    "ABD".compareTo("ABC") -> positive

===============================================================================
STRING SPLIT
===============================================================================

String s = "Java,C++,Python";

String arr[] = s.split(",");

Result:

    Java
    C++
    Python

===============================================================================
STRING JOIN
===============================================================================

String result =
    String.join("-","Java","C++","Python");

Output:

    Java-C++-Python

===============================================================================
STRING TO CHAR ARRAY
===============================================================================

String s = "Java";

char arr[] = s.toCharArray();

Output:

    J
    a
    v
    a

===============================================================================
CHAR ARRAY TO STRING
===============================================================================

char arr[] = {'J','a','v','a'};

String s = new String(arr);

===============================================================================
STRING TO INTEGER
===============================================================================

String s = "123";

int num = Integer.parseInt(s);

num = 123

===============================================================================
INTEGER TO STRING
===============================================================================

int x = 123;

String s = String.valueOf(x);

===============================================================================
STRINGBUILDER
===============================================================================

Strings are immutable.

Frequent modifications waste memory.

Use StringBuilder.

    StringBuilder sb =
        new StringBuilder("Java");

    sb.append(" Programming");

Output:

    Java Programming

Methods:

    append()
    insert()
    delete()
    reverse()
    replace()

Mutable = YES

Thread Safe = NO

Fast = YES

===============================================================================
STRINGBUFFER
===============================================================================

Same as StringBuilder

Difference:

Thread Safe = YES

Uses synchronization.

Slower than StringBuilder.

===============================================================================
STRING vs STRINGBUILDER vs STRINGBUFFER
===============================================================================

String

    Immutable
    Slow for modifications
    Thread Safe

StringBuilder

    Mutable
    Fast
    Not Thread Safe

StringBuffer

    Mutable
    Slower
    Thread Safe

===============================================================================
STRING INTERNING
===============================================================================

intern() places string into SCP.

Example:

    String s1 = new String("Java");

    String s2 = s1.intern();

Useful in memory optimization.

===============================================================================
COMMON MISTAKES
===============================================================================

Mistake #1

    if(str1 == str2)

Wrong for content comparison.

Use:

    str1.equals(str2)

-------------------------------------------------------------------------------

Mistake #2

Thinking concat changes original string.

Wrong.

Strings are immutable.

-------------------------------------------------------------------------------

Mistake #3

Accessing invalid index.

    s.charAt(10)

May throw:

    StringIndexOutOfBoundsException

-------------------------------------------------------------------------------

Mistake #4

Null String

    String s = null;

    s.length();

Throws:

    NullPointerException

-------------------------------------------------------------------------------

Mistake #5

Using compareTo() expecting boolean.

Wrong.

Returns:

    negative
    zero
    positive

===============================================================================
COMMON MISCONCEPTIONS
===============================================================================

❌ String is primitive

✔ String is a class

-------------------------------------------------------------------------------

❌ == compares content

✔ == compares references

-------------------------------------------------------------------------------

❌ Strings change after concat()

✔ New String object created

-------------------------------------------------------------------------------

❌ StringBuilder is immutable

✔ Mutable

-------------------------------------------------------------------------------

❌ StringBuilder is thread safe

✔ StringBuffer is thread safe

-------------------------------------------------------------------------------

❌ length() for arrays and strings same thing

Array:

    arr.length

String:

    str.length()

===============================================================================
INTERVIEW QUESTIONS
===============================================================================

Q. Why String is immutable?

Ans:
Security, Thread Safety, SCP optimization.

-------------------------------------------------------------------------------

Q. Difference between == and equals()?

Ans:

==       -> reference comparison

equals() -> content comparison

-------------------------------------------------------------------------------

Q. Difference between String and StringBuilder?

Ans:

String      -> immutable

StringBuilder -> mutable

-------------------------------------------------------------------------------

Q. Difference between StringBuilder and StringBuffer?

Ans:

StringBuilder -> faster, not thread safe

StringBuffer  -> thread safe

-------------------------------------------------------------------------------

Q. What is SCP?

Ans:

String Constant Pool.

Stores string literals.

===============================================================================
QUICK REVISION
===============================================================================

String = Class

String Literal:

    String s = "Java";

Heap Object:

    new String("Java");

==          -> Reference

equals()    -> Content

Immutable   -> Yes

length()    -> String Length

charAt()    -> Character

substring() -> Part of String

split()     -> Break String

replace()   -> Replace Text

trim()      -> Remove Spaces

StringBuilder -> Mutable + Fast

StringBuffer  -> Mutable + Thread Safe

Most Important:

1. SCP
2. == vs equals()
3. Immutability
4. StringBuilder
5. Common Methods

===============================================================================
*/
