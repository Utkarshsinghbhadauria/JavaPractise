
  /*
===============================================================================
                    ADVANCED ARRAY NOTES & INTERVIEW TRAPS
===============================================================================

1. ARRAY IS AN OBJECT
===============================================================================

Many beginners think arrays are primitive types.

WRONG.

Even:

    int[] arr = new int[5];

creates an OBJECT on Heap memory.

arr is NOT the array itself.

arr is a REFERENCE VARIABLE
which stores the address/reference of array object.


Memory View:

Stack                    Heap

arr ---------> [0][0][0][0][0]

===============================================================================
2. REFERENCE VARIABLE CONCEPT
===============================================================================

int[] arr1 = {10,20,30};

int[] arr2 = arr1;

Now both references point to SAME array.

arr2[0] = 999;

System.out.println(arr1[0]);

Output:

999

Why?

Because arr1 and arr2 refer to same array object.

Memory:

arr1 ----\
          \
           ---> [999][20][30]
          /
arr2 ----/

===============================================================================
3. == VS equals()
===============================================================================

int[] a = {1,2,3};
int[] b = {1,2,3};

System.out.println(a == b);

Output:

false

Reason:

== compares references.

Both arrays are different objects.

For content comparison:

Arrays.equals(a,b)

Output:

true

===============================================================================
4. ARRAY LENGTH PROPERTY
===============================================================================

Correct:

arr.length

Wrong:

arr.length()

length is PROPERTY

NOT method.

String uses:

str.length()

Array uses:

arr.length

===============================================================================
5. ARRAY SIZE CAN BE VARIABLE AT CREATION
===============================================================================

int n = 100;

int[] arr = new int[n];

Valid.

But after creation:

Size CANNOT change.

===============================================================================
6. ARRAYS ARE FIXED SIZE
===============================================================================

int[] arr = new int[5];

After creation:

Cannot become size 10.

Need:

ArrayList

for dynamic resizing.

===============================================================================
7. ARRAY COPY
===============================================================================

Method 1:

int[] copy = arr.clone();

Method 2:

int[] copy = Arrays.copyOf(arr, arr.length);

Method 3:

System.arraycopy(
        arr,
        0,
        copy,
        0,
        arr.length
);

===============================================================================
8. SHALLOW COPY VS DEEP COPY
===============================================================================

Primitive Array:

int[] arr = {1,2,3};

int[] copy = arr.clone();

Creates separate array object.

Changing copy won't affect original.


Object Array:

Student[] s1 = new Student[3];

clone() copies references.

Objects themselves are shared.

This is called shallow copy.

===============================================================================
9. PASSING ARRAY TO METHOD
===============================================================================

public static void printArray(int[] arr)
{
    for(int x : arr)
    {
        System.out.println(x);
    }
}

Call:

printArray(arr);

Arrays are passed by value of reference.

Meaning:

Method gets copy of reference.

Both refer to same array object.

===============================================================================
10. RETURNING ARRAY FROM METHOD
===============================================================================

public static int[] getArray()
{
    return new int[]{1,2,3};
}

Valid.

Methods can return arrays.

===============================================================================
11. ARRAY OF OBJECTS
===============================================================================

String[] names =
{
    "Utkarsh",
    "Rahul"
};

Student[] students =
{
    new Student(),
    new Student()
};

Arrays can store objects.

===============================================================================
12. MULTIDIMENSIONAL ARRAY
===============================================================================

int[][] matrix =
{
    {1,2,3},
    {4,5,6},
    {7,8,9}
};

Think:

Rows and Columns

matrix[1][2]

Row 1
Column 2

Value = 6

===============================================================================
13. JAGGED ARRAY
===============================================================================

Different row sizes.

int[][] arr =
{
    {1,2},
    {3,4,5},
    {6}
};

Valid in Java.

Row lengths:

2
3
1

Need not be equal.

===============================================================================
14. ANONYMOUS ARRAY
===============================================================================

new int[]{10,20,30}

No reference variable.

Example:

sum(new int[]{10,20,30});

Used once and discarded.

===============================================================================
15. ARRAYS CLASS (IMPORTANT)
===============================================================================

import java.util.Arrays;

Sort:

Arrays.sort(arr);

Print:

Arrays.toString(arr);

Compare:

Arrays.equals(a,b);

Copy:

Arrays.copyOf(arr,n);

Fill:

Arrays.fill(arr,100);

Binary Search:

Arrays.binarySearch(arr,key);

===============================================================================
16. DEFAULT VALUES
===============================================================================

byte[]      -> 0
short[]     -> 0
int[]       -> 0
long[]      -> 0L

float[]     -> 0.0f
double[]    -> 0.0

char[]      -> '\u0000'

boolean[]   -> false

String[]    -> null

Object[]    -> null

===============================================================================
17. COMMON BEGINNER MISTAKES
===============================================================================

Mistake #1

int arr[5];

C++ syntax

INVALID in Java

Correct:

int[] arr = new int[5];

-------------------------------------------------------------------------------

Mistake #2

arr.length()

Wrong

Correct:

arr.length

-------------------------------------------------------------------------------

Mistake #3

arr = {1,2,3};

Wrong after declaration

Correct:

arr = new int[]{1,2,3};

-------------------------------------------------------------------------------

Mistake #4

Accessing invalid index

arr[5]

when size = 5

Indexes:

0 1 2 3 4

Leads to:

ArrayIndexOutOfBoundsException

-------------------------------------------------------------------------------

Mistake #5

Using negative index

arr[-1]

Java does NOT support negative indexing.

===============================================================================
18. COMMON MISCONCEPTIONS
===============================================================================

❌ Array size starts from 1

✔ Array index starts from 0


❌ Arrays can grow automatically

✔ Arrays are fixed size


❌ arr stores data

✔ arr stores reference


❌ == compares array contents

✔ == compares references


❌ clone() always creates deep copy

✔ For object arrays it creates shallow copy


❌ length() for arrays

✔ length property


❌ Arrays and ArrayList are same

✔ Different data structures

===============================================================================
19. ARRAY VS ARRAYLIST
===============================================================================

Array

✔ Faster
✔ Fixed size
✔ Primitive support

ArrayList

✔ Dynamic size
✔ Rich methods
✔ Stores objects
✔ Resizable

===============================================================================
20. INTERVIEW ONE-LINERS
===============================================================================

Q. Is array object in Java?

Ans:
Yes.

-------------------------------------------------------------------------------

Q. Where are arrays created?

Ans:
Heap Memory.

-------------------------------------------------------------------------------

Q. Can method return array?

Ans:
Yes.

-------------------------------------------------------------------------------

Q. Can array size change?

Ans:
No.

-------------------------------------------------------------------------------

Q. What does arr.length return?

Ans:
Size of array.

-------------------------------------------------------------------------------

Q. Difference between Arrays and ArrayList?

Ans:
Array = fixed size
ArrayList = dynamic size

-------------------------------------------------------------------------------

Q. Default value of int array?

Ans:
0

-------------------------------------------------------------------------------

Q. Default value of String array?

Ans:
null

-------------------------------------------------------------------------------

Q. Index of first element?

Ans:
0

-------------------------------------------------------------------------------

Q. Last index?

Ans:
length - 1

===============================================================================
FINAL REVISION
===============================================================================

Array = Object

arr = Reference Variable

Index starts = 0

Last index = length - 1

Size = Fixed

Length = arr.length

Compare contents = Arrays.equals()

Copy = clone() / copyOf()

Sort = Arrays.sort()

Print = Arrays.toString()

2D Array = Rows + Columns

Jagged Array = Different row sizes

ArrayList = Dynamic version of Array

===============================================================================
*/
