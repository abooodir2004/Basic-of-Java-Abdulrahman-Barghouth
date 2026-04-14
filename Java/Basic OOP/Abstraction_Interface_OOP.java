// Abstraction and Interface in Java
// Abstraction: Hiding implementation details and showing only essential features
// Interface: A reference type in Java that can contain only constants, method signatures, default methods, static methods, and nested types


// Abstraction syntax:
// abstract class ClassName {
//     abstract void method1();
//     abstract void method2();
//     void method3() {
//         Implementation of method3
//     }
// }
// Abstract class syntax:
// class ClassName extends AbstractClassName {
//     @Override
//     public void method1() {
// Implementation of method1
//     }
//     @Override
//     public void method2() {
// Implementation of method2
//     }
//     @Override
//     public void method3() {
// Implementation of method3
//     }
//     }

//--------------------------------------------------

// Interface syntax:
// class InterfaceName {

//     void method1(); 
//     void method2();
//     default void method3() }

// class MyClass implements InterfaceName {
//     @Override
//     public void method1() {
// Implementation of method1
//     }
//     @Override
//     public void method2() {
// Implementation of method2
//     }
//     @Override

class Person 
{
    private String name;
    private int age;

    // Constructor
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Getter for name
    public String getName() {
        return name;
    }
    // Setter for name
    public void setName(String name) {
        this.name = name;
    }
    // Getter for age
    public int getAge() {
        return age;
    }
    // Setter for age
    public void setAge(int age) {
        this.age = age;
    }

    // Abstract method
    public void displayInfo()
    {
        System.out.println("Person Name: " + name + ", Age: " + age);
    }
}

interface Displayable {
    String getMyDetails();
}

class Teacher extends Person implements Displayable // Implementing Displayable interface
{
    private String subject;

    // Constructor
    public Teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
    }

    // Getter for subject
    public String getSubject() {
        return subject;
    }
    // Setter for subject
    public void setSubject(String subject) {
        this.subject = subject;
    }

    // Overriding displayInfo method
    @Override
    public void displayInfo() {
        System.out.println("Teacher Name: " + getName() + ", Age: " + getAge() + ", Subject: " + subject);
    }

    // Implementing getMyDetails from Displayable interface
    @Override
    public String getMyDetails() {
        return "Teacher Name: " + getName() + ", Age: " + getAge() + ", Subject: " + subject;
    }
}

interface Display
{
    String getDetails();
}
class Student extends Person implements Display // Implementing Displayable interface
{
    private String grade;

    // Constructor
    public Student(String name, int age, String grade) {
        super(name, age);
        this.grade = grade;
    }

    // Getter for grade
    public String getGrade() {
        return grade;
    }
    // Setter for grade
    public void setGrade(String grade) {
        this.grade = grade;
    }

    // Overriding displayInfo method
    @Override
    public void displayInfo() {
    System.out.println("Student Name: " + getName() + ", Age: " + getAge() + ", Grade: " + grade);    
    }

    @Override
    public String getDetails() {
        return "Student Name: " + getName() + ", Age: " + getAge() + ", Grade: " + grade;
    }
}
public abstract  class Abstraction_Interface_OOP
{
    // This class is abstract and serves as a base for other classes
    // It does not contain any methods or properties, but it can be extended by other classes.
    public abstract void displayInfo();
    // The displayInfo method is abstract, meaning that any class that extends this class must provide an implementation for this method.

    public static void TestPrintData(Displayable d)
    {
        System.out.println(d.getMyDetails());
    }

    public static void TestPrintData2(Display ob)
    {
        System.out.println(ob.getDetails());
    }
    public static void main(String [] args)
    {
        // Creating objects of Student and Teacher classes
        // These objects will demonstrate polymorphism and method overriding.
        Student ob1 = new Student("Abdulkareem", 20 , "A+");
        Teacher ob2 = new Teacher("Abdulrahman", 30, "Programming");
        Person ob3 = new Student("Fatima", 22, "B");

        

        ob1.displayInfo();
        ob2.displayInfo();
        ob3.displayInfo();

        // The displayInfo method is called on each object, which will invoke the overridden method in the respective class.
        // This demonstrates polymorphism, where the same method can behave differently based on the object type.

        System.out.println("--------Testing with the interface function--------");

        Abstraction_Interface_OOP.TestPrintData(new Teacher("Rami", 53, "Live"));
        Abstraction_Interface_OOP.TestPrintData2(new Student("Sara", 25, "A"));
    }

}