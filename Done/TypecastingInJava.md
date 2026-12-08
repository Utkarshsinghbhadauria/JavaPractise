# ☕ JAVA TYPE CASTING & TYPE CONVERSION
## Complete Beginner-to-Advanced Revision Notes

> **Purpose:** Ye notes future revision ke liye hain. Inhe padhne ke baad tumhe Java mein type conversion, type casting, data loss, overflow, type promotion aur unke edge cases clearly samajh aane chahiye.

---

# 📚 CONTENTS

1. What is Type Casting?
2. Types of Data Types in Java
3. Two Main Types of Type Conversion
4. Widening Casting (Implicit Conversion)
5. Narrowing Casting (Explicit Conversion)
6. Difference Between Widening and Narrowing
7. Type Casting Between All Primitive Data Types
8. Type Promotion in Expressions
9. Special Rules of byte, short and char
10. Compound Assignment Operators
11. Increment and Decrement Operators
12. Type Casting with char and Unicode
13. Type Casting with Floating-Point Numbers
14. Integer Overflow and Underflow
15. Special Cases: NaN and Infinity
16. Type Casting with Literals
17. Constant Variables and Type Casting
18. Type Casting in Methods
19. Reference Type Casting (Objects)
20. Upcasting and Downcasting
21. instanceof Operator
22. Common Mistakes and Misconceptions
23. Important Output Questions
24. Interview Questions
25. Final Revision Cheat Sheet

---

# 1. 🎯 WHAT IS TYPE CASTING?

Java is a strongly typed programming language.

Iska matlab hai ki Java mein har variable ka ek specific data type hota hai.

Example:

```java
int age = 22;
double salary = 45000.50;
char grade = 'A';
```

Ab maan lo tumhare paas ek `int` variable hai aur tum uski value `double` variable mein store karna chahte ho.

```java
int a = 10;
double b = a;
```

Output:

```text
10.0
```

Yahan Java ne automatically `int` ko `double` mein convert kar diya.

Isi process ko **Type Conversion** kehte hain.

### Simple definition

Type conversion means converting a value from one data type into another data type.

### Type Casting vs Type Conversion

Dono terms closely related hain.

- Type Conversion: Jab ek data type ki value doosre data type mein convert hoti hai.
- Type Casting: Explicitly kisi value ko doosre compatible data type mein convert karna.

Example:

```java
int a = 10;

double b = a;       // Automatic conversion

double x = 10.75;

int y = (int) x;    // Explicit casting
```

---

# 2. 🧠 PRIMITIVE DATA TYPES IN JAVA

Java mein 8 primitive data types hote hain.

| Data Type | Size | Range / Information |
|---|---|---|
| byte | 8 bits | -128 to 127 |
| short | 16 bits | -32,768 to 32,767 |
| int | 32 bits | -2³¹ to 2³¹ - 1 |
| long | 64 bits | -2⁶³ to 2⁶³ - 1 |
| float | 32 bits | Approx. 6–7 decimal digits precision |
| double | 64 bits | Approx. 15–16 decimal digits precision |
| char | 16 bits | 0 to 65,535 (UTF-16 code unit) |
| boolean | Not specified by Java | true or false |

### Important points

1. `byte`, `short`, `int`, `long` are integer types.
2. `float` and `double` are floating-point types.
3. `char` stores a single UTF-16 code unit.
4. `boolean` stores only `true` or `false`.
5. Java does not allow conversion between `boolean` and numeric types.

Example:

```java
int a = 10;

// Invalid:
boolean b = (boolean) a;
```

This produces a compilation error.

---

# 3. 🔥 TWO MAIN TYPES OF TYPE CONVERSION

Java primitive type conversion has two important categories:

1. Widening Casting
2. Narrowing Casting

## Type conversion hierarchy

```text
              byte
                |
              short
                |
        char    |
           \    /
              int
               |
              long
               |
             float
               |
             double
```

