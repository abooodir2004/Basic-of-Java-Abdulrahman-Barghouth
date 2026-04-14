// public class MyClass{}
// public MyClass(){ // code }
class main
{

    private String name;
    private int age;

    public main()
    {
        System.out.println("Hello I am a constructor");
    }

    // Constructor with parameters
    public main(String name , int age)
    {
        this.name = name;
        this.age = age;
    }

    void display()
    {
        System.out.println("Name : "+name);
        System.out.println("Age  : "+age);
    }

    void setName(String name)
    {
        this.name = name;
    }
    void setAge(int age)
    {
        this.age = age;
    }

}

public class Constructor
{
    public static void main(String[] args) {
        {
            // Creating an object of Constructor class using default constructor
            main ob1 = new main();
            System.out.println("Object created using default constructor");
            ob1.setName("Tahoe");
            ob1.setAge(15);
            ob1.display();
            // Creating an object of Constructor class using parameterized constructor
            System.out.println("----------------------------------------");
            main ob2 = new main("Abdulrahman", 20);
            System.out.println("Object created using parameterized constructor");
            ob2.display();
        }
    }
}