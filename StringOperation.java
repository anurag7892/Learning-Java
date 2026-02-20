import java.util.*;

public class StringOperation{
    public static void main(String[] args) {

        // -----------------------------
        // 1. String Declaration
        // -----------------------------
        String name = "Vasant";
        System.out.println("1. String: " + name);

        // -----------------------------
        // 2. Taking Input
        // -----------------------------
        Scanner sc = new Scanner(System.in);
        System.out.print("\nEnter a word (next): ");
        String word = sc.next(); // single word
        sc.nextLine(); // buffer clear
        System.out.print("Enter a sentence (nextLine): ");
        String sentence = sc.nextLine(); // full line

        System.out.println("Word: " + word);
        System.out.println("Sentence: " + sentence);

        // -----------------------------
        // 3. String Length
        // -----------------------------
        System.out.println("\n3. Length of sentence: " + sentence.length());

        // -----------------------------
        // 4. Concatenation
        // -----------------------------
        String fullName = name + " " + word;
        System.out.println("4. Concatenation: " + fullName);
        System.out.println("Using concat(): " + name.concat(word));

        // -----------------------------
        // 5. charAt()
        // -----------------------------
        System.out.println("\n5. charAt(1): " + name.charAt(1));

        // -----------------------------
        // 6. substring()
        // -----------------------------
        System.out.println("\n6. substring(0, 3): " + name.substring(0, 3));

        // -----------------------------
        // 7. equals() vs ==
        // -----------------------------
        String a = "Hello";
        String b = "Hello";
        System.out.println("\n7. equals(): " + a.equals(b));
        System.out.println("7. == operator: " + (a == b));

        // -----------------------------
        // 8. toUpperCase() / toLowerCase()
        // -----------------------------
        System.out.println("\n8. Uppercase: " + name.toUpperCase());
        System.out.println("8. Lowercase: " + name.toLowerCase());

        // -----------------------------
        // 9. replace()
        // -----------------------------
        String rep = "banana";
        System.out.println("\n9. Replace 'a' with 'o': " + rep.replace('a', 'o'));

        // -----------------------------
        // 10. split()
        // -----------------------------
        String fruits = "apple,mango,banana";
        String[] arr = fruits.split(",");
        System.out.println("\n10. split():");
        for (String f : arr) {
            System.out.println(" - " + f);
        }

        // -----------------------------
        // 11. contains()
        // -----------------------------
        System.out.println("\n11. Contains 'Java'? " + sentence.contains("Java"));

        // -----------------------------
        // 12. StringBuilder
        // -----------------------------
        System.out.println("\n12. StringBuilder:");
        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" World"); // fast modification
        System.out.println(" - " + sb);
      

    }

}
