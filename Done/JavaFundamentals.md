/*
===============================================================================
                    JAVA FUNDAMENTALS - COMPLETE REVISION FILE
===============================================================================

TOPICS COVERED:

1. Why Java?
2. Java vs C vs C++
3. JDK
4. JRE
5. JVM
6. JDK vs JRE vs JVM
7. Java source code
8. Compilation
9. Bytecode
10. JVM execution
11. Interpreter
12. JIT Compiler
13. Platform independence
14. "Write Once, Run Anywhere"
15. Java program execution flow
16. Important Java terms
17. Quick revision tables

===============================================================================
*/


/*
===============================================================================
1. WHY DO WE NEED JAVA IF C AND C++ ALREADY EXIST?
===============================================================================

Before Java, languages like C and C++ were already widely used.

C:
    - Very fast
    - Close to hardware
    - Used for operating systems, embedded systems, etc.
    - Gives programmers a lot of control over memory

C++:
    - Built on C
    - Supports Object-Oriented Programming
    - Very fast
    - Used in games, system software, high-performance applications, etc.


So why was Java created?

Java was designed to make application development easier while providing:

    - Object-oriented programming
    - Automatic memory management
    - Better portability
    - Stronger runtime checks
    - A large standard library
    - Network support
    - Multithreading
    - Security features


===============================================================================
JAVA'S MAIN IDEA
===============================================================================

The famous idea associated with Java is:

        "Write Once, Run Anywhere"

Meaning:

    Write Java code once
            ↓
    Compile it into bytecode
            ↓
    Run that bytecode on a JVM


The JVM for each operating system handles the OS-specific part.

Example:

                    Java Source Code
                           |
                           v
                    Java Compiler
                           |
                           v
                        Bytecode
                      (.class file)
                           |
             +-------------+-------------+
             |             |             |
             v             v             v
          JVM Windows   JVM Linux    JVM macOS
             |             |             |
             v             v             v
        Windows OS     Linux OS     macOS


The same bytecode can generally run on all platforms that provide
a compatible JVM.

===============================================================================
*/


/*
===============================================================================
2. JAVA vs C vs C++
===============================================================================

                         C          C++             Java
---------------------------------------------------------------------------
Paradigm             Procedural   Multi-paradigm   Object-oriented +
                                                    multi-paradigm features

Compilation          Native       Native           Bytecode

Execution            Direct       Direct           JVM

Platform             Platform     Platform         Platform independent
dependent            dependent    dependent        through JVM

Memory management    Manual       Manual           Automatic GC

Pointers             Yes          Yes              No direct pointer
                                                    arithmetic

Garbage Collection   No           No               Yes

Operator overloading No           Yes              Limited / not supported
                                                    for user-defined classes

Multiple inheritance Yes          Yes              No class multiple
                                                    inheritance

Templates            No           Yes              Generics

Preprocessor         Yes          Yes              No traditional
                                                    preprocessor

Primary use          Systems      Systems, games,  Enterprise applications,
                     programming  high-performance backend, Android legacy,
                                  applications    large applications


IMPORTANT:

"Java is slower than C/C++" is an oversimplification.

Modern Java uses:

    Interpreter
        +
    JIT (Just-In-Time) compilation
        +
    JVM optimizations

So frequently executed Java code can become highly optimized native
machine code.

C/C++ still generally gives more direct control over hardware and memory.

===============================================================================
*/


/*
===============================================================================
3. WHAT IS JDK?
===============================================================================

JDK = Java Development Kit


Think:

    JDK = Everything required to DEVELOP Java applications.


If you want to WRITE and COMPILE Java programs, you need a JDK.


JDK contains important tools such as:

    javac       -> Java compiler
    java        -> Launches Java applications
    javadoc     -> Generates documentation
    jar         -> Creates/manages JAR files
    jdb         -> Java debugger
    jshell      -> Java interactive shell


Most importantly:

    JDK contains the tools needed for development.

===============================================================================

EXAMPLE:

Suppose you create:

    Main.java

You compile it using:

    javac Main.java

The javac command comes from the JDK.

It produces:

    Main.class


So:

    JDK
     |
     +---- javac
     +---- java
     +---- jar
     +---- javadoc
     +---- debugger
     +---- other development tools

===============================================================================
*/


