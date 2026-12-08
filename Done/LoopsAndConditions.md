
    
/*
=========================================================
JAVA vs C++ : IMPORTANT DIFFERENCES IN LOOPS & CONDITIONS
=========================================================

1. JAVA REQUIRES BOOLEAN CONDITIONS
-----------------------------------

C++ allows:

    if(5)
    if(-10)
    if(100)

because any non-zero value is treated as true.

Java DOES NOT allow this.

❌ Invalid Java:

    int x = 5;

    if(x) {
    }

✔ Correct Java:

    if(x != 0) {
    }

✔ Also Valid:

    boolean flag = true;

    if(flag) {
    }


=========================================================
2. ENHANCED FOR LOOP (FOR-EACH)
=========================================================

Java provides a cleaner way to traverse arrays
and collections.

Syntax:

    for(datatype variable : collection)

Example:
*/

public class LoopsAndConditions {

    public static void main(String[] args) {

        /*
        -------------------------------------------------
        FOR-EACH LOOP
        -------------------------------------------------
        */

        int arr[] = {10, 20, 30, 40};

        System.out.println("FOR-EACH LOOP:");

        for(int value : arr) {
            System.out.println(value);
        }

        /*
        Output:

        10
        20
        30
        40

        Advantages:
        ✔ Cleaner syntax
        ✔ No index handling

        Limitation:
        ✘ Cannot directly access index
        */


        /*
        =================================================
        3. LABELED BREAK (JAVA SPECIAL)
        =================================================

        Used to break outer loop directly.

        Syntax:

            label:
                loop

            break label;

        C++ does NOT support labeled break.
        */

        System.out.println("\nLABELED BREAK:");

        outer:

        for(int i = 1; i <= 3; i++) {

            for(int j = 1; j <= 3; j++) {

                if(i == 2 && j == 2) {
                    break outer;
                }

                System.out.println(i + " " + j);
            }
        }

        /*
        Output:

        1 1
        1 2
        1 3
        2 1
        */


        /*
        =================================================
        4. LABELED CONTINUE (JAVA SPECIAL)
        =================================================

        Used to jump directly to next iteration
        of outer loop.

        Syntax:

            continue label;

        C++ does NOT support labeled continue.
        */

        System.out.println("\nLABELED CONTINUE:");

        outerLoop:

        for(int i = 1; i <= 3; i++) {

            for(int j = 1; j <= 3; j++) {

                if(j == 2) {
                    continue outerLoop;
                }

                System.out.println(i + " " + j);
            }
        }

        /*
        Output:

        1 1
        2 1
        3 1
        */
    }
}


/*
=========================================================
QUICK REVISION
=========================================================

JAVA vs C++

if(5)
    C++  -> Valid
    Java -> Error

if(true)
    C++  -> Valid
    Java -> Valid


JAVA SPECIAL FEATURES

1. Enhanced For Loop

    for(int x : arr)

2. Labeled Break

    break outer;

3. Labeled Continue

    continue outer;


MEMORY TRICK

for-each         -> Traverse array/collection
break outer;     -> Exit outer loop
continue outer;  -> Next iteration of outer loop

Condition in Java MUST be boolean.
=========================================================
*/
