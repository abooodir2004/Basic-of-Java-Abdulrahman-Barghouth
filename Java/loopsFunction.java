import java.util.Scanner;

public class loopsFunction {
    public static void main(String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.println("Age for  looping");
        System.out.println("------------------");
        int age;
        System.out.println("Please enter your age: ");
        age= input.nextInt();
        

        int sum;
        sum =0;
        
        //  while(condition)
        //-------------------------------------------------------
        // while loop function
        // we using while loop when we do not know how many times we want to loop 
        // and if we want to loop the function , the condition must be true
        while (age < 0 || age >= 110)
        {
            System.out.println("the age  that you entered is invalid!, please try again");
            System.out.println("Please enter your age: ");
            age= input.nextInt();
        }

        //  for (initialization; condition; increment/decrement)
        //-------------------------------------------------------
        // for loop function
        // we using for loop when we know how many times we want to loop
        // and if we want to loop the function , the condition must be true
        for (int count=1;  count<=age; count++)
        {
            sum = sum + count;
            System.out.println("the  sum is "+sum);
        }
        System.out.println("-------the  last loops------------");
        System.out.println("the lsat sum that shown in for loops function is "+sum);

        // do{  code } while (condition);
        //-------------------------------------------------------
        // do while loop function
        // we using do while loop when we want to loop the function at least one time
        // and if we want to loop the function , the condition must be true

        int year;
        System.out.println("Please enter your year: ");
        year= input.nextInt();
        
        //------------------------------------------------------------------------------------------------------
        // noted , this code has a problem with the condition , you have to figure it out to know how to fix it
        //------------------------------------------------------------------------------------------------------
        do
        {
            if (year < 1900 || year > 2025) {
                System.out.println("the year that you entered is invalid!, please try again");
                System.out.println("Please enter your year: ");
                year = input.nextInt();
            }
        } while (year < 1900 || year > 2025);

        System.out.println("the year that you entered is valid!");



    }
    
}