**Note:** Ye diagram commonly used widening directions ko represent karta hai. `char` aur `short` ka aapas mein direct widening conversion nahi hota.

---

# 4. 🟢 WIDENING CASTING (IMPLICIT CONVERSION)

### Definition

Widening means converting a smaller-range primitive type into a broader-range compatible type.

Java automatically performs this conversion.

Isliye ise:

- Automatic Casting
- Implicit Conversion

bhi kehte hain.

### Example 1: int to double

```java
public class Main {
    public static void main(String[] args) {

        int a = 10;

        double b = a;

        System.out.println(a);
        System.out.println(b);
    }
}
```

Output:

```text
10
10.0
```

### Dry Run

| Step | Operation | Value |
|---|---|---|
| 1 | `int a = 10` | a = 10 |
| 2 | `double b = a` | b = 10.0 |
| 3 | Print a | 10 |
| 4 | Print b | 10.0 |

Java automatically converts 10 into 10.0.

### Example 2: byte to int

```java
byte a = 100;

int b = a;

System.out.println(b);
```

Output:

```text
100
```

### Example 3: int to long

```java
int a = 500;

long b = a;

System.out.println(b);
```

Output:

```text
500
```

### Example 4: long to float

```java
long a = 100000;

float b = a;

System.out.println(b);
```

Output:

```text
100000.0
```

### Example 5: float to double

```java
float a = 10.5f;

double b = a;

System.out.println(b);
```

Output:

```text
10.5
```

### Widening conversion rules

| Source | Destination | Automatic? |
|---|---|---|
| byte | short | Yes |
| byte | int | Yes |
| byte | long | Yes |
| byte | float | Yes |
| byte | double | Yes |
| short | int | Yes |
| short | long | Yes |
| short | float | Yes |
| short | double | Yes |
| char | int | Yes |
| char | long | Yes |
| char | float | Yes |
| char | double | Yes |
| int | long | Yes |
| int | float | Yes |
| int | double | Yes |
| long | float | Yes |
| long | double | Yes |
| float | double | Yes |

### ⚠️ IMPORTANT MISCONCEPTION

Many students think:

"Widening means there will NEVER be data loss."

This is NOT completely correct.

Widening can also cause precision loss when converting large integers into floating-point types.

Example:

```java
int a = 16777217;

float b = a;

System.out.println(b);
```

Output:

```text
1.6777216E7
```

Why?

Because `float` cannot represent every integer exactly beyond 16,777,216.

The actual value was:

```text
16777217
```

But the stored float value becomes:

```text
16777216
```

**Remember:** Widening is automatic, but it does not always guarantee exact precision.

---

# 5. 🟠 NARROWING CASTING (EXPLICIT CONVERSION)

### Definition

Narrowing means converting a broader-range type into a smaller-range type.

Java generally requires an explicit cast.

Isko:

- Manual Casting
- Explicit Casting

bhi kehte hain.

### Syntax

```java
destinationType variable = (destinationType) value;
```

Example:

```java
double a = 10.75;

int b = (int) a;

System.out.println(b);
```

Output:

```text
10
```

Notice something important:

10.75 became 10.

Java did NOT round it to 11.

It simply removed the decimal part.

This is called **Truncation**.

## Example 2: double to int

```java
double a = 99.99;

int b = (int) a;

System.out.println(b);
```

Output:

```text
99
```

## Example 3: int to byte

```java
int a = 100;

byte b = (byte) a;

System.out.println(b);
```

Output:

```text
100
```

100 fits inside the byte range, so there is no problem.

## Example 4: int to byte with overflow

```java
int a = 130;

byte b = (byte) a;

System.out.println(b);
```

Output:

```text
-126
```

Why?

Because byte can store only:

```text
-128 to 127
```

130 is outside this range.

Java keeps the lower 8 bits of the integer and interprets them as a signed byte.

Binary explanation:

```text
130 in binary (8-bit representation):

10000010

As a signed 8-bit byte, this represents:

-126
```

