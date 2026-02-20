import java.util.Scanner;
public class User_input {

    public static void main(String[] args) {
        System.out.println("It Works");
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter Number 1");
        int a = sc.nextInt();
        System.out.println("Enter number 2");
        int b = sc.nextInt();
        int sum = a+b;
        System.out.println("the sum of these number is:");
        System.out.println(sum);
        boolean b1 = sc.hasNextInt();
        
        System.out.println(b1);
        

    }
}
