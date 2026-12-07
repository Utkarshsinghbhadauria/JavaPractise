  // # Java Operators, Precedence and Associativity - Complete Learning Program


public class OperatorsPrecedenceAndAssociativity {
 public static void main(String[] args) {

        /*
         * ============================================================
         * 1. ARITHMETIC OPERATORS
         * ============================================================
         *
         * Used for mathematical calculations.
         *
         * +  Addition
         * -  Subtraction
         * *  Multiplication
         * /  Division
         * %  Modulus (Remainder)
         */

        int a = 10;
        int b = 3;

        System.out.println("===== ARITHMETIC OPERATORS =====");

        System.out.println("a = " + a);
        System.out.println("b = " + b);

        System.out.println("a + b = " + (a + b)); // 13
        System.out.println("a - b = " + (a - b)); // 7
        System.out.println("a * b = " + (a * b)); // 30
        System.out.println("a / b = " + (a / b)); // 3 (integer division)
        System.out.println("a % b = " + (a % b)); // 1 (remainder)



        /*
         * ============================================================
         * 2. UNARY OPERATORS
         * ============================================================
         *
         * Work on only one operand.
         *
         * ++ Increment
         * -- Decrement
         * +  Unary Plus
         * -  Unary Minus
         * !  Logical NOT
         */

        int x = 5;

        System.out.println("\n===== UNARY OPERATORS =====");

        System.out.println("Initial x = " + x);

        /*
         * PRE-INCREMENT
         * First increase value
         * Then use it
         */
        System.out.println("++x = " + (++x)); // 6

        /*
         * POST-INCREMENT
         * First use value
         * Then increase it
         */
        System.out.println("x++ = " + (x++)); // 6

        System.out.println("After x++ => " + x); // 7

        /*
         * PRE-DECREMENT
         */
        System.out.println("--x = " + (--x)); // 6

        /*
         * POST-DECREMENT
         */
        System.out.println("x-- = " + (x--)); // 6

        System.out.println("After x-- => " + x); // 5



        /*
         * ============================================================
         * 3. RELATIONAL OPERATORS
         * ============================================================
         *
         * Compare two values.
         * Result is always boolean (true/false).
         */

        System.out.println("\n===== RELATIONAL OPERATORS =====");

        System.out.println("a > b  : " + (a > b));
        System.out.println("a < b  : " + (a < b));
        System.out.println("a >= b : " + (a >= b));
        System.out.println("a <= b : " + (a <= b));
        System.out.println("a == b : " + (a == b));
        System.out.println("a != b : " + (a != b));



        /*
         * ============================================================
         * 4. LOGICAL OPERATORS
         * ============================================================
         *
         * Work with boolean expressions.
         *
         * &&  Logical AND
         * ||  Logical OR
         * !   Logical NOT
         */

        System.out.println("\n===== LOGICAL OPERATORS =====");

        System.out.println("(a>b && b>0) : " + (a > b && b > 0));

        System.out.println("(a<b || b>0) : " + (a < b || b > 0));

        System.out.println("!(a>b) : " + !(a > b));



        /*
         * ============================================================
         * 5. ASSIGNMENT OPERATORS
         * ============================================================
         *
         * Used to assign values.
         */

        int y = 10;

        System.out.println("\n===== ASSIGNMENT OPERATORS =====");

        System.out.println("Initial y = " + y);

        y += 5; // y = y + 5
        System.out.println("y += 5 => " + y);

        y -= 2; // y = y - 2
        System.out.println("y -= 2 => " + y);

        y *= 3; // y = y * 3
        System.out.println("y *= 3 => " + y);

        y /= 2; // y = y / 2
        System.out.println("y /= 2 => " + y);



        /*
         * ============================================================
         * 6. BITWISE OPERATORS
         * ============================================================
         *
         * Operate on binary bits.
         */

        int p = 5; // 0101
        int q = 3; // 0011

        System.out.println("\n===== BITWISE OPERATORS =====");

        System.out.println("p = " + p);
        System.out.println("q = " + q);

        System.out.println("p & q = " + (p & q));
        System.out.println("p | q = " + (p | q));
        System.out.println("p ^ q = " + (p ^ q));



        /*
         * ============================================================
         * 7. TERNARY OPERATOR
         * ============================================================
         *
         * Syntax:
         *
         * condition ? value1 : value2
         *
         * If condition is true -> value1
         * Else -> value2
         */

        System.out.println("\n===== TERNARY OPERATOR =====");

        int max = (a > b) ? a : b;

        System.out.println("Maximum = " + max);



        /*
         * ============================================================
         * 8. TYPE CHECK OPERATOR
         * ============================================================
         *
         * instanceof
         */

        String name = "Utkarsh";

        System.out.println("\n===== INSTANCEOF OPERATOR =====");

        System.out.println(name instanceof String);



        /*
         * ============================================================
         * PRECEDENCE AND ASSOCIATIVITY
         * ============================================================
         */

        System.out.println("\n================================");
        System.out.println("PRECEDENCE AND ASSOCIATIVITY");
        System.out.println("================================");



        /*
         * Example 1
         *
         * Multiplication has higher precedence than addition.
         */

        int result1 = 10 + 20 * 3;

        /*
         * 20 * 3 = 60
         * 10 + 60 = 70
         */

        System.out.println("10 + 20 * 3 = " + result1);



        /*
         * Example 2
         *
         * Parentheses have highest priority.
         */

        int result2 = (10 + 20) * 3;

        /*
         * (10 + 20) = 30
         * 30 * 3 = 90
         */

        System.out.println("(10 + 20) * 3 = " + result2);



        /*
         * Example 3
         *
         * Associativity:
         *
         * / and * have same precedence.
         * Evaluate LEFT TO RIGHT.
         */

        int result3 = 100 / 10 * 2;

        /*
         * 100 / 10 = 10
         * 10 * 2 = 20
         */

        System.out.println("100 / 10 * 2 = " + result3);



        /*
         * Example 4
         *
         * + and - have same precedence.
         * Evaluate LEFT TO RIGHT.
         */

        int result4 = 10 - 5 + 2;

        /*
         * 10 - 5 = 5
         * 5 + 2 = 7
         */

        System.out.println("10 - 5 + 2 = " + result4);



        /*
         * Example 5
         *
         * && has higher precedence than ||
         */

        boolean result5 = true || false && false;

        /*
         * false && false = false
         * true || false = true
         */

        System.out.println("true || false && false = " + result5);



        /*
         * Example 6
         *
         * Mixed operators
         */

        int result6 = 2 + 3 * 4 - 8 / 2;

        /*
         * 3 * 4 = 12
         * 8 / 2 = 4
         * 2 + 12 - 4
         * 14 - 4
         * 10
         */

        System.out.println("2 + 3 * 4 - 8 / 2 = " + result6);



        /*
         * ============================================================
         * RIGHT TO LEFT ASSOCIATIVITY
         * ============================================================
         *
         * Assignment operators are evaluated
         * from RIGHT TO LEFT.
         */

        int m, n, o;

        m = n = o = 100;

        System.out.println("\n===== RIGHT TO LEFT =====");

        System.out.println("m = " + m);
        System.out.println("n = " + n);
        System.out.println("o = " + o);



        /*
         * ============================================================
         * INTERVIEW FAVORITE
         * ============================================================
         */

        int z = 5;

        System.out.println("\n===== INTERVIEW QUESTION =====");

        System.out.println("z++ + ++z = " + (z++ + ++z));

        /*
         * z = 5
         *
         * z++ returns 5
         * z becomes 6
         *
         * ++z makes z = 7
         * returns 7
         *
         * 5 + 7 = 12
         */

        System.out.println("Final z = " + z);
    }
}

