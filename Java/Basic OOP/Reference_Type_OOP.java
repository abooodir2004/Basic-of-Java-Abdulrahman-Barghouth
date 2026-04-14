// Reference type means 
// 
class Person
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

class Student extends Person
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

class Teacher extends Person
{
    private String subject;
    private int employeeID;

    public Teacher(String name, int age, String subject, int employeeID)
    {
        super(name, age); // Call the constructor of the Person class with default values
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
public class Reference_Type_OOP 
{
    public static void main(String[] args)
    {
    Student ob1 = new Student("Abdulrahman",20,4014,90);
    System.out.println(ob1.getName());

    Student ob2 = ob1;
    ob2.setName("Kareem");
    System.out.println(ob1.getName());

    ob1.setAge(21);
    System.out.println(ob1.getAge());

    ob2.setAge(30);
    System.out.println(ob1.getAge());

    }
    
    


}
