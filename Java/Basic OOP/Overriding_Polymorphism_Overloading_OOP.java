// overriding in OOp means that a subclass can provide a specific implementation of a method that is already defined in its superclass.
// This allows for dynamic method dispatch, where the method that gets executed is determined at runtime based on the actual object type.

class Person
{
    private String name;
    private int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    public void setAge(int age) {
        this.age = age;
    }

    public String whoAmI()
    {
        return "I am a person";
    }
    

    // Overloaded method to print data with parameters
    // This method is an example of method overloading, where the same method name is used

    //--------------------------------------
    // overloaded methods must have different parameter lists
    // can change the return type of the method, but it is not considered overloading.
    // can change the access modifier of the method, but it is not considered overloading.
    //--------------------------------------
    public void PrintData(String name , int age)
    {
        System.out.println("------Person Details with data---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }

    public void PrintData()
    {
        System.out.println("------Person Details without data---");
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
    }


}

class Teacher extends Person
{
    float salary;

    public Teacher(String name , int age, float salary)
    {
        super(name, age); // Call the constructor of the superclass Person
        this.salary = salary;
    }

    public float getSalary() {
        return salary;
    }

    public void setSalary(float salary) {
        this.salary = salary;
    }

    @Override
    public String whoAmI() // Overriding the whoAmI method from Person class
    {
        return "I am a Teacher";
    }
}

class Manager extends Person
{
    float bounds;

    public Manager(String n , int a , float b)
    {
        super(n,a); // Call the constructor of the superclass Person
        this.bounds = b;
    }

    public float getBounds()
    {
        return bounds;
    }

    public void setBounds(float bound)
    {
        this.bounds = bound;
    }

    @Override
    public String whoAmI() // Overriding the whoAmI method from Person class
    {
        return "I am a Manager";
    }


}

public class Overriding_Polymorphism_Overloading_OOP {
    // Polymorphism allows methods to be called on objects of different types, and the correct method implementation is determined at runtime.
    // In this case, the whoAmI method is overridden in both Teacher and Manager classes, allowing for specific behavior based on the object type.

    // The PrintDataPerson method takes a Person object and prints its details, demonstrating polymorphism.

    public static void PrintDataPerson(Person p)
    {
        System.out.println(p.getName() + " is a person with age: " + p.getAge() + " and he says " + p.whoAmI());
    }

    public static void PrintData(Person p)
    {
        if (p instanceof Teacher) 
        {
            Teacher t = (Teacher) p; 
            System.out.println(t.getName() + " is a teacher with age: " + t.getAge() + " and salary: " + t.getSalary() + " and he says " + t.whoAmI());
        } 
        else if (p instanceof Manager) 
        {
            Manager m = (Manager) p; 
            System.out.println(m.getName() + " is a manager with age: " + m.getAge() + " and bounds: " + m.getBounds() + " and he says " + m.whoAmI());
        } 
        else 
        {
            System.out.println(p.getName() + " is a person with age: " + p.getAge() + " and he says " + p.whoAmI());
        }
    }
    public static void main(String[]args)
    {
        Teacher ob1 = new Teacher("John", 30, 50000.0f);
        System.out.println("------Teacher Details---");
        System.out.println("Name:     "+ ob1.getName());
        System.out.println("Age:      "+ ob1.getAge());
        System.out.println("Salary:   "+ ob1.getSalary());
        System.out.println("Who am I? "+ ob1.whoAmI());
        //System.out.println(new Teacher("Jane", 35, 60000.0f).whoAmI());

        System.out.println("\n------Manager Details---");
        Manager ob2 = new Manager("Abdulrahman", 40, 100000.0f);
        System.out.println("Name:     "+ ob2.getName());
        System.out.println("Age:      "+ ob2.getAge());
        System.out.println("Bounds:   "+ ob2.getBounds());
        System.out.println("Who am I? "+ ob2.whoAmI());
        //System.out.println(new Manager("Sarah", 45, 120000.0f).whoAmI());

        System.out.println("\n------Using PrintDataTeacher and PrintDataManager methods---"); // Demonstrating polymorphism
        PrintDataPerson(new Teacher("Abdulrahman", 20, 30000.0f));
        PrintDataPerson(new Manager("Rami", 53, 150000.0f));
        System.out.println("\n------Using PrintDataPerson method---"); // Demonstrating polymorphism with Person class
        PrintDataPerson(new Person("Kareem", 17));

        //--------------------------------------------------------

        System.out.println("\n------Using Array of Person objects---");

        Person[] P1 = new Person[3];

        P1[0] = new Teacher("Ali", 28, 45000.0f);
        P1[1] = new Manager("Omar", 50, 200000.0f);
        P1[2] = new Person("Fatima",24);

        for(int i=0; i< P1.length; i++)
        {
            System.out.println("Person " + (i+1) + ": " + P1[i].getName() + ", Age: " + P1[i].getAge() + ", Who am I? " + P1[i].whoAmI());
        }

        System.out.println("\n------Using PrintData method with polymorphism---");
        PrintData(P1[0]); // Teacher
        PrintData(P1[1]); // Manager
        PrintData(P1[2]); // Person


        System.out.println("\n------Using PrintData method with Person object---");
        Person p = new Person("Rayan", 27);

        p.PrintData(); // Calls the PrintData method of Person class
        p.PrintData(p.getName(), p.getAge()); // Calls the overloaded PrintData method with parameters
        
    }
    
}
