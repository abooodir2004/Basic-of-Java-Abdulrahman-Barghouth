import java.util.Scanner; // this code is used to import the Scanner class from the java.util package

public class ScannerInput { // this code is used to create a class named Scanner
    public static void main(String[] args)
    {
        Scanner AnyThing = new Scanner(System.in); // this code is used to create a Scanner object that can read input from the console - Scanner (name) = new Scanner(System.in)
       
       
       System.out.print("is he/she a student? (true/false): "); 
       boolean isStudent = AnyThing.nextBoolean(); // this code is used to read a boolean value from the console - boolean (name) = (name of Scanner object).nextBoolean();

       
       System.out.print("Enter your name: "); // this code is used to read a string value from the console - String (name) = (name of Scanner object).next();
       String name = AnyThing.next(); // note: we can use nextLine() to read a string with spaces

       
       System.out.print("Enter your age: "); // this code is used to read an integer value from the console - int (name) = (name of Scanner object).nextInt();
       int age = AnyThing.nextInt();
       
       
       System.out.print("Enter your GPA: "); // this code is used to read a double value from the console - double (name) = (name of Scanner object).nextDouble();
       double GPA = AnyThing.nextDouble();
       
       
       System.out.print("Enter your CGPA: "); // this code is used to read a float value from the console - float (name) = (name of Scanner object).nextFloat();
       float CGPA = AnyThing.nextFloat();

       

       System.out.println("------------------------------------------------------");
       System.out.println("        The Information that you entered              "); // this code is used to print a message to the console
       System.out.println("the name that you entered is      : "+name); 
       System.out.println("The age that you entered is       : "+age);
       System.out.println("The GPA that you entered is       : "+GPA);
       System.out.println("The CGPA that you entered is      : "+CGPA);
       System.out.println("is he/she a student?              : "+isStudent);
       
    }
}