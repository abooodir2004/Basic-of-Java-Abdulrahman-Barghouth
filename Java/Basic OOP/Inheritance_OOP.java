// Inheritance in Java is a mechanism where one class can inherit fields and methods from another class.
// This allows for code reusability and establishes a relationship between classes.
// for example, a Student class can inherit from a Person class, meaning that the Student class will have access to the properties and methods defined in the Person class.
// the mean of the private keyword is that the variable or method is accessible only within the class it is declared in.
// The private keyword restricts access to the variable or method to the class itself, preventing it from being accessed directly from outside the class.
// The public keyword means that the variable or method is accessible from any other class.
// The protected keyword means that the variable or method is accessible within its own package and by subclasses.
// The default access modifier (no keyword) means that the variable or method is accessible only within its own package.

// from the slides
// -----------------------
// models the is-a relationship
// Inheritance is a mechanism in object-oriented programming that allows one class (the subclass or derived class) to inherit fields and methods from another class (the superclass or base class).

class Person // Base class or parent class of the superclass
{
    private String name;
    private int age;

    public Person(String name, int age)
    {
        this.name = name;
        this.age = age;
    }

    public String getName()
    {
        return name;
    }

    public int getAge()
    {
        return age;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public void setAge(int age)
    {
        this.age = age;
    }
}

class Student extends Person // Inherits from Person class and it the subclass of Person
{
    private int studentID;
    private int grade;

    public Student(String name ,int age , int studentID, int grade)
    {
        super(name, age); // Call the constructor of the Person class with default values
        this.studentID = studentID;
        this.grade = grade;
    }

    public int getStudentID()
    {
        return studentID;
    }

    public int getGrade()
    {
        return grade;
    }

    public void setStudentID(int studentID)
    {
        this.studentID = studentID;
    }

    public void setGrade(int grade)
    {
        this.grade = grade;
    }

    public void displayStudentInfo()
    {
        System.out.println("------------------- Student Information ------------------");
        System.out.println("Student Name: " + getName());
        System.out.println("Age         : " + getAge());
        System.out.println("Student ID  : " + studentID);
        System.out.println("Grade       : " + grade);
        System.out.println("----------------------------------------------------------");
    }
}
// Student is a Person, so it inherits the properties of Person.

class Teacher extends Person
// Teacher is another subclass of Person, inheriting its properties and methods.
// and the derived class Teacher extends the base class Person.
// This allows the Teacher class to have its own specific properties and methods while still having access to the inherited properties and methods from the Person class.
{
    private String subject;
    private int employeeID;

    public Teacher(String name, int age, String subject, int employeeID)
    {
        super(name, age); // Call the constructor of the Person class with default values
        // The super keyword is used to call the constructor of the parent class (Person) from the child class (Teacher).
        // This allows the Teacher class to initialize the inherited properties (name and age) from the
        // a call to super must always be the first statement in the constructor of the derived class.
        // parent class.
        this.subject = subject;
        this.employeeID = employeeID;
    }

    public String getSubject()
    {
        return subject;
    }

    public int getEmployeeID()
    {
        return employeeID;
    }

    public void setSubject(String subject)
    {
        this.subject = subject;
    }

    public void setEmployeeID(int employeeID)
    {
        this.employeeID = employeeID;
    }
    public void displayTeacherInfo()
    {
        System.out.println("------------------- Teacher Information ------------------");
        System.out.println("Teacher Name : " + getName());
        System.out.println("Age          : " + getAge());
        System.out.println("Subject      : " + subject);
        System.out.println("Employee ID  : " + employeeID);
        System.out.println("----------------------------------------------------------");
    }
}
// Teacher is a Person, so it inherits the properties of Person.
// Inheritance allows the Student and Teacher classes to reuse the code from the Person class, reducing redundancy and improving maintainability.


public class Inheritance_OOP
{
    public static void main(String[] args) 
    {
    //Student ob1 = new Student();
    //Teacher ob2 = new Teacher();

    Student ob1 = new Student("Abdulrahman", 20, 4014, 90);
    // Setting values for Student object by using inherited methods
    ob1.setName("Abdulrahman"); // Inherited from Person class
    ob1.setAge(20); // Inherited from Person class
    ob1.setStudentID(4014); // Specific to Student class
    ob1.setGrade(99); // Specific to Student class
    ob1.displayStudentInfo();

    // Setting values for Teacher object by using inherited methods
    Teacher ob2 = new Teacher("Dr. Smith", 45, "Programming Java", 1001);
    ob2.setName("Dr. Smith"); // Inherited from Person class
    ob2.setAge(45); // Inherited from Person class
    ob2.setSubject("Programming Java"); // Specific to Teacher class
    ob2.setEmployeeID(1001); // Specific to Teacher class
    ob2.displayTeacherInfo();
    }
}