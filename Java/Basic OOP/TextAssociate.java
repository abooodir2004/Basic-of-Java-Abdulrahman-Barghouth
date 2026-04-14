class Student
{
    private final String name;
    private final String matrix;
    private final Course[] courseList;
    private int numOfCourse;

    public Student(String name ,String matrix)
    {
        this.name = name;
        this.matrix = matrix;
        this.courseList = new Course[2]; // Assuming a maximum of 2 courses
        this.numOfCourse = 0;
    }

    public String getName()
    {
        return name;
    }

    public String getMatrix()
    {
        return matrix;
    }

    public void registerCourse(Course c)
    {
        if (numOfCourse < courseList.length) // = courseList.length = maximum number of courses = 2
        {
            courseList[numOfCourse] = c;
            numOfCourse++;
        }
        else
        {
            System.out.println("Cannot register more courses, maximum limit reached.");
        }
    }

    public void printAllInfo()
    {
        System.out.println(name+"("+matrix+") is registered in the following courses:");

        for(int i = 0; i<numOfCourse; i++)
        {
            System.out.println("- "+courseList[i].getCode() + ": " + courseList[i].getTitle());
        }
        System.out.println();
    }

}
class Course
{
    private final String code;
    private final String title;

    public Course(String code, String title)
    {
        this.code = code;
        this.title = title;
    }
    public String getCode()
    {
        return code;
    }
    public String getTitle()
    {
        return title;
    }

    
    public void printAllInfo()
    {
        System.out.println("Course{" +
                "code='" + code + '\'' +
                ", title='" + title + '\'' +
                '}');
    }
}

public class TextAssociate 
{
    public static void main(String[] args) 
    {
        Course course1 = new Course("SECJ2354","OOP" );
        Course course2 = new Course("SECJ2355", "OS");
        Course course3 = new Course("SECJ2356", "DBMS");
        
        Student student1 = new Student("Abdulrahman", "A23MJ4014");
        Student student2 = new Student("Rami", "B654321");
        //Student student3 = new Student("Sara", "C987654");

        student1.registerCourse(course1);
        student1.registerCourse(course2);
        student1.registerCourse(course3);

        student1.printAllInfo();

        student2.registerCourse(course2);
        student2.registerCourse(course3);

        student2.printAllInfo();
    }
    
}
