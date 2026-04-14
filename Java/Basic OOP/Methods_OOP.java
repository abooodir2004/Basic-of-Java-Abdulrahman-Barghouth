
class Person
{
    public String name; // instance variables
    public int age; // instance variables

    void printSalam()
    {
        System.out.println("Salam alaikum "+ name+", your age is "+ age);
    }

    int getBarthYear()
    {
        int  year = 2025; // local variables
        year -= age;
        System.out.println("Your birth year is "+ year+ " for "+ name);
        return year;
    }

    void setName(String N)
    {
        this.name = N; // 'this' refers to the current object
    }

    void setAge(int A)
    {
        this.age = A; // 'this' refers to the current object
    }
}


public class Methods_OOP
{
    public static void main(String[] args)
    {

        Person ob1 = new Person();
        Person ob2 = new Person();
        Person ob3 = new Person();
        ob1.name = "Abdulrahman";
        ob1.age = 20;

        ob2.name = "Abdulkareem";
        ob2.age = 17;

        ob1.printSalam();
        ob1.getBarthYear();

        ob2.printSalam();
        ob2.getBarthYear();

        ob3.setName("Rami");
        ob3.setAge(53);
        ob3.printSalam();
        ob3.getBarthYear();
        
    }
}