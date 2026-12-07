
    
/*
===============================================================================
                           JAVA ARRAYS - COMPLETE REVISION
===============================================================================

ARRAY:
------
An array is a collection of similar type elements stored using a single
variable name.

Without Array:

    int a = 10;
    int b = 20;
    int c = 30;
    int d = 40;

Problem:
--------
Too many variables.

Solution:
---------
Store multiple values in one array.

    int arr[] = {10,20,30,40};

===============================================================================
WHY ARRAYS?
===============================================================================

✔ Store multiple values of same type
✔ Easy traversal using loops
✔ Less code
✔ Faster access using index

===============================================================================
IMPORTANT POINTS
===============================================================================

1. Array stores SAME data type elements.

    int[] -> only int
    char[] -> only char
    double[] -> only double

2. Array size is FIXED.

    Once created, size cannot change.

3. Array indexing starts from 0.

        0    1    2    3
       -------------------
arr = |10 |20 |30 |40 |
       -------------------

4. Last index = size - 1

    Size = 4

    Last index = 3

===============================================================================
ARRAY DECLARATION
===============================================================================

Method 1 (Recommended)

    int[] arr;

Method 2

    int arr[];

Both are valid.

===============================================================================
ARRAY CREATION
===============================================================================

    int[] arr = new int[5];

Meaning:

    Create array of size 5.

Memory:

    Index

      0
      1
      2
      3
      4

Initially:

      0
      0
      0
      0
      0

===============================================================================
ARRAY INITIALIZATION
===============================================================================

Method 1

    int[] arr = {10,20,30,40};

Method 2

    int[] arr = new int[4];

    arr[0] = 10;
    arr[1] = 20;
    arr[2] = 30;
    arr[3] = 40;

===============================================================================
DEFAULT VALUES
===============================================================================

int[]      -> 0
long[]     -> 0
float[]    -> 0.0f
double[]   -> 0.0
char[]     -> '\u0000'
boolean[]  -> false
String[]   -> null

===============================================================================
ARRAY LENGTH
===============================================================================

length is a PROPERTY, not a method.

Correct:

    arr.length

Wrong:

    arr.length()

Example:

    int arr[] = {10,20,30};

    System.out.println(arr.length);

Output:

    3

===============================================================================
ACCESSING ELEMENTS
===============================================================================

    int arr[] = {10,20,30,40};

    System.out.println(arr[0]);

Output:

    10

===============================================================================
ARRAY INDEXES
===============================================================================

Array:

    {10,20,30,40}

Index:

     0  1  2  3

arr[0] = 10
arr[1] = 20
arr[2] = 30
arr[3] = 40

===============================================================================
ARRAY INDEX OUT OF BOUNDS
===============================================================================

    int arr[] = {10,20,30};

    System.out.println(arr[5]);

Runtime Error:

    ArrayIndexOutOfBoundsException

Reason:

    Valid indexes:

    0
    1
    2

Index 5 doesn't exist.

===============================================================================
ARRAY TRAVERSAL USING FOR LOOP
===============================================================================

Best when index is needed.

*/

public class Arrays {

    public static void main(String[] args) {

        int arr[] = {10,20,30,40,50};

        System.out.println("Using For Loop:");

        for(int i = 0; i < arr.length; i++) {

            System.out.println(
                    "Index = " + i +
                    " Value = " + arr[i]
            );
        }


        /*
        =======================================================================
        ARRAY TRAVERSAL USING FOR-EACH LOOP
        =======================================================================

        Java Special Feature

        Syntax:

            for(type variable : array)

        Read as:

            For each value in array

        Advantages:
        ✔ Cleaner syntax
        ✔ No index handling

        Disadvantage:
        ✘ Index not available
        */

        System.out.println("\nUsing For-Each:");

        for(int value : arr) {

            System.out.println(value);
        }


        /*
        =======================================================================
        SUM OF ARRAY ELEMENTS
        =======================================================================
        */

        int sum = 0;

        for(int value : arr) {

            sum += value;
        }

        System.out.println("\nSum = " + sum);


        /*
        =======================================================================
        FIND MAXIMUM ELEMENT
        =======================================================================
        */

        int max = arr[0];

        for(int value : arr) {

            if(value > max) {

                max = value;
            }
        }

        System.out.println("Maximum = " + max);


        /*
        =======================================================================
        FIND MINIMUM ELEMENT
        =======================================================================
        */

        int min = arr[0];

        for(int value : arr) {

            if(value < min) {

                min = value;
            }
        }

        System.out.println("Minimum = " + min);


        /*
        =======================================================================
        CHARACTER ARRAY
        =======================================================================
        */

        char grades[] = {'A','B','C','D'};

        System.out.println("\nCharacter Array:");

        for(char grade : grades) {

            System.out.println(grade);
        }


        /*
        =======================================================================
        STRING ARRAY
        =======================================================================
        */

        String names[] = {
                "Utkarsh",
                "Rahul",
                "Aman"
        };

        System.out.println("\nString Array:");

        for(String name : names) {

            System.out.println(name);
        }


        /*
        =======================================================================
        MULTIDIMENSIONAL ARRAY (2D ARRAY)
        =======================================================================

        Think of rows and columns.

              0   1   2
            -----------
        0 |  1   2   3
        1 |  4   5   6
        2 |  7   8   9

        Syntax:

            int matrix[][]

        */

        int matrix[][] = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };

        System.out.println("\n2D Array:");

        for(int row = 0; row < matrix.length; row++) {

            for(int col = 0; col < matrix[row].length; col++) {

                System.out.print(
                        matrix[row][col] + " "
                );
            }

            System.out.println();
        }
    }
}


/*
===============================================================================
MEMORY REPRESENTATION
===============================================================================

int arr[] = {10,20,30,40};

Index:

      0    1    2    3
     -------------------
arr |10 |20 |30 |40 |
     -------------------

arr[0] -> 10
arr[1] -> 20
arr[2] -> 30
arr[3] -> 40

===============================================================================
ARRAY VS NORMAL VARIABLES
===============================================================================

Normal Variables:

    int a = 10;
    int b = 20;
    int c = 30;

Array:

    int arr[] = {10,20,30};

Advantage:

    Easier to manage.

===============================================================================
INTERVIEW QUESTIONS
===============================================================================

Q1. Does array store same data type?
Ans:
    Yes.

Q2. Index starts from?
Ans:
    0

Q3. Last index?
Ans:
    size - 1

Q4. Array size fixed or dynamic?
Ans:
    Fixed

Q5. Difference between length and length()?

Ans:

    length
        -> array property

    length()
        -> String method

Example:

    arr.length

    str.length()

Q6. What happens if index exceeds size?

Ans:

    ArrayIndexOutOfBoundsException

Q7. Can array store objects?

Ans:
    Yes

    String[]
    Scanner[]
    Student[]

===============================================================================
QUICK REVISION TABLE
===============================================================================

Declaration:

    int[] arr;

Creation:

    new int[5];

Initialization:

    {10,20,30}

Length:

    arr.length

First Index:

    0

Last Index:

    size - 1

Traversal:

    for loop
    for-each loop

Error:

    ArrayIndexOutOfBoundsException

Java Special:

    for(int x : arr)

===============================================================================
MEMORY TRICK
===============================================================================

Array = Same type elements

Index starts = 0

Last index = size - 1

Length = arr.length

For each:

    for(int x : arr)

2D Array:

    rows × columns

===============================================================================
*/