/*
===============================================================================
4. WHAT IS JRE?
===============================================================================

JRE = Java Runtime Environment


Think:

    JRE = Environment required to RUN Java applications.


Conceptually:

    JRE
     |
     +---- JVM
     |
     +---- Java runtime libraries
     |
     +---- Supporting runtime components


The JRE is about RUNNING Java programs rather than developing them.


IMPORTANT MODERN JAVA NOTE:

For modern Java releases, Oracle/OpenJDK distributions generally do not
provide a separate JRE download in the same way older Java versions did.

So you may hear:

    JDK
    JVM

more commonly than:

    separately installed JRE


For learning the architecture, however, the traditional relationship is:

    JDK = Development environment
    JRE = Runtime environment
    JVM = Virtual machine that executes Java bytecode


===============================================================================
*/


/*
===============================================================================
5. WHAT IS JVM?
===============================================================================

JVM = Java Virtual Machine


This is one of the MOST IMPORTANT concepts in Java.


JVM is the component that executes Java bytecode.


Suppose we write:

    int x = 10;


Java compiler converts Java source code into bytecode.

The JVM then executes that bytecode.


Flow:

    Main.java
        |
        | javac
        v
    Main.class
        |
        | JVM
        v
    Machine-specific execution


===============================================================================

WHY IS IT CALLED "VIRTUAL" MACHINE?

Because it behaves like a machine from the program's point of view.

The Java program does not directly need to know whether it is running on:

    Windows
    Linux
    macOS
    etc.


The JVM provides the execution environment.


===============================================================================
*/


/*
===============================================================================
6. JVM IS NOT THE SAME ON EVERY OPERATING SYSTEM
===============================================================================

This is a VERY important concept.

Java bytecode is platform independent.

The JVM implementation is platform specific.


For example:

    Windows
        |
        v
    Windows JVM


    Linux
        |
        v
    Linux JVM


    macOS
        |
        v
    macOS JVM


The Java bytecode can remain the same.


Therefore:

        Java source code
              ↓
           bytecode
              ↓
       +------+------+
       |             |
    Windows JVM   Linux JVM
       |             |
    Windows       Linux


This is one of the main reasons Java is portable.


===============================================================================
*/


/*
===============================================================================
7. JAVA SOURCE CODE
===============================================================================

When we write:

*/

public class JavaFundamentals{
    public static void main(String[] args) {
        System.out.println("Hello Java");
    }
}


/*
The file is:

    Hello.java


This is called:

    Source code
    or
    Java source code


Humans write and understand source code.

The computer's processor does NOT directly execute this Java source code.


===============================================================================
*/


/*
===============================================================================
8. WHAT HAPPENS WHEN WE COMPILE JAVA?
===============================================================================

Suppose we have:

    Hello.java


We execute:

    javac Hello.java


Here:

    javac
        |
        v
    Java Compiler


The compiler checks the source code and converts it into:

    Hello.class


The .class file contains:

    BYTECODE


===============================================================================

Flow:

    Hello.java
        |
        | javac
        v
    Hello.class
        |
        v
     Bytecode


===============================================================================
*/


/*
===============================================================================
9. WHAT IS BYTECODE?
===============================================================================

Bytecode is the intermediate instruction format generated by the Java compiler.

It is stored inside .class files.


Example:

    Hello.java
         ↓
    Java compiler
         ↓
    Hello.class
         ↓
    Bytecode


Bytecode is NOT the same thing as machine code.


This distinction is extremely important.


SOURCE CODE
    ↓
    Human-readable Java code


BYTECODE
    ↓
    Intermediate instructions for JVM


MACHINE CODE
    ↓
    Instructions executed by the CPU


===============================================================================
*/


/*
===============================================================================
10. MACHINE CODE vs BYTECODE
===============================================================================

Machine code:

    - CPU-specific
    - Directly executable by a particular processor architecture
    - Example architectures include x86-64 and ARM64


Bytecode:

    - Generated by Java compiler
    - Designed for JVM
    - Not directly the same as CPU machine code
    - JVM converts/executes it for the target platform


Therefore:

    Java source
        ↓
    Bytecode
        ↓
    JVM
        ↓
    Machine-specific execution


===============================================================================
*/


/*
===============================================================================
11. IS JAVA COMPILED OR INTERPRETED?
===============================================================================

ANSWER:

    Java uses BOTH compilation and interpretation/JIT compilation.


This is an important interview question.


Traditional simplified explanation:

    Java source code
          ↓
       Compiler
          ↓
       Bytecode
          ↓
      Interpreter
          ↓
    Machine execution


Modern JVM:

    Java source code
          ↓
       javac
          ↓
       Bytecode
          ↓
    JVM execution
       /       \
Interpreter    JIT Compiler
       \       /
        Execution


===============================================================================
*/


