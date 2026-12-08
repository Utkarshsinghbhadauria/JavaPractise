
/* 

===============================================================================
                JAVA BOILERPLATE + SCANNER MASTER REVISION
===============================================================================

WHAT IS A BOILERPLATE?
===============================================================================

Boilerplate = Basic code structure required to start a Java program.

Every Java program starts from a predefined structure.

Think of it as the "skeleton" of a Java program.

Basic Boilerplate:

    import java.util.Scanner;

    public class Main {

        public static void main(String[] args) {

        }
    }

===============================================================================
COMPLETE BOILERPLATE BREAKDOWN
===============================================================================


import java.util.Scanner;   // Imports Scanner class

public class Boilerplate {         // Class name (must match file name)

    public static void main(String[] args) {

        // Program execution starts from here

    }
}


===============================================================================
1. import java.util.Scanner;
===============================================================================

IMPORT
------

Used to bring classes/packages into current file.

Scanner class belongs to:

    java
      |
      util
      |
   Scanner

Without import:

    Scanner sc = new Scanner(System.in);

will give error.

Meaning:

"I want to use Scanner class from java.util package."

-------------------------------------------------------------------------------

java
|
|-- lang       (automatically imported)
|      |
|      |-- String
|      |-- System
|      |-- Math
|
|-- util
       |
       |-- Scanner
       |-- Arrays
       |-- ArrayList

===============================================================================
2. public class Main
===============================================================================

class
-----

A blueprint/template for creating objects.

Every Java program must be inside a class.

Example:

    public class Main

public
------

Means class is accessible from anywhere.

Main
----

Class name.

IMPORTANT:

File name must match public class name.

Example:

File Name:

    Main.java

Class Name:

    public class Main

If different:

Compilation Error

===============================================================================
3. public static void main(String[] args)
===============================================================================

This is the ENTRY POINT of Java Program.

Execution starts from main().

Without main():

Program cannot run.

-------------------------------------------------------------------------------

public
------

JVM must access main().

Therefore it is public.

-------------------------------------------------------------------------------

static
-------

JVM calls main() without creating object.

Therefore main() must be static.

-------------------------------------------------------------------------------

void
-----

Returns nothing.

main() does not return value.

-------------------------------------------------------------------------------

main
-----

Special method name recognized by JVM.

-------------------------------------------------------------------------------

String[] args
-------------

Command line arguments.

Example:

java Main hello world

args[0] = hello
args[1] = world

===============================================================================
4. SYSTEM.OUT.PRINTLN()
===============================================================================

Used to print output.

Example:

System.out.println("Hello");

Breakdown:

System
  |
  |--> out
          |
          |--> println()

System
------

Predefined class.

out
---

Standard output stream (monitor/screen).

println()
---------

Prints and moves cursor to next line.

-------------------------------------------------------------------------------

print()

Does NOT move to next line.

Example:

System.out.print("A");
System.out.print("B");

Output:

AB

-------------------------------------------------------------------------------

println()

Example:

System.out.println("A");
System.out.println("B");

Output:

A
B

===============================================================================
SCANNER CLASS
===============================================================================

WHAT IS SCANNER?
-------------------------------------------------------------------------------

Scanner is a predefined class used to take input from user.

Package:

java.util.Scanner

===============================================================================
SCANNER OBJECT CREATION
===============================================================================

Most Important Line:

    Scanner sc = new Scanner(System.in);

Let's break it word by word.

-------------------------------------------------------------------------------

Scanner
--------

Class name.

Blueprint provided by Java.

-------------------------------------------------------------------------------

sc
---

Reference variable.

You can use any name:

    Scanner input

    Scanner obj

    Scanner scanner

Common convention:

    sc

-------------------------------------------------------------------------------

=
---

Assignment operator.

Stores reference into variable.

-------------------------------------------------------------------------------

new
---

Creates object in memory (Heap).

Whenever new is used:

Object is created.

-------------------------------------------------------------------------------

Scanner()
---------

Constructor.

Used to initialize Scanner object.

-------------------------------------------------------------------------------

System.in
---------

Standard input stream.

Usually keyboard.

Meaning:

"Take input from keyboard."

-------------------------------------------------------------------------------

COMPLETE MEANING

Scanner sc = new Scanner(System.in);

Step 1:

Create Scanner object

        new Scanner(System.in)

Step 2:

Store reference inside variable

        sc

Step 3:

Use scanner to read keyboard input

===============================================================================
MEMORY VIEW
===============================================================================

Stack Memory                    Heap Memory

sc -----------------------> Scanner Object
                                   |
                                   |
                                System.in
                                   |
                               Keyboard

===============================================================================
TAKING INTEGER INPUT
===============================================================================

Scanner sc = new Scanner(System.in);

int age = sc.nextInt();

User enters:

25

age = 25

===============================================================================
TAKING LONG INPUT
===============================================================================

long num = sc.nextLong();

===============================================================================
TAKING FLOAT INPUT
===============================================================================

float salary = sc.nextFloat();

===============================================================================
TAKING DOUBLE INPUT
===============================================================================

double pi = sc.nextDouble();

===============================================================================
TAKING BOOLEAN INPUT
===============================================================================

boolean flag = sc.nextBoolean();

Input:

true

false

===============================================================================
TAKING SINGLE WORD STRING
===============================================================================

String name = sc.next();

Input:

Utkarsh

Output:

Utkarsh

-------------------------------------------------------------------------------

Input:

Utkarsh Bhadauria

Output:

Utkarsh

Reason:

next() reads only ONE WORD.

Stops at space.

===============================================================================
TAKING COMPLETE LINE
===============================================================================

String fullName = sc.nextLine();

Input:

Utkarsh Bhadauria

Output:

Utkarsh Bhadauria

Reads entire line.

===============================================================================
SCANNER METHODS SUMMARY
===============================================================================

nextByte()      -> byte

nextShort()     -> short

nextInt()       -> int

nextLong()      -> long

nextFloat()     -> float

nextDouble()    -> double

nextBoolean()   -> boolean

next()          -> one word

nextLine()      -> complete line

===============================================================================
COMMON MISTAKES
===============================================================================

Mistake #1

Using next() for full name

Input:

Utkarsh Bhadauria

Output:

Utkarsh

Reason:

next() stops at space.

Use:

nextLine()

-------------------------------------------------------------------------------

Mistake #2

InputMismatchException

int age = sc.nextInt();

User enters:

abc

Error occurs.

Reason:

Expected integer.

-------------------------------------------------------------------------------

Mistake #3

Mixing nextInt() and nextLine()

int age = sc.nextInt();

String name = sc.nextLine();

Problem:

name becomes empty.

Reason:

nextInt() leaves newline character.

Fix:

int age = sc.nextInt();
sc.nextLine();

String name = sc.nextLine();

===============================================================================
SCANNER CLOSE
===============================================================================

sc.close();

Used to release resources.

Generally called at end of program.

Example:

Scanner sc = new Scanner(System.in);

 code

sc.close();

===============================================================================
INTERVIEW QUESTIONS
===============================================================================

Q. Which package contains Scanner?

Ans:

java.util

-------------------------------------------------------------------------------

Q. Why import Scanner?

Ans:

Because Scanner belongs to java.util package.

-------------------------------------------------------------------------------

Q. Difference between next() and nextLine()?

Ans:

next()
    -> one word

nextLine()
    -> complete line

-------------------------------------------------------------------------------

Q. What does System.in represent?

Ans:

Keyboard input stream.

-------------------------------------------------------------------------------

Q. Why use new Scanner(System.in)?

Ans:

Creates Scanner object connected to keyboard.

-------------------------------------------------------------------------------

Q. Why close Scanner?

Ans:

To release resources.

===============================================================================
QUICK REVISION
===============================================================================

Java Program Starts From:

    main()

Scanner Import:

    import java.util.Scanner;

Scanner Object:

    Scanner sc = new Scanner(System.in);

nextInt()       -> int

nextLong()      -> long

nextFloat()     -> float

nextDouble()    -> double

nextBoolean()   -> boolean

next()          -> one word

nextLine()      -> full line

System.in       -> keyboard input

new             -> creates object

sc.close()      -> release resources

File Name == Public Class Name

Execution starts from main()

===============================================================================

*/