**Important:** Java does not throw an error here. It performs the narrowing conversion and the value wraps around.

## Example 5: int to short

```java
int a = 40000;

short b = (short) a;

System.out.println(b);
```

Output:

```text
-25536
```

Because 40000 is outside the short range.

---

# 6. ⚖️ DIFFERENCE BETWEEN WIDENING AND NARROWING

| Widening | Narrowing |
|---|---|
| Smaller-range to broader-range conversion | Broader-range to smaller-range conversion |
| Generally automatic | Generally explicit |
| No cast required | Cast generally required |
| Usually preserves integer values exactly | May lose data |
| May lose floating-point precision | May lose range and precision |
| Example: int to double | Example: double to int |

### Remember this shortcut

```java
int a = 10;

double b = a;       // Widening

double x = 10.5;

int y = (int) x;    // Narrowing
```

---

# 7. 🔄 TYPE CASTING BETWEEN ALL PRIMITIVE DATA TYPES

Understand which conversions Java allows.

### Integer conversions

```java
byte a = 10;

short b = a;        // Automatic
int c = a;          // Automatic
long d = a;         // Automatic

short x = 100;
byte y = (byte) x;  // Explicit
```

### Floating-point conversions

```java
double a = 10.99;

float b = (float) a;

int c = (int) a;

long d = (long) a;
```

Output values:

```text
b = 10.99
c = 10
d = 10
```

### char conversions

```java
char ch = 'A';

int a = ch;

System.out.println(a);
```

Output:

```text
65
```

Reverse:

```java
int a = 66;

char ch = (char) a;

System.out.println(ch);
```

Output:

```text
B
```

### Important: char and short

```java
char ch = 'A';

// short s = ch; // Compilation error
```

Why?

`char` is unsigned, while `short` is signed.

Neither type can represent the entire range of the other.

Explicit casting is possible:

```java
short s = (short) ch;
```

---

# 8. 🧮 TYPE PROMOTION IN EXPRESSIONS

This is one of the MOST IMPORTANT topics in Java.

Type promotion means Java automatically converts smaller numeric types into larger types while evaluating expressions.

### Rule 1: byte, short and char become int

Whenever arithmetic is performed using `byte`, `short` or `char`, they are generally promoted to `int`.

Example:

```java
byte a = 10;
byte b = 20;

int c = a + b;

System.out.println(c);
```

Output:

```text
30
```

### But why can't we write this?

```java
byte a = 10;
byte b = 20;

byte c = a + b;
```

Compilation error!

Why?

Because:

```java
a + b
```

produces an `int`, not a `byte`.

Java does not automatically narrow the result back to byte.

Correct:

```java
byte c = (byte) (a + b);
```

### Rule 2: Binary numeric promotion

For ordinary binary arithmetic operations:

1. If either operand is double, result type is double.
2. Otherwise, if either is float, result type is float.
3. Otherwise, if either is long, result type is long.
4. Otherwise, operands become int.

Examples:

```java
int a = 10;
double b = 5.5;

double c = a + b;

System.out.println(c);
```

Output:

```text
15.5
```

Another example:

```java
int a = 10;
long b = 20;

long c = a + b;
```

Result type is long.

Another example:

```java
float a = 10.5f;
int b = 5;

float c = a + b;
```

Result type is float.

### Important exception: String concatenation

```java
int a = 10;

System.out.println("Value = " + a);
```

Output:

```text
Value = 10
```

This is String concatenation, not numeric addition.

---

# 9. 🔤 SPECIAL RULES OF BYTE, SHORT AND CHAR

### Rule 1: Arithmetic promotes them to int

```java
byte a = 5;
byte b = 10;

System.out.println(a + b);
```

Output:

```text
15
```

The expression type is int.

### Rule 2: Even multiplying two bytes gives int

```java
byte a = 5;
byte b = 10;

int c = a * b;
```

### Rule 3: Division also gives int

