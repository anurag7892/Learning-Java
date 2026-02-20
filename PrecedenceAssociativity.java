public class PrecedenceAssociativity {
    public static void main(String[] args) {

        int a = 10, b = 5, c = 2;

        // -------------------------------
        // 1. Parentheses ()
        // Precedence: Highest
        // Associativity: Left to Right
        // -------------------------------
        int p = (a + b) * c;   // () forces a + b to evaluate first


        // -------------------------------
        // 2. Unary Operators: +, -, ++, --, !
        // Precedence: High (after parentheses)
        // Associativity: Right to Left
        // -------------------------------
        int u = ++a + b;       // ++a evaluated first because unary has high precedence


        // -------------------------------
        // 3. Multiplicative: *, /, %
        // Precedence: Higher than +, -
        // Associativity: Left to Right
        // -------------------------------
        int m = a + b * c;     // b * c first, then a + (result)


        // -------------------------------
        // 4. Additive: +, -
        // Precedence: Lower than *, /
        // Associativity: Left to Right
        // -------------------------------
        int ad = a - b - c;    // (a - b) first → then result - c


        // -------------------------------
        // 5. Relational: <, >, <=, >=
        // Precedence: Lower than +, -
        // Associativity: Left to Right
        // -------------------------------
        boolean r = a > b + c; // b + c first, then a > result


        // -------------------------------
        // 6. Equality: ==, !=
        // Precedence: Lower than relational
        // Associativity: Left to Right
        // -------------------------------
        boolean eq = a == b + c; // b + c first, then compare


        // -------------------------------
        // 7. Logical AND: &&
        // Precedence: Lower than ==, !=
        // Associativity: Left to Right
        // -------------------------------
        boolean land = (a > b) && (b > c); // both sides checked left → right


        // -------------------------------
        // 8. Logical OR: ||
        // Precedence: Lower than &&
        // Associativity: Left to Right
        // -------------------------------
        boolean lor = (a > b) || (b < c);


        // -------------------------------
        // 9. Ternary Operator ?: 
        // Precedence: Very low
        // Associativity: Right to Left
        // -------------------------------
        String t = (a > b) ? "A is bigger" : "B is bigger";


        // -------------------------------
        // 10. Assignment Operators: =, +=, -=, *=, /= 
        // Precedence: Lowest (last evaluated)
        // Associativity: Right to Left
        // -------------------------------
        int assign = a = b = c;  // b = c first, then a = result


        // PRINT RESULTS
        System.out.println("Parentheses p: " + p);
        System.out.println("Unary u: " + u);
        System.out.println("Multiplicative m: " + m);
        System.out.println("Additive ad: " + ad);
        System.out.println("Relational r: " + r);
        System.out.println("Equality eq: " + eq);
        System.out.println("Logical AND: " + land);
        System.out.println("Logical OR: " + lor);
        System.out.println("Ternary: " + t);
        System.out.println("Assignment: " + assign);
    }
}
