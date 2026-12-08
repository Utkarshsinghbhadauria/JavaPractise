# JAVA VARIABLES, DATA TYPES & NAMING CONVENTIONS
## Complete Revision Notes

---

# 1. WHAT IS A VARIABLE?

A variable is a named memory location used to store data.

Example:

```java
int age = 23;
String name = "Utkarsh";
double salary = 50000.50;
```

Here:
- `int` = Data type
- `age` = Variable name
- `23` = Value

## Variable Declaration

Creating a variable by specifying its data type and name.

```java
int age;
```

## Variable Initialization

Assigning a value to a variable for the first time.

```java
age = 23;
```

## Declaration + Initialization Together

```java
int age = 23;
```

## Reassignment

Changing the value of an already declared variable.

```java
int age = 23;
age = 25;
```

IMPORTANT:
- Declaration tells Java what type of data the variable stores.
- Initialization gives the variable its first value.
- Reassignment changes its existing value.

---

# 2. TYPES OF DATA TYPES IN JAVA

Java data types are divided into TWO categories:

1. Primitive Data Types
2. Non-Primitive (Reference) Data Types

## A. PRIMITIVE DATA TYPES

Java has exactly 8 primitive data types.

| Data Type | Size | Description | Example |
|---|---:|---|---|
| byte | 1 byte | Small integer | `byte x = 10;` |
| short | 2 bytes | Short integer | `short x = 1000;` |
| int | 4 bytes | Integer | `int x = 100;` |
| long | 8 bytes | Large integer | `long x = 100000L;` |
| float | 4 bytes | Decimal number | `float x = 10.5f;` |
| double | 8 bytes | More precise decimal | `double x = 10.55;` |
| char | 2 bytes | Single UTF-16 code unit | `char x = 'A';` |
| boolean | JVM-dependent representation | True or false | `boolean x = true;` |

IMPORTANT POINTS:

1. `int` is the default type for integer literals.

```java
int number = 100;
```

2. `double` is the default type for decimal literals.

```java
double price = 99.99;
```

3. Use `L` for long literals when necessary.

```java
long population = 10000000000L;
```

4. Use `f` or `F` for float literals.

```java
float percentage = 85.5f;
```

5. A char uses single quotes.

```java
char grade = 'A';
```

6. A String uses double quotes.

```java
String name = "Java";
```

7. Boolean stores only:

```java
true
false
```

NOTE: Boolean does not store 0 and 1 like an integer.

## B. NON-PRIMITIVE / REFERENCE DATA TYPES

Reference types store references to objects rather than directly storing primitive values.

Examples:

### 1. String

```java
String name = "Utkarsh";
```

### 2. Array

```java
int[] numbers = {10, 20, 30};
```

### 3. Class

```java
class Student {
    int age;
}

Student s = new Student();
```

### 4. Interface

```java
interface Animal {
    void sound();
}
```

An interface type can be used to declare a reference variable.

### 5. Enum

```java
enum Day {
    MONDAY, TUESDAY, WEDNESDAY
}

Day today = Day.MONDAY;
```

### 6. Record

```java
record Student(String name, int age) {}

Student s = new Student("Rahul", 22);
```

IMPORTANT DIFFERENCE:

| Primitive | Reference |
|---|---|
| 8 primitive types | Many reference types |
| Stores primitive values | Stores object references |
| Cannot be null | Can be null |
| Has no methods | Can access methods through objects |
| Examples: int, char | Examples: String, arrays, classes |

---

# 3. TYPES OF VARIABLES IN JAVA

There are mainly THREE types of variables based on where they are declared.

## A. LOCAL VARIABLES

A variable declared inside a method, constructor or block.

Example:

```java
class Student {

    void display() {

        int age = 22;  // Local variable

        System.out.println(age);
    }
}
```

Characteristics:

1. Declared inside a method, constructor or block.
2. Must be initialized before use.
3. No automatic default value.
4. Scope is limited to the block in which they are declared.
5. Created when the relevant execution reaches their declaration.
6. They are not automatically initialized to zero or null.

Example:

```java
public class Main {

    public static void main(String[] args) {

        int x;

        // System.out.println(x); // ERROR

        x = 10;

        System.out.println(x); // 10
    }
}
```

