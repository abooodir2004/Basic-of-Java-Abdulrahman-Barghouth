public class PrintfMethod {
    public static void main(String[] args)
    {
        {
            String name="Abdulrahman";
            String name2="Rami";
            String name3="Barghouth";

            int age=20;
            float GPA =3.52f;
            char grade='A';
            boolean isStudent=true;
            // printf method
            // %n is used to print a new line
            // %s is used to print a string
            // %d is used to print a number
            // %f is used to print a float number
            // %c is used to print a character
            // %b is used to print a boolean value
        
            System.out.printf("My full name is %n%s%n%s%n%s",name,name2,name3);
            System.out.printf("%nI am %d years old",age);
            System.out.printf("%nMy current GPA is %.2f with grade %c",GPA ,grade); // with 2 decimal points
            System.out.printf("%nYes, it is %b that I am a student", isStudent);
            }
    }

}
