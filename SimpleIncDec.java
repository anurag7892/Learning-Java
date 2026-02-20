import java.util.Scanner;

public class SimpleIncDec {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int a = sc.nextInt();

        System.out.println("Original: " + a);

        System.out.println("++a = " + (++a));  // Pre-increment
        System.out.println("a++ = " + (a++));  // Post-increment
        System.out.println("After a++ = " + a);

        System.out.println("--a = " + (--a));  // Pre-decrement
        System.out.println("a-- = " + (a--));  // Post-decrement
        System.out.println("After a-- = " + a);

        sc.close();
    }
}
