import java.util.Scanner;

public class Condition {
    public static void main(String[] args)
    {
        Scanner reader = new Scanner (System.in);

        String name;
        int age;
        int ID;

        System.out.println("Enter your name: ");
        name = reader.next();

        System.out.println("Enter our age: ");
        age = reader.nextInt();

        System.out.println("Enter your ID: ");
        ID = reader.nextInt();

        // == is used to check if two values are equal
        // < is used to check if the left value is less than the right value
        // > is used to check if the left value is greater than the right value
        // <= is used to check if the left value is less than or equal to the right value
        // >= is used to check if the left value is greater than or equal to the right value
        // != is used to check if two values are not equal
        
        //------------------------------------------------------
        // || (or)  is used to check if either of the two conditions is true
        // && (and) is used to check if both of the two conditions are true
        // ! (not)  is used to check if the condition is false
        // if (condition) { // if the condition is true do this
        
        //------------------------------------------------------

        // name.equalsIgnoreCase("Abdulrahman") // check if the name is equal to "Abdulrahman" ignoring case

        
        if ( name.equals("Abdulrahman") && age == 20) // check if age is negative or too young

        {
            System.out.println("Hello my name is "+name+" and I am "+age+" years old."); // if the condition is true print this message
            System.out.println("my ID is "+ID); // print the ID
            return; // exit the program
        }
        else 
        {
            System.out.println("are you sure you are abdulrahman ?"); // if the condition is false print this message
        }

        if (name.equalsIgnoreCase(""))
        {
            System.out.println("your name is empty! ");
        }

        if( age > 0 && age< 13)// if your age between 0 and 12 you are a child
        {
            System.out.println(name+" are a child! ");
        }

        else if (age>= 13 && age< 18) // if your age between 13 and 17 you are a teenager
        {
            System.out.println(name+" are a teenager! ");
        } 

        else if (age>=18 && age<= 100) // if your age is 18 or more you are an adult
        {
            System.out.println(name+" are a an adult! ");
        } 
        else
        {
            System.out.println("invalid age! ");
        }


        if (name.equalsIgnoreCase("Abdulrahman") || name.equalsIgnoreCase("Rami"))
        {
            System.out.println("your name is Abdulrahman or Rami! "+name);
        }
        
        else
        {
            System.out.println("invalid name! ");
        }


        if (!(name.contentEquals("kareem") && age ==17))
        {
            System.out.println("your name is not kareem and your age is not 17! ");
        }
        else
        {
            System.out.println("your name is kareem or your age is 17! ");
        }



    }
}