## B. INSTANCE VARIABLES

Variables declared inside a class but outside methods, constructors and blocks, without the `static` keyword.

Example:

```java
class Student {

    int age;
    String name;

    void display() {
        System.out.println(age);
        System.out.println(name);
    }
}
```

Characteristics:

1. Declared inside a class.
2. Outside methods and constructors.
3. Every object gets its own instance variables.
4. Automatically receive default values.
5. Their lifetime is associated with the object.

Example:

```java
class Student {

    int age;
}

public class Main {

    public static void main(String[] args) {

        Student s1 = new Student();
        Student s2 = new Student();

        s1.age = 20;
        s2.age = 25;

        System.out.println(s1.age); // 20
        System.out.println(s2.age); // 25
    }
}
```

Notice:
- s1 has its own age.
- s2 has its own age.
- Changing one does not change the other.

## C. STATIC VARIABLES (CLASS VARIABLES)

A variable declared inside a class using the `static` keyword.

Example:

```java
class Student {

    static String college = "MP Engineering College";

    int age;
}
```

Characteristics:

1. Declared using `static`.
2. Belongs to the class rather than individual objects.
3. Only one shared class variable exists per class and class loader.
4. Shared among all objects of that class.
5. Gets a default value if not explicitly initialized.

Example:

```java
class Student {

    static String college = "MPEC";
}

public class Main {

    public static void main(String[] args) {

        Student s1 = new Student();
        Student s2 = new Student();

        System.out.println(s1.college);
        System.out.println(s2.college);

        Student.college = "IIT";

        System.out.println(s1.college); // IIT
        System.out.println(s2.college); // IIT
    }
}
```

BEST PRACTICE:

Access static variables using the class name.

```java
Student.college;
```

---

# 4. QUICK DIFFERENCE BETWEEN THREE VARIABLES

| Feature | Local | Instance | Static |
|---|---|---|---|
| Declared | Inside method/block | Inside class | Inside class with static |
| Belongs to | Block/method execution | Object | Class |
| Default value | No | Yes | Yes |
| Memory association | Local execution frame | Object storage | Class-level storage |
| Shared among objects | No | No | Yes |
| Access | Within scope | Through object or class code | Through class name |

## DEFAULT VALUES IN JAVA

Instance and static variables automatically get default values.

| Data Type | Default Value |
|---|---|
| byte | 0 |
| short | 0 |
| int | 0 |
| long | 0L |
| float | 0.0f |
| double | 0.0d |
| char | '\u0000' |
| boolean | false |
| Reference types | null |

IMPORTANT:

Local variables do NOT receive automatic default values.

---

# 5. OTHER VARIABLE-RELATED TERMS

## A. PARAMETERS

Variables declared in a method or constructor definition.

```java
class Calculator {

    int add(int a, int b) {

        return a + b;
    }
}
```

Here:
- `a` and `b` are parameters.
- Values passed during the method call are arguments.

```java
Calculator c = new Calculator();

c.add(10, 20);
```

Here, `10` and `20` are arguments.

## B. FINAL VARIABLES

A variable declared with `final` cannot be reassigned after initialization.

```java
final int AGE = 23;

// AGE = 25; // ERROR
```

IMPORTANT:

`final` prevents reassignment of the variable. If it is an object reference, the object's internal state may still be changed.

Example:

```java
final StringBuilder sb = new StringBuilder("Hello");

sb.append(" Java");  // Allowed

// sb = new StringBuilder("World"); // ERROR
```

---

# 6. NAMING CONVENTIONS IN JAVA

Naming conventions are standard practices used to give meaningful names to classes, variables, methods and other identifiers.

Java naming conventions are NOT compulsory compiler rules, but following them is considered good programming practice.

## A. VARIABLE NAMING: camelCase

The first word starts with a lowercase letter.

Every subsequent word starts with an uppercase letter.

Examples:

```java
int age;
int studentAge;
double accountBalance;
String firstName;
int totalMarks;
```

Correct:

```java
studentName
totalPrice
employeeSalary
```

Avoid:

```java
StudentName
student_name
STUDENTNAME
```

## B. CLASS NAMING: PascalCase

Every word starts with an uppercase letter.

