public class operator {
    public static void main(String[] args) {
       

        int a = 10, b = 3;

        // 1. Arithmetic Operators
        System.out.println("Arithmetic Operators:");
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));

        // 2. Unary Operators
        System.out.println("\nUnary Operators:");
        System.out.println("++a = " + (++a));
        System.out.println("b-- = " + (b--));
        System.out.println("After b-- value of b = " + b);

        // 3. Assignment Operators
        System.out.println("\nAssignment Operators:");
        int x = 5;
        x += 3;  
        System.out.println("x += 3 : " + x);
        x *= 2;
        System.out.println("x *= 2 : " + x);

        // 4. Relational Operators
        System.out.println("\nRelational Operators:");
        System.out.println("a > b : " + (a > b));
        System.out.println("a < b : " + (a < b));
        System.out.println("a == b : " + (a == b));
        System.out.println("a != b : " + (a != b));

        // 5. Logical Operators
        System.out.println("\nLogical Operators:");
        boolean p = true, q = false;
        System.out.println("p && q : " + (p && q));
        System.out.println("p || q : " + (p || q));
        System.out.println("!p : " + (!p));

        // 6. Bitwise Operators
        System.out.println("\nBitwise Operators:");
        int m = 5, n = 3;
        System.out.println("m & n = " + (m & n));
        System.out.println("m | n = " + (m | n));
        System.out.println("m ^ n = " + (m ^ n));
        System.out.println("~m = " + (~m));

        // 7. Shift Operators
        System.out.println("\nShift Operators:");
        System.out.println("m << 1 = " + (m << 1));
        System.out.println("m >> 1 = " + (m >> 1));

        // 8. Ternary Operator
        System.out.println("\nTernary Operator:");
        int max = (a > b) ? a : b;
        System.out.println("Max of a & b = " + max);
    }


    }