```java
byte a = 20;
byte b = 5;

int c = a / b;
```

### Rule 4: char arithmetic gives int

```java
char ch = 'A';

System.out.println(ch + 1);
```

Output:

```text
66
```

Because:

```text
'A' = 65

65 + 1 = 66
```

### Rule 5: Constant expression exception

Look at this:

```java
byte a = 10 + 20;
```

This is valid!

But why?

Normally `10 + 20` is an int expression.

However, Java allows a compile-time constant int expression to be assigned to byte, short or char without a cast if the value fits in the destination type.

Example:

```java
byte a = 100;
short b = 1000;
char c = 65;
```

All are valid.

But:

```java
byte a = 128;
```

Invalid because 128 does not fit inside byte.

### Variable vs constant

```java
int x = 100;

// byte a = x; // Error
```

Even though x contains 100, it is still an ordinary variable.

Correct:

```java
byte a = (byte) x;
```

But:

```java
final int x = 100;

byte a = x;
```

This is valid because x is a compile-time constant variable and its value fits.

---

# 10. ➕ COMPOUND ASSIGNMENT OPERATORS

Compound assignment operators:

```text
+=
-=
*=
/=
%=
```

### Normal assignment

```java
byte a = 10;

a = a + 5;
```

Compilation error.

Because `a + 5` is an int.

Correct:

```java
a = (byte) (a + 5);
```

### Compound assignment

```java
byte a = 10;

a += 5;

System.out.println(a);
```

Output:

```text
15
```

Why does this work?

Because compound assignment includes an implicit cast back to the variable's type.

Conceptually:

```java
a += 5;
```

behaves like:

```java
a = (byte) (a + 5);
```

### IMPORTANT: Compound assignment can overflow

```java
byte a = 127;

a += 1;

System.out.println(a);
```

Output:

```text
-128
```

So `+=` does not prevent overflow.

---

# 11. 🔼 INCREMENT AND DECREMENT OPERATORS

### Increment

```java
byte a = 127;

a++;

System.out.println(a);
```

Output:

```text
-128
```

### Decrement

```java
byte a = -128;

a--;

System.out.println(a);
```

Output:

```text
127
```

### Why?

Because byte has a limited range.

After reaching the maximum value, increment wraps around to the minimum.

After reaching the minimum value, decrement wraps around to the maximum.

---

# 12. 🔠 TYPE CASTING WITH CHAR AND UNICODE

Java char stores a 16-bit unsigned UTF-16 code unit.

### Example 1: Character to integer

```java
char ch = 'A';

int value = ch;

System.out.println(value);
```

Output:

```text
65
```

### Example 2: Integer to character

```java
int value = 97;

char ch = (char) value;

System.out.println(ch);
```

Output:

```text
a
```

### Example 3: Character arithmetic

```java
char ch = 'A';

System.out.println(ch + 1);
System.out.println((char)(ch + 1));
```

Output:

```text
66
B
```

### Example 4: Character subtraction

```java
char a = 'D';
char b = 'A';

System.out.println(a - b);
```

Output:

```text
3
```

### Example 5: Character comparison

```java
char a = 'A';
char b = 'B';

System.out.println(a < b);
```

Output:

```text
true
```

Characters are compared using their numeric UTF-16 code-unit values.

### ASCII values to remember

| Character | Numeric value |
|---|---:|
| A | 65 |
| B | 66 |
| C | 67 |
| a | 97 |
| b | 98 |
| c | 99 |
| 0 | 48 |
| 1 | 49 |
| Space | 32 |

### Very important misconception

`char` is NOT the same as String.

```java
char ch = 'A';

String s = "A";
```

- `char` is primitive.
- `String` is a reference type.

Also, one Java `char` cannot always store a complete Unicode character.

For example:

```java
String emoji = "😊";

System.out.println(emoji.length());
```

Output:

```text
2
```

Some Unicode characters require two UTF-16 code units.

---

