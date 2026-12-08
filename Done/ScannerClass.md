import java.util.Scanner;

public class ScannerClass {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a byte value: ");
        byte b = sc.nextByte();

        System.out.print("Enter a short value: ");
        short s = sc.nextShort();

        System.out.print("Enter an int value: ");
        int i = sc.nextInt();

        System.out.print("Enter a long value: ");
        long l = sc.nextLong();

        System.out.print("Enter a float value: ");
        float f = sc.nextFloat();

        System.out.print("Enter a double value: ");
        double d = sc.nextDouble();

        System.out.print("Enter a boolean value (true/false): ");
        boolean bool = sc.nextBoolean();

        System.out.print("Enter a single word: ");
        String word = sc.next();

        sc.nextLine(); // consume leftover newline

        System.out.print("Enter a complete line: ");
        String line = sc.nextLine();

        System.out.print("Enter a character: ");
        char ch = sc.next().charAt(0);

        System.out.println("\n===== OUTPUT =====");

        System.out.println("Byte    : " + b);
        System.out.println("Short   : " + s);
        System.out.println("Int     : " + i);
        System.out.println("Long    : " + l);
        System.out.println("Float   : " + f);
        System.out.println("Double  : " + d);
        System.out.println("Boolean : " + bool);
        System.out.println("Word    : " + word);
        System.out.println("Line    : " + line);
        System.out.println("Char    : " + ch);

        sc.close();
    }
}

/* 
Sample Input
10
200
5000
10000000000
12.5
99.99
true
Utkarsh
Hello Java Programming
A 
 */


