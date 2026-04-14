import java.util.Scanner;

public class BMI {
     public static void main(String[] args) {
        Scanner NAWH = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = NAWH.next();

        System.out.print("Enter your age: ");
        int age = NAWH.nextInt();

        System.out.print("Enter your weight: ");
        double weight = NAWH.nextDouble();

        System.out.print("Enter your height: ");
        double height = NAWH.nextDouble();

        double BMI = weight / (height * height);

        System.out.println("------------Information for BMI-------------");

        System.out.printf("Your Name is   : %s", name);
        System.out.printf("%nYour age is    : %d years old", age);
        System.out.printf("%nYour weight is : %.2f KG", weight);
        System.out.printf("%nYour height is : %.2f M", height);
        System.out.printf("%nYour BMI is    : %.2f", BMI);

        // Categorize BMI using if conditions and logical AND
        System.out.println("\n------------BMI Category-------------");
        if (BMI < 18.5) {
            System.out.println("You are Underweight.");
        } else if (BMI >= 18.5 && BMI < 24.9) {
            System.out.println("You have a Normal weight.");
        } else if (BMI >= 25 && BMI < 29.9) {
            System.out.println("You are Overweight.");
        } else if (BMI >= 30) {
            System.out.println("You are Obese.");
        }
        
    }
}