/*
===============================================================================
12. WHAT IS AN INTERPRETER?
===============================================================================

An interpreter executes bytecode instructions during program execution.

Conceptually:

    Bytecode
       ↓
    Interpreter
       ↓
    Execute


The interpreter can start executing code quickly.

However, repeatedly interpreting the same "hot" code can be less efficient
than executing optimized native machine code.


This is where JIT becomes important.


===============================================================================
*/


/*
===============================================================================
13. WHAT IS JIT?
===============================================================================

JIT = Just-In-Time Compiler


JIT is part of the JVM execution system.


Its basic idea:

    Identify frequently executed ("hot") code
             ↓
    Compile/optimize it into native machine code
             ↓
    Reuse the optimized code


Conceptually:

              Bytecode
                 |
                 v
             JVM starts
                 |
         +-------+-------+
         |               |
         v               v
    Interpreter       JIT compiler
                         |
                         v
                  Native machine code
                         |
                         v
                       CPU


This allows Java to achieve strong runtime performance.


===============================================================================
*/


/*
===============================================================================
14. WHY DOES JAVA USE BYTECODE?
===============================================================================

If Java directly generated machine code for only one OS/CPU, portability
would be reduced.

Instead:

    Java compiler
          ↓
       Bytecode
          ↓
    JVM handles platform-specific execution


This provides a separation between:

    Java program
        and
    Operating system / CPU


===============================================================================
*/


/*
===============================================================================
15. WHAT DOES "WRITE ONCE, RUN ANYWHERE" ACTUALLY MEAN?
===============================================================================

It does NOT mean:

    "Java source code magically runs everywhere."


More accurately:

    Write Java source code
            ↓
       Compile to bytecode
            ↓
    Run bytecode on a compatible JVM


The JVM is platform-specific.


So:

    SAME BYTECODE
         ↓
    Different JVM implementations
         ↓
    Different operating systems


===============================================================================
*/


/*
===============================================================================
16. COMPLETE JAVA EXECUTION FLOW
===============================================================================


             JAVA PROGRAMMER
                    |
                    v
              Hello.java
             Source Code
                    |
                    |
                  javac
                    |
                    v
              Hello.class
                 Bytecode
                    |
                    v
                   JVM
                    |
          +---------+---------+
          |                   |
          v                   v
     Interpreter          JIT Compiler
                              |
                              v
                   Native Machine Code
                              |
                              v
                             CPU
                              |
                              v
                            Output


This is the most important diagram to remember.


===============================================================================
*/


/*
===============================================================================
17. JDK vs JRE vs JVM
===============================================================================


                    JDK
                     |
          +----------+----------+
          |                     |
          v                     v
        Tools                  Runtime
                                |
                                v
                               JVM
                                |
                                v
                       Executes bytecode


TRADITIONAL CONCEPTUAL MODEL:

    JDK
     |
     └── JRE
          |
          └── JVM


JDK:
    Used for DEVELOPMENT.


JRE:
    Used as the RUNTIME ENVIRONMENT.


JVM:
    Executes Java BYTECODE.


===============================================================================
*/


/*
===============================================================================
18. EASY WAY TO REMEMBER JDK / JRE / JVM
===============================================================================


JDK = DEVELOP
JRE = RUN
JVM = EXECUTE BYTECODE


Think about building a house:

    JDK = Complete construction toolkit
    JRE = Environment needed to use the finished house
    JVM = The actual engine/system that executes the Java program


Another shortcut:

    JDK = JRE + Development Tools

    JRE = JVM + Runtime Components

Therefore conceptually:

    JDK
     ↓
    JRE
     ↓
    JVM


IMPORTANT:
Modern JDK distributions/package layouts have evolved, so don't interpret
the old "JDK contains a separately installable JRE" diagram too literally.
For conceptual learning, the relationship above is still useful.


===============================================================================
*/


/*
===============================================================================
19. WHAT HAPPENS WHEN YOU TYPE:
===============================================================================

    javac Main.java


The operating system runs the Java compiler from your JDK.

Compiler:

    1. Reads Main.java
    2. Checks syntax
    3. Performs semantic/type checks
    4. Generates bytecode
    5. Creates Main.class


Then:

    java Main


launches the Java runtime/JVM.

The JVM:

    1. Loads the class
    2. Verifies bytecode
    3. Initializes classes as required
    4. Executes the program
    5. Uses interpretation/JIT compilation as appropriate


===============================================================================
*/