Examples:

```java
class Student {}
class EmployeeDetails {}
class BankAccount {}
class Calculator {}
```

## C. METHOD NAMING: camelCase

Methods generally start with a lowercase letter.

Examples:

```java
void displayDetails() {}

void calculateSalary() {}

int getAge() {}

void printResult() {}
```

## D. CONSTANT NAMING: UPPER_SNAKE_CASE

Constants generally use uppercase letters with underscores separating words.

Usually declared using `static final`.

Examples:

```java
static final int MAX_VALUE = 100;

static final double PI = 3.14159;

static final String COLLEGE_NAME = "MPEC";
```

## E. INTERFACE NAMING: PascalCase

Examples:

```java
interface Runnable {}

interface Animal {}

interface PaymentProcessor {}
```

## F. ENUM NAMING: PascalCase

Enum constants generally use UPPER_SNAKE_CASE.

Example:

```java
enum Direction {

    NORTH,
    SOUTH,
    EAST,
    WEST
}
```

## G. PACKAGE NAMING: lowercase

Package names should generally be written in lowercase.

Example:

```java
package com.company.project;

package com.student.management;

package org.example.calculator;
```

Avoid uppercase letters in package names.

## H. CONSTRUCTOR NAMING

A constructor must have exactly the same name as its class.

```java
class Student {

    Student() {

        System.out.println("Constructor called");
    }
}
```

## I. GENERIC TYPE PARAMETER NAMING

Common conventions:

- T = Type
- E = Element
- K = Key
- V = Value
- N = Number

Example:

```java
class Box<T> {

    T value;
}
```

## J. RECORD NAMING

Records follow PascalCase, just like classes.

```java
record Employee(String name, int age) {}
```

## QUICK NAMING CONVENTION TABLE

| Java Element | Convention | Example |
|---|---|---|
| Variable | camelCase | studentAge |
| Local variable | camelCase | totalMarks |
| Instance variable | camelCase | employeeName |
| Static variable | camelCase | collegeName |
| Method | camelCase | calculateSalary() |
| Class | PascalCase | StudentDetails |
| Interface | PascalCase | Runnable |
| Enum | PascalCase | Direction |
| Enum constant | UPPER_SNAKE_CASE | NORTH |
| Constant | UPPER_SNAKE_CASE | MAX_VALUE |
| Package | lowercase | com.company.app |
| Constructor | Same as class | Student() |
| Generic type | Usually single uppercase | T, E, K, V |
| Record | PascalCase | EmployeeDetails |

---

# 7. RULES FOR NAMING VARIABLES IN JAVA

This is one of the MOST IMPORTANT sections.

Java follows specific rules for identifiers.

An identifier is a name given to a programming element, such as a variable, method, class or interface.

## RULE 1: A VARIABLE NAME CANNOT START WITH A DIGIT.

Invalid:

```java
int 1age = 20;
int 123number = 10;
```

Valid:

```java
int age1 = 20;
int number123 = 10;
```

## RULE 2: A VARIABLE NAME CAN START WITH A LETTER.

Valid:

```java
int age;
int Age;
int AGE;
```

Remember: Java is case-sensitive.

These are THREE different identifiers.

## RULE 3: UNDERSCORE (_) IS ALLOWED.

Valid:

```java
int student_age;
int total_marks;
int _value;
```

IMPORTANT: A single underscore (`_`) by itself is a reserved keyword since Java 9 and cannot be used as an identifier.

```java
int _ = 10; // ERROR
```

## RULE 4: DOLLAR SIGN ($) IS ALLOWED.

Valid:

```java
int $price = 100;
int price$ = 200;
```

However, avoid using `$` in normal variable names because it is generally reserved for generated names and special purposes.

## RULE 5: SPACES ARE NOT ALLOWED.

Invalid:

```java
int student age = 20;
int total marks = 100;
```

Valid:

```java
int studentAge = 20;
int totalMarks = 100;
```

## RULE 6: SPECIAL CHARACTERS ARE GENERALLY NOT ALLOWED.

Invalid:

```java
int age@ = 20;
int age# = 20;
int age% = 20;
int age- = 20;
int age! = 20;
```