# 13. 🌊 TYPE CASTING WITH FLOATING-POINT NUMBERS

### Floating-point to integer conversion

Java truncates towards zero.

It does NOT round.

```java
System.out.println((int) 9.9);
System.out.println((int) 9.1);
System.out.println((int) -9.9);
System.out.println((int) -9.1);
```

Output:

```text
9
9
-9
-9
```

### Truncation vs floor vs rounding

| Operation | Result for -9.8 |
|---|---:|
| `(int) -9.8` | -9 |
| `Math.floor(-9.8)` | -10.0 |
| `Math.round(-9.8)` | -10 |

### If you want rounding

Use:

```java
double a = 9.8;

long b = Math.round(a);

System.out.println(b);
```

Output:

```text
10
```

Remember:

- Casting truncates.
- `Math.round()` rounds to the nearest integer and returns a long for a double argument.
- `Math.floor()` gives the greatest integral-valued double less than or equal to the input.

### Float literal vs double literal

```java
float a = 10.5f;

double b = 10.5;
```

Why do we write `f`?

Because decimal literals are double by default.

This is invalid:

```java
float a = 10.5;
```

Correct:

```java
float a = 10.5f;
```

---

# 14. 💥 INTEGER OVERFLOW AND UNDERFLOW

Overflow occurs when a value exceeds the maximum representable value.

Underflow, in the integer-range context, occurs when it goes below the minimum representable value.

### Example: int overflow

```java
int a = 2147483647;

a++;

System.out.println(a);
```

Output:

```text
-2147483648
```

### Example: int underflow

```java
int a = -2147483648;

a--;

System.out.println(a);
```

Output:

```text
2147483647
```

### Important

Java integer overflow does not automatically throw an exception.

It wraps around using fixed-width two's-complement arithmetic.

### Preventing overflow

Use a wider type where appropriate:

```java
int a = 2000000000;
long b = (long) a * 2;

System.out.println(b);
```

Important: cast before multiplication.

This is dangerous:

```java
int a = 2000000000;

// long b = a * 2; // Multiplication happens as int first!
```

Correct:

```java
long b = (long) a * 2;
```

---

# 15. ♾️ SPECIAL CASES: NaN AND INFINITY

Floating-point types support special values.

### NaN

NaN means Not a Number.

```java
double a = 0.0 / 0.0;

System.out.println(a);
```

Output:

```text
NaN
```

Casting NaN to integer:

```java
System.out.println((int) Double.NaN);
```

Output:

```text
0
```

### Positive infinity

```java
double a = Double.POSITIVE_INFINITY;

System.out.println((int) a);
```

Output:

```text
2147483647
```

### Negative infinity

```java
double a = Double.NEGATIVE_INFINITY;

System.out.println((int) a);
```

Output:

```text
-2147483648
```

### Important conversion rules

When converting floating-point values to int:

| Source | Result |
|---|---|
| NaN | 0 |
| Positive infinity | Integer.MAX_VALUE |
| Negative infinity | Integer.MIN_VALUE |
| Too large positive finite value | Integer.MAX_VALUE |
| Too large negative finite value | Integer.MIN_VALUE |

For conversion to `long`, corresponding limits are `Long.MAX_VALUE` and `Long.MIN_VALUE`.

---

# 16. 🧩 TYPE CASTING WITH LITERALS

### Integer literal

```java
int a = 100;
```

By default, an integer literal is int if its value is representable as int.

### Long literal

```java
long a = 100L;
```

Use L for long literals.

Example:

```java
long population = 8000000000L;
```

Without L, this integer literal is too large for int and produces a compile-time error.

### Float literal

```java
float a = 10.5f;
```

Use f or F.

### Double literal

```java
double a = 10.5;
```

Decimal literals are double by default.

### Character literal

```java
char a = 'A';
```

Use single quotes.

### String literal

```java
String a = "Hello";
```

Use double quotes.

### Underscores in numeric literals

Java allows underscores for readability.

