import java.util.Scanner;

public class CalMarks {
     public static void main(String args[])
    {

        double TotalMarks;
        Scanner Total = new Scanner(System.in);

        System.out.print("Enter the mark of the first subject : ");
        double Subject1 = Total.nextDouble();

        System.out.print("Enter the mark of the second subject: ");
        double Subject2 = Total.nextDouble();

        System.out.print("Enter the mark of the third subject : ");
        double Subject3 = Total.nextDouble();

        TotalMarks = Subject1 + Subject2 + Subject3;

        System.out.println("----------------------------------------");
        System.out.println("the information of the marks of Subjects");

        System.out.println("The mark of the first subject  : "+Subject1);
        System.out.println("The mark of the second subject : "+Subject2);
        System.out.println("The mark of the third subject  : "+Subject3);
        System.out.println("-----------------------------------------");
        System.out.println("The total marks of the three subjects : "+TotalMarks);

    }
    
}
