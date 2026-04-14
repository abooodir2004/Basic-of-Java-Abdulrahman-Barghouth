import java.util.Scanner;
public class Exception_OOP {
    public static void main(String [] args)
    {
    Scanner Number = new Scanner(System.in);

    System.out.println("Please Enter Number : ");
    // the mean of try and catch is to handle exceptions that may occur during the execution of the code.
    // if an exception occurs, the code inside the catch block will be executed instead of the code that caused the exception.
    // the finally block will always be executed, regardless of whether an exception occurred or not.
    // this is useful for cleaning up resources or performing any necessary actions after the try-catch

    try 
    {
        int Num = Number.nextInt();
        System.out.println("The number that you entered is "+ Num); 
    } 
    catch (Exception e)
    {
        System.out.println("Something went wrong , Please try again later");
    } 
    finally
    {
        System.out.println("Hello World");
        System.out.println("Hello Abdulrahman");
    }
}
    
}