```java
int a = 1_000_000;

long b = 8_000_000_000L;
```

Underscores do not change the value.

---

# 17. 🔒 CONSTANT VARIABLES AND TYPE CASTING

A constant variable is declared using `final`.

```java
final int a = 100;
```

Its value cannot be changed after initialization.

### Example

```java
final int a = 100;

byte b = a;

System.out.println(b);
```

Output:

```text
100
```

Why?

Because `a` is a constant variable whose compile-time constant value fits inside byte.

### But:

```java
final int a = 128;

// byte b = a; // Error
```

Because 128 is outside the byte range.

### Compare both cases

```java
int a = 100;

// byte b = a; // Error

final int x = 100;

byte c = x; // Valid
```

Remember: the constant-expression exception applies only when the value fits the destination type.

---

# 18. 🛠️ TYPE CASTING IN METHODS

Java method arguments also follow type conversion rules.

### Example 1: Widening in method arguments

```java
public class Main {

    static void display(double a) {
        System.out.println(a);
    }

    public static void main(String[] args) {

        int x = 10;

        display(x);
    }
}
```

Output:

```text
10.0
```

Java automatically widens int to double.

### Example 2: Narrowing is not automatic

```java
public class Main {

    static void display(int a) {
        System.out.println(a);
    }

    public static void main(String[] args) {

        double x = 10.5;

        // display(x); // Compilation error

        display((int) x);
    }
}
```

Output:

```text
10
```

### Important

Java does not automatically narrow method arguments.

---

# 19. 🧱 REFERENCE TYPE CASTING (OBJECT CASTING)

Until now, we discussed primitive type casting.

Java also supports reference type casting.

Reference types include:

- Classes
- Interfaces
- Arrays
- String and other objects

Example:

```java
class Animal {
}

class Dog extends Animal {
}
```

Here:

- Animal = Parent class
- Dog = Child class

### What is reference casting?

It means converting an object reference from one compatible reference type to another.

Important:

Reference casting does NOT change the actual object.

It only changes the type through which you access that object.

---

# 20. ⬆️ UPCASTING AND DOWNCASTING

## A. UPCASTING

Upcasting means converting a child-class reference into a parent-class reference.

```java
class Animal {
    void eat() {
        System.out.println("Animal is eating");
    }
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog is barking");
    }
}

public class Main {
    public static void main(String[] args) {

        Dog d = new Dog();

        Animal a = d;

        a.eat();
    }
}
```

Output:

```text
Animal is eating
```

### Important points

- Upcasting is automatic.
- No explicit cast is required.
- It is safe for a valid inheritance relationship.
- Through the parent reference, you can directly access only members available in the parent type.

Example:

```java
Animal a = new Dog();

// a.bark(); // Compilation error
```

Why?

Because the declared reference type is Animal.

## B. DOWNCASTING

Downcasting means converting a parent-class reference back into a child-class reference.

```java
class Animal {
}

class Dog extends Animal {

    void bark() {
        System.out.println("Dog is barking");
    }
}

public class Main {
    public static void main(String[] args) {

        Animal a = new Dog();

        Dog d = (Dog) a;

        d.bark();
    }
}
```

Output:

```text
Dog is barking
```

Downcasting requires an explicit cast.

### Dangerous downcasting

```java
class Animal {
}

class Dog extends Animal {
}

public class Main {
    public static void main(String[] args) {

        Animal a = new Animal();

        Dog d = (Dog) a;
    }
}
```

This compiles but throws:

```text
ClassCastException
```

Why?

Because the actual object is Animal, not Dog.

### Important distinction

```java
Animal a = new Dog();
```

Reference type = Animal

Actual object type = Dog

This distinction is extremely important.

---

# 21. 🔍 INSTANCEOF OPERATOR

`instanceof` checks whether an object is compatible with a particular reference type.

It helps avoid unsafe downcasting.

Example:

```java
class Animal {
}

class Dog extends Animal {
    void bark() {
        System.out.println("Dog is barking");
    }
}

public class Main {
    public static void main(String[] args) {

        Animal a = new Dog();

        if (a instanceof Dog) {

            Dog d = (Dog) a;

            d.bark();
        }
    }
}
```

Output:

```text
Dog is barking
```

### Modern Java: Pattern matching

```java
if (a instanceof Dog d) {
    d.bark();
}
```

Java automatically creates the pattern variable `d` after the type check succeeds.

### What happens with null?

```java
String s = null;

System.out.println(s instanceof String);
```

Output:

```text
false
```

`instanceof` returns false for null.

### Important

Use `instanceof` before downcasting when the actual runtime type is uncertain.

---

# 22. 🚨 COMMON MISTAKES AND MISCONCEPTIONS

## Mistake 1: Thinking narrowing rounds values

```java
double a = 9.9;

int b = (int) a;

System.out.println(b);
```

Output:

```text
9
```

It truncates. It does not round.

## Mistake 2: Forgetting float suffix

```java
// float a = 10.5; // Error

float a = 10.5f;
```

## Mistake 3: Thinking byte + byte gives byte

```java
byte a = 10;
byte b = 20;

// byte c = a + b; // Error

int c = a + b;
```

## Mistake 4: Thinking widening never loses precision

```java
int a = 16777217;

float b = a;
```

Precision can be lost.

## Mistake 5: Thinking char and String are the same

```java
char a = 'A';
String b = "A";
```

They are different types.

## Mistake 6: Thinking boolean can be converted into int

```java
// int a = (int) true; // Invalid
```

Java does not support this.

## Mistake 7: Thinking downcasting changes the object

It only changes the reference type.

## Mistake 8: Thinking compound assignment prevents overflow

```java
byte a = 127;

a += 1;

System.out.println(a); // -128
```

## Mistake 9: Casting after an overflowing calculation

```java
int a = 2000000000;

// long b = a * 2; // Overflow happens before assignment
```

Correct:

```java
long b = (long) a * 2;
```

## Mistake 10: Assuming every narrowing cast causes an error

```java
int a = 130;

byte b = (byte) a;
```

It compiles, but the value changes.

---

# 23. 🎮 IMPORTANT OUTPUT QUESTIONS

Try solving these without running the program.

## Q1.

```java
int a = 10;
double b = a;

System.out.println(b);
```

<details>
<summary>Show answer</summary>

```text
10.0
```

Widening conversion.

</details>

## Q2.

```java
double a = 10.99;
int b = (int) a;

System.out.println(b);
```

<details>
<summary>Show answer</summary>

```text
10
```

Truncation.

</details>

## Q3.

```java
System.out.println((int) -9.8);
```

<details>
<summary>Show answer</summary>

```text
-9
```

Truncation towards zero.

</details>

## Q4.

```java
int a = 130;
byte b = (byte) a;

System.out.println(b);
```

<details>
<summary>Show answer</summary>

```text
-126
```

Overflow during narrowing conversion.

</details>

## Q5.

```java
byte a = 10;
byte b = 20;

System.out.println(a + b);
```

<details>
<summary>Show answer</summary>

```text
30
```

Expression is promoted to int.

</details>

## Q6.

```java
byte a = 10;

a = a + 1;

System.out.println(a);
```

<details>
<summary>Show answer</summary>

Compilation error.

Because a + 1 produces int.

</details>

## Q7.

```java
byte a = 10;

a += 1;

System.out.println(a);
```

<details>
<summary>Show answer</summary>

```text
11
```

Compound assignment performs implicit narrowing.

</details>

## Q8.

```java
char ch = 'A';

System.out.println(ch + 1);
```

<details>
<summary>Show answer</summary>

```text
66
```

char is promoted to int.

</details>

## Q9.

```java
System.out.println((char) 65);
```

<details>
<summary>Show answer</summary>

```text
A
```

</details>

## Q10.

```java
System.out.println((int) Double.NaN);
```

<details>
<summary>Show answer</summary>

```text
0
```

</details>

## Q11.

```java
int a = 2147483647;

a++;

System.out.println(a);
```

<details>
<summary>Show answer</summary>

```text
-2147483648
```

Integer overflow.

</details>

## Q12.

```java
final int a = 100;

byte b = a;

System.out.println(b);
```

<details>
<summary>Show answer</summary>

```text
100
```

Constant-expression exception.

</details>

## Q13.

```java
int a = 100;

byte b = a;
```

<details>
<summary>Show answer</summary>

Compilation error.

An ordinary int variable cannot be implicitly narrowed.

</details>

## Q14.

```java
char a = 'D';
char b = 'A';

System.out.println(a - b);
```

<details>
<summary>Show answer</summary>

```text
3
```

Both chars are promoted to int.

</details>

## Q15.

```java
double a = 10.5;

int b = (int) a;

System.out.println(b);
```

<details>
<summary>Show answer</summary>

```text
10
```

</details>

---

# 24. 💼 IMPORTANT INTERVIEW QUESTIONS

### Q1. What is type casting in Java?

Type casting is converting a value from one compatible data type to another.

### Q2. What are the two types of primitive type casting?

1. Widening
2. Narrowing

### Q3. Is widening always lossless?

No. Converting large integers into float or double can lose precision.

### Q4. Why does byte + byte produce int?

Because Java promotes byte, short and char operands to int during arithmetic.

### Q5. What happens when double is converted to int?

The decimal part is truncated towards zero.

### Q6. What is the difference between casting and rounding?

Casting from floating-point to integer truncates. Rounding selects the nearest integer according to the rounding method.

### Q7. Can boolean be converted into int?

No.

### Q8. What is upcasting?

Converting a child-class reference into a parent-class reference.

### Q9. What is downcasting?

Converting a parent-class reference into a child-class reference.

### Q10. What is ClassCastException?

A runtime exception that occurs when an object reference is cast to an incompatible actual type.

### Q11. What is type promotion?

Automatic promotion of smaller numeric types to larger types during expression evaluation.

### Q12. Does Java allow implicit narrowing?

Generally no, but compile-time constant int expressions that fit into byte, short or char are a special exception.

---

# 25. ⚡ FINAL REVISION CHEAT SHEET

## WIDENING

```java
int a = 10;
double b = a;
```

- Automatic
- No explicit cast required
- May lose floating-point precision

## NARROWING

```java
double a = 10.99;
int b = (int) a;
```

- Explicit cast generally required
- May lose information
- Floating-point to integer truncates towards zero

## TYPE PROMOTION

```java
byte a = 10;
byte b = 20;

int c = a + b;
```

byte, short and char become int during ordinary arithmetic.

## COMPOUND ASSIGNMENT

```java
byte a = 10;

a += 5;
```

Implicit cast back to byte.

## CHAR

```java
char ch = 'A';

int a = ch;
```

Output: 65.

## OVERFLOW

```java
int a = 2147483647;

a++;
```

Output: -2147483648.

## REFERENCE CASTING

```java
Animal a = new Dog();

Dog d = (Dog) a;
```

Upcasting is automatic. Downcasting requires an explicit cast and can fail at runtime.

---

# 🏆 THE 5 QUESTIONS TO ASK YOURSELF IN EVERY TYPE CASTING PROBLEM

1. What is the original data type?
2. What is the destination data type?
3. Is the conversion widening or narrowing?
4. What is the actual expression type after type promotion?
5. Can the destination type represent the result without losing information?

**Golden Rule:**

> Java mein sirf variable ka data type dekhna enough nahi hai. Expression ka data type bhi samajhna zaroori hai.

Agar tum expression type, type promotion aur casting rules samajh gaye, toh Java ke maximum type-casting output questions easily solve kar sakte ho.

**END OF JAVA TYPE CASTING NOTES**