/*
===============================================================================
20. WHAT IS CLASS LOADING?
===============================================================================

Before a class can execute, the JVM needs to load it.

For example:

    java Main


The JVM loads:

    Main.class


The JVM's class-loading mechanism is responsible for finding and loading
class definitions when required.


Simplified:

    Main.class
        ↓
    Class Loader
        ↓
    JVM memory/runtime
        ↓
    Execution


===============================================================================
*/


/*
===============================================================================
21. JVM MEMORY - BASIC IDEA
===============================================================================

The JVM manages several runtime memory areas.

Important ones for beginners:

    1. Heap
    2. Stack
    3. Method Area / Metaspace
    4. PC Register
    5. Native Method Stack


HEAP:
    Objects and arrays are generally allocated here.

STACK:
    Each thread has its own stack.

    Local variables and method call information are associated
    with stack frames.

Example:

    int x = 10;


METASPACE:
    Modern HotSpot JVMs store class metadata in Metaspace.


You don't need to memorize every detail initially.

For now remember:

    Objects → generally Heap
    Method calls/local variables → Stack frames


===============================================================================
*/


/*
===============================================================================
22. GARBAGE COLLECTION
===============================================================================

Java provides automatic memory management through Garbage Collection (GC).


In C/C++:

    Programmer may explicitly manage dynamically allocated memory.

In Java:

    JVM's garbage collector identifies objects that are no longer
    reachable and can reclaim their memory.


Example:

    Student s = new Student();

Later:

    s = null;


If the object has no remaining reachable references, it may eventually
become eligible for garbage collection.


IMPORTANT:

    Eligible for GC

does NOT mean:

    "GC immediately deletes it."


The JVM decides when and how garbage collection occurs.


===============================================================================
*/


/*
===============================================================================
23. WHY JAVA IS CONSIDERED EASIER THAN C/C++ IN MANY AREAS
===============================================================================

Java removes or reduces several sources of complexity:

    - Manual memory management
    - Pointer arithmetic
    - Header-file/preprocessor complexity
    - Platform-specific native compilation for ordinary Java applications
    - Some forms of memory-related bugs


But Java is NOT "easy" in every sense.

Large Java applications can still involve:

    - Complex concurrency
    - Memory management concepts
    - JVM tuning
    - Distributed systems
    - Framework complexity
    - Design patterns
    - Multithreading
    - Performance optimization


===============================================================================
*/


/*
===============================================================================
24. WHY JAVA IS STILL USED
===============================================================================

Java remains popular for:

    Backend development
    Enterprise applications
    Banking/financial systems
    Large-scale distributed systems
    Web applications
    Cloud applications
    Android development historically and still in existing ecosystems
    Testing/automation
    Big-data ecosystems


Important Java ecosystem technologies include:

    Spring
    Spring Boot
    Hibernate
    Maven
    Gradle
    JUnit
    TestNG


===============================================================================
*/


/*
===============================================================================
25. IMPORTANT JAVA FEATURES
===============================================================================

1. Object-Oriented

    Classes
    Objects
    Inheritance
    Polymorphism
    Encapsulation
    Abstraction


2. Platform Independent

    Bytecode + JVM


3. Automatic Memory Management

    Garbage Collection


4. Strongly Typed

    Variables have declared types.

        int x = 10;

    Java performs type checking during compilation and runtime
    checks where applicable.


5. Multithreading Support

    Java provides built-in concurrency APIs.


6. Exception Handling

    Example:

        try
        catch
        finally


7. Rich Standard Library

    Collections
    I/O
    Networking
    Concurrency
    Date/Time
    Utilities


8. Security Features

    Java has extensive runtime and library security mechanisms.


9. Large Ecosystem

    Huge number of libraries, frameworks, tools, and developers.


===============================================================================
*/