Characters such as `@`, `#`, `%`, `!`, `-` and `.` cannot be used as identifier characters.

## RULE 7: JAVA KEYWORDS CANNOT BE USED AS VARIABLE NAMES.

Invalid:

```java
int class = 10;
int public = 20;
int static = 30;
int void = 40;
```

Why?

Because these words already have predefined meanings in Java.

## RULE 8: VARIABLE NAMES ARE CASE-SENSITIVE.

```java
int age = 20;
int Age = 25;
int AGE = 30;
```

All three are different variables.

## RULE 9: JAVA IDENTIFIERS CAN CONTAIN LETTERS AND DIGITS.

Valid:

```java
int age1;
int marks2026;
int student123;
```

A digit cannot be the first character.

## RULE 10: UNICODE CHARACTERS ARE ALLOWED.

Java supports Unicode identifiers, so certain non-English letters can also be used.

Example:

```java
int café = 10;
```

However, using ordinary English letters is recommended for readability and team consistency.

---

# 8. VALID AND INVALID VARIABLE NAMES: QUICK REVISION

| Variable Name | Valid / Invalid | Reason |
|---|---|---|
| age | Valid | Starts with letter |
| Age | Valid | Starts with letter |
| AGE | Valid | Starts with letter |
| age123 | Valid | Digits allowed after first character |
| student_name | Valid | Underscore allowed |
| studentName | Valid | camelCase |
| _age | Valid | Underscore allowed |
| $price | Valid | Dollar sign allowed |
| 123age | Invalid | Cannot start with digit |
| student age | Invalid | Spaces not allowed |
| student-name | Invalid | Hyphen not allowed |
| age@ | Invalid | @ not allowed |
| class | Invalid | Java keyword |
| public | Invalid | Java keyword |
| static | Invalid | Java keyword |
| void | Invalid | Java keyword |
| true | Invalid | Reserved literal |
| false | Invalid | Reserved literal |
| null | Invalid | Reserved literal |
| _ | Invalid | Reserved keyword since Java 9 |

NOTE: Java's formal identifier rules support a broader set of Unicode characters than just English letters, digits, `_` and `$`.

---

# 9. JAVA KEYWORDS

Keywords are reserved words that have predefined meanings in Java.

They cannot be used as variable names.

Important Java keywords include:

## Access Modifiers

```java
public
private
protected
```

## Class and Object Related

```java
class
interface
extends
implements
new
this
super
instanceof
```

## Data Types

```java
byte
short
int
long
float
double
char
boolean
void
```

## Access and Other Modifiers

```java
static
final
abstract
synchronized
native
transient
volatile
strictfp
```

## Control Statements

```java
if
else
switch
case
default
for
while
do
break
continue
return
```

## Exception Handling

```java
try
catch
finally
throw
throws
```

## Other Important Keywords

```java
import
package
const
goto
enum
assert
```

## Modern Java Contextual Keywords

Some words have special meanings only in specific language contexts:

```java
var
record
sealed
permits
non-sealed
yield
module
open
exports
requires
transitive
uses
provides
with
to
opens
when
```

IMPORTANT:

Not every word in the modern list is a reserved keyword in every context. Some are contextual keywords.

For example, `var` can be used as a variable name in suitable contexts:

```java
int var = 10;
```

But it cannot be used as a class or interface name.

Also, `const` and `goto` are reserved words even though Java does not use them as ordinary language constructs.

---

# 10. WORDS THAT CANNOT BE USED AS VARIABLE NAMES

Three important categories:

### A. Reserved Keywords

```java
class
int
public
private
static
final
return
if
else
for
while
new
this
super
void
```

### B. Reserved Literals

```java
true
false
null
```

### C. Single Underscore

```java
_
```

Since Java 9, `_` alone is reserved.

---

# 11. DIFFERENCE BETWEEN VARIABLE NAME AND DATA TYPE

Example:

```java
int marks = 90;
```

Here:

| Part | Meaning |
|---|---|
| int | Data type |
| marks | Variable name |
| 90 | Value |
| = | Assignment operator |
| ; | Statement terminator |

Another example:

```java
String studentName = "Rahul";
```

Here:
- String = Reference type
- studentName = Variable name
- "Rahul" = Value

---

