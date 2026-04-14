
import java.util.Scanner;

class Person {
    String name;
    int age;
}



public class Basic_OOP {
    
    
    public static void main(String[] args)
    {
        Scanner reader = new Scanner(System.in);

        System.out.println("Enter number of Persons: ");
        int numOfPersons = reader.nextInt();

        Person[] NameList = new Person[numOfPersons];

        for(int i =0; i< NameList.length; i++)
        {
            Person person= new Person();

            System.out.println("Enter name of person "+(i+1)+": ");
            person.name = reader.next();

            System.out.println("Enter age of person "+(i+1)+": ");
            person.age = reader.nextInt();

            NameList[i] = person;

        }

        for(int i =0; i< NameList.length; i++)
        {
            System.out.println("Name of person "+(i+1)+": "+NameList[i].name);
            System.out.println("Age of person "+(i+1)+": "+NameList[i].age);
        }
        
        
    }
}