/*
===============================================================================
26. COMMON MISCONCEPTIONS
===============================================================================


MISCONCEPTION 1:

    "JVM is Java."

WRONG.

    Java = programming language/ecosystem
    JVM = virtual machine that executes Java bytecode


---------------------------------------------------------------

MISCONCEPTION 2:

    "JDK and JVM are the same."

WRONG.

    JDK = development kit
    JVM = execution engine/environment component


---------------------------------------------------------------

MISCONCEPTION 3:

    "Java source code is directly executed by CPU."

WRONG.

    Source → Bytecode → JVM → Native execution


---------------------------------------------------------------

MISCONCEPTION 4:

    "Java is completely interpreted."

OUTDATED/INCOMPLETE.

Modern JVMs use:

    Interpreter + JIT compilation + runtime optimizations


---------------------------------------------------------------

MISCONCEPTION 5:

    "Bytecode is machine code."

WRONG.

Bytecode is an intermediate representation designed for JVM execution.


---------------------------------------------------------------

MISCONCEPTION 6:

    "Java is 100% platform independent."

More accurate:

    Java bytecode is designed to be portable,
    provided a compatible JVM/runtime exists for the target platform.

The JVM itself is platform-specific.


===============================================================================
*/


/*
===============================================================================
27. JAVA COMMANDS YOU SHOULD KNOW
===============================================================================


Compile:

    javac Main.java


Run:

    java Main


Check Java version:

    java -version


Check compiler version:

    javac -version


Open JShell:

    jshell


Compile:

    .java
      |
      v
    .class


Run:

    .class
      |
      v
    JVM


===============================================================================
*/


/*
===============================================================================
28. COMPLETE COMMAND-LINE EXAMPLE
===============================================================================

Suppose your file is:

    Main.java


SOURCE:

    public class Main {
        public static void main(String[] args) {
            System.out.println("Hello");
        }
    }


STEP 1:

    javac Main.java


Output:

    Main.class


STEP 2:

    java Main


Output:

    Hello


Notice:

    javac Main.java

uses the compiler.


While:

    java Main

launches the program.


===============================================================================
*/


/*
===============================================================================
29. FINAL MASTER DIAGRAM
===============================================================================


                         JAVA DEVELOPMENT
                                |
                                v
                         Main.java
                         Source Code
                                |
                                |
                              javac
                                |
                                v
                         Main.class
                            Bytecode
                                |
                                v
                               JVM
                                |
                   +------------+------------+
                   |                         |
                   v                         v
              Interpreter               JIT Compiler
                                             |
                                             v
                                  Native Machine Code
                                             |
                                             v
                                            CPU
                                             |
                                             v
                                           Output


TOOLS:

    JDK
     |
     +-- javac
     +-- java
     +-- jar
     +-- javadoc
     +-- debugger
     +-- other tools


RUNTIME CONCEPT:

    JRE (traditional conceptual model)
     |
     +-- JVM
     +-- runtime libraries/components


CORE RELATIONSHIP:

    JDK → DEVELOPMENT
    JRE → RUNTIME
    JVM → BYTECODE EXECUTION


===============================================================================
*/


/*
===============================================================================
30. ONE-MINUTE INTERVIEW REVISION
===============================================================================


Q: What is JDK?

A:
    Java Development Kit. It provides tools required to develop,
    compile, package, debug, and run Java applications.


Q: What is JRE?

A:
    Java Runtime Environment. Traditionally, it represents the runtime
    environment required to run Java applications, including the JVM
    and runtime components. Modern Java distributions generally focus
    on shipping JDKs rather than a separate JRE package.


Q: What is JVM?

A:
    Java Virtual Machine. It loads, verifies, and executes Java bytecode.


Q: Is Java compiled or interpreted?

A:
    Both. Java source code is compiled into bytecode, and the JVM can
    interpret bytecode and use JIT compilation to generate optimized
    native machine code.


Q: Why is Java platform independent?

A:
    Java source code is compiled into platform-neutral bytecode, and
    compatible JVM implementations exist for different platforms.


Q: Is JVM platform independent?

A:
    No. JVM implementations are platform-specific.


Q: What is bytecode?

A:
    Intermediate instructions stored in .class files and designed
    for execution by the JVM.


Q: What is JIT?

A:
    Just-In-Time compiler. It compiles frequently executed bytecode
    into optimized native machine code during runtime.


Q: Why Java instead of C/C++?

A:
    Java provides portability through the JVM, automatic memory
    management, rich libraries, strong runtime ecosystem, and
    productivity advantages, while still offering good performance.


===============================================================================
31. THE 4 LINES YOU SHOULD REMEMBER
===============================================================================


        JAVA SOURCE CODE
              ↓
           javac
              ↓
           BYTECODE
              ↓
             JVM
              ↓
       MACHINE EXECUTION


And:

        JDK = DEVELOP
        JRE = RUN
        JVM = EXECUTE BYTECODE


===============================================================================
                              END
===============================================================================
*/