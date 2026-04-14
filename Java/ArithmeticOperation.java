import java.util.Scanner;

public class ArithmeticOperation {
    public static void main(String args[])
    { // ( + , - , * , / , % )
    // Priority in Arithmetic Operations
    // 1. Parentheses ( )
    // 2. Exponentiation ^
    // 3. Multiplication * and Division /
    // 4. Addition + and Subtraction -
    // 5. Modulus %

        Scanner nums = new Scanner(System.in);

        System.out.print("Enter two numbers: ");
        double num1 = nums.nextDouble();
        double num2 = nums.nextDouble();

        System.out.println("--------------------------------------");
        System.out.println("num1 + num2 = "+(num1 + num2));
        System.out.println("num1 - num2 = "+(num1 - num2));
        System.out.println("num1 * num2 = "+(num1 * num2));
        System.out.println("num1 / num2 = "+(num1 / num2));
        System.out.println("num1 % num2 = "+(num1 % num2));

        // Modulus %
        // number % same number = 0
        // small number % big number = small number
        // big number % small number = remainder of big number / small number

        

        
    }
}