# 12. IMPORTANT JAVA RULES AND COMMON MISTAKES

## Mistake 1: Using a variable before initialization

```java
int age;

System.out.println(age); // ERROR for local variable
```

Correct:

```java
int age = 20;

System.out.println(age);
```

## Mistake 2: Assigning different data types

```java
int age = "twenty"; // ERROR
```

Correct:

```java
int age = 20;
```

## Mistake 3: Using single quotes for String

```java
String name = 'Java'; // ERROR
```

Correct:

```java
String name = "Java";
```

## Mistake 4: Using double quotes for char

```java
char grade = "A"; // ERROR
```

Correct:

```java
char grade = 'A';
```

## Mistake 5: Reassigning a final variable

```java
final int x = 10;

x = 20; // ERROR
```

## Mistake 6: Declaring the same local variable twice in the same scope

```java
int age = 20;

int age = 25; // ERROR
```

---

# 13. COMPLETE EXAMPLE COVERING VARIABLES

```java
class Student {

    // Instance variables
    int age;
    String name;

    // Static variable
    static String college = "MPEC";

    // Constructor
    Student(String studentName, int studentAge) {

        name = studentName;
        age = studentAge;
    }

    // Method
    void displayDetails() {

        // Local variable
        int marks = 90;

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("College: " + college);
        System.out.println("Marks: " + marks);
    }
}

public class Main {

    public static void main(String[] args) {

        Student s1 = new Student("Utkarsh", 23);

        s1.displayDetails();
    }
}
```

Understand the classification:

- `age` = Instance variable
- `name` = Instance variable
- `college` = Static variable
- `studentName` = Constructor parameter
- `studentAge` = Constructor parameter
- `marks` = Local variable
- `s1` = Local reference variable

---

# 14. ONE-MINUTE REVISION

1. Java has 8 primitive data types.
2. Reference types include classes, interfaces, arrays, enums and records.
3. Three main variable categories are local, instance and static.
4. Local variables do not receive default values.
5. Instance and static variables receive default values.
6. Static variables belong to the class.
7. Instance variables belong to individual objects.
8. `final` prevents reassignment.
9. Variables generally follow camelCase.
10. Classes and interfaces follow PascalCase.
11. Constants generally follow UPPER_SNAKE_CASE.
12. Package names generally use lowercase.
13. Java is case-sensitive.
14. Variable names cannot start with a digit.
15. Spaces and hyphens are not allowed in identifiers.
16. `$` and `_` can be used in identifiers, but `_` alone is reserved.
17. Java keywords cannot be used as variable names.
18. `true`, `false` and `null` are reserved literals.

---

# 15. PRACTICE QUESTIONS

Try answering these without looking at the notes.

1. How many primitive data types are present in Java?
2. What is the difference between primitive and reference data types?
3. What are local, instance and static variables?
4. Do local variables get default values?
5. What is the difference between static and instance variables?
6. Can a variable name start with a number?
7. Can we use `$` in a variable name?
8. Can we use `_` alone as a variable name?
9. Is `StudentName` a valid variable name?
10. Is `studentName` a valid variable name?
11. Can we use `class` as a variable name?
12. What is the difference between a parameter and an argument?
13. What does the `final` keyword do?
14. What is camelCase?
15. What is PascalCase?
16. What is UPPER_SNAKE_CASE?
17. Is `String` a primitive data type?
18. Is `void` a valid variable data type?
19. Can `var` be used as a variable name?
20. What is the difference between declaration and initialization?

---

## FINAL MEMORY TRICK

**VARIABLE TYPES:**
- Local = Inside method/block
- Instance = Belongs to object
- Static = Belongs to class

**NAMING CONVENTIONS:**
- Variable = camelCase
- Method = camelCase
- Class = PascalCase
- Interface = PascalCase
- Constant = UPPER_SNAKE_CASE
- Package = lowercase
- Enum = PascalCase
- Enum constants = UPPER_SNAKE_CASE

**JAVA IDENTIFIER RULE:**
- Cannot start with a digit.
- No spaces.
- No hyphens.
- No reserved keywords.
- `$` and `_` are allowed as identifier characters.
- Single `_` is not allowed.
- Java is case-sensitive.

END OF NOTES.