/* 

# Operator Categories Summary

| Category   | Operators           |   |    |
| ---------- | ------------------- | - | -- |
| Arithmetic | `+ - * / %`         |   |    |
| Unary      | `++ -- + - !`       |   |    |
| Relational | `> < >= <= == !=`   |   |    |
| Logical    | `&&                 |   | !` |
| Assignment | `= += -= *= /= %= ` |   |    |
| Bitwise    | `& \| ^ ~`          |   |    |
| Shift      | `<< >> >>>`         |   |    |
| Ternary    | `?:`                |   |    |
| Type Check | `instanceof`        |   |    |

# Important Precedence Order (High → Low)

| Priority | Operators              |   |   |
| -------- | ---------------------- | - | - |
| 1        | `()`                   |   |   |
| 2        | `++ -- !`              |   |   |
| 3        | `* / %`                |   |   |
| 4        | `+ -`                  |   |   |
| 5        | `<< >> >>>`            |   |   |
| 6        | `< <= > >= instanceof` |   |   |
| 7        | `== !=`                |   |   |
| 8        | `&`                    |   |   |
| 9        | `^`                    |   |   |
| 10       | `                      | ` |   |
| 11       | `&&`                   |   |   |
| 12       | `                      |   | ` |
| 13       | `?:`                   |   |   |
| 14       | `= += -= *= /= %= ...` |   |   |

# Associativity Rules to Remember

### Left to Right

```java
100 / 10 * 2
10 - 5 + 2
2 * 3 / 4
```

Evaluate from left to right because the operators have the same precedence.

### Right to Left

```java
a = b = c = 10;
```

Evaluate from right to left because assignment operators are right-associative.

# Golden Rule

When confused:

1. Parentheses first.
2. Higher precedence operator next.
3. If precedence is the same, use associativity.
4. Left-to-right for most operators.
5. Right-to-left for assignment and ternary operators.

===========================================================================================================================================
Bitwise XOR (^) in Short
Rule:

Same bits → 0
Different bits → 1
0 ^ 0 = 0
0 ^ 1 = 1
1 ^ 0 = 1
1 ^ 1 = 0


*/