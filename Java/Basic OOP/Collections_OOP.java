/* ArrayList:
 * An ArrayList is a resizable array implementation of the List interface.
 * It allows for dynamic resizing, meaning you can add or remove elements without needing to specify the size beforehand.
 * It provides fast random access to elements and is generally more efficient than a LinkedList for most operations.
 * However, it can be slower for insertions and deletions in the middle of the list due to the need to shift elements.
 * Example:
 * get(int index): Returns the element at the specified position in this list.
 * add(int index, object ob1): Inserts the specified element at the specified position in this list.
 * remove(int index): Removes the element at the specified position in this list.
 * addAll(Collection c): Appends all of the elements in the specified collection to the end of this list.
 * clear(): Removes all of the elements from this list.
 */
import java.util.ArrayList;
import java.util.Vector;

class Person
{
    final private String name;
    final private int age;

    public Person(String name, int age)
    {
        this.name = name;
        this.age = age;
    }

    public void display()
    {
        System.out.println("Name: " + name + ", Age: " + age);
    }
    
}

class Circle 
{
    private double radius;

    public Circle(double radius)
    {
        this.radius = radius;
    }

    public void setRadius(double radius)
    {
        this.radius = radius;
    }

    public double getRadius()
    {
        return radius;
    }

    public double getArea()
    {
        return Math.PI * radius * radius;
    }
}

public class Collections_OOP
{
    /**
     * @param args
     */
    public static void main(String[] args)
    {
    ArrayList list = new ArrayList();
    list.add("Abdulrahman");
    list.add("Rami");
    list.add("Abdulbari");
    list.add("Barghouth");
    list.add(2004);
    list.add(true);
    list.add(new Person("Abdulkareem", 17));
    // Adding a Person object to the ArrayList
    // Person ob1 = new Person("Abdulkareem", 17); ___ list.add(ob1);

    list.add(1, "FatherName"); // Inserting at index 1
    list.add(2, "GrandfatherName"); // Inserting at index 2

    //---------------------------------------------------------------------

    ArrayList list2 = new ArrayList();
    list2.add("Tahoe");
    list2.add("Rav4");
    list2.add("Corolla");

    list.addAll(3,list2);
    
    System.out.println("List: " + list);
    System.out.println("The third list is my favorite car "+list.get(3)); // Accessing the element at index 3

    System.out.println("we can find the Rav4 in Array number "+list.indexOf("Rav4")); // Finding the index of "Rav4"
    System.out.println("The last index for number 2004 is "+list.lastIndexOf(2004)); // Finding the last index of 2004

    System.out.println("The size of the list is : "+list.size()); // Getting the size of the list;
    list.set(0,"MyName"); // Replacing the element at index 0 with "MyName"
    System.out.println("After replacing the first element: " + list);
    list.remove(11); // Removing the element at index 12
    System.out.println("After removing the element at index 12: " + list);

    list.clear(); // Clearing the list
    System.out.println("After clearing the list: " + list);

    //-------------------------------------------------
    ArrayList<Person> personList = new ArrayList<>();
    personList.add(new Person("Abdulrahman", 20));
    personList.add(new Person("Rami", 53));
    personList.add(new Person("Abdulkareem", 17));
    personList.add(new Person("Abdulbari", 30));

    // Adding Person objects to the personList

    System.out.println("Person List:");
    for (Person person : personList)
    {
        person.display(); // Displaying each person's details 
    }

    //-------------------------------------------------
    // Creating a list of towns
    System.out.println("\n\n");

    ArrayList townList = new ArrayList(); // create an ArrayList object with no-args constructor


    townList.add("AL Khobar"); // add element to the ArrayList, use the add() method
    townList.add("Dammam");
    townList.add("Dhahran");
    townList.add("Kuala Lumpur");

    townList.remove(3); // remove the element at index 3, which is "Kuala Lumpur"

    townList.add(2, "Riyadh"); // add "Riyadh" at index 2
    townList.set(0, "الخبر"); // replace the element at index 0 with "الخبر"

    String str = (String) townList.get(0); // get the element at index 0 and cast it to String
    System.out.println("The first town in the list is: " + str); // print the first town

    System.out.println("Town List:");
    for (int i = 0; i<townList.size(); i++) // Using Object type to iterate through the ArrayList
    {
        System.out.println("The town at index " + i + " is " + townList.get(i)); // Accessing each town using the get() method
    }

    System.out.println("and here is the size of the city that I live in: " + townList.size()); // to get the current size , call the size() method

    townList.clear(); // clear the ArrayList, removing all elements
    System.out.println("After clearing the town list, its size is: " + townList.size()); // print the size after clearing

    //-------------------------------------------------
    // Creating a list of circles

    ArrayList<Circle> C1 = new ArrayList<>(); // create an ArrayList of Circle objects

    C1.add(new Circle(2.0)); // add a Circle object with radius 2.0
    C1.add(new Circle(3.5)); // add a Circle object with radius 3.5
    C1.add(new Circle(1.2)); // add a Circle object with radius 1.2

    // display the radius and area of each circle
    for (int i = 0; i < C1.size(); i++)
    {
        Circle c = C1.get(i); // get the Circle object at index i
        System.out.println("Circle " + (i + 1) + ":");
        System.out.println("Radius: " + c.getRadius()); // print the radius of the circle
        System.out.println("Area: " + c.getArea()); // print the area of the circle
        System.out.println(); // print a new line for better readability
    }

    //-------------------------------------------------
    // Creating a Vector of Strings

    Vector<String> employees = new Vector<>(); // create a Vector object to hold String elements
    employees.add("Alice"); // add "Alice" to the Vector
    employees.add("Bob"); // add "Bob" to the Vector
    employees.addElement("Charlie"); // add "Charlie" to the Vector
    employees.addElement("David"); // add "David" to the Vector
    employees.addElement("Eve"); // add "Eve" to the Vector
    employees.addElement("Frank"); // add "Frank" to the Vector
    employees.insertElementAt("Abdulrahman", 0);

    employees.insertElementAt("FPPSM", 2); // insert "FPPSM" at index 2

    employees.removeElement("Eve"); // remove "Eve" from the Vector
    employees.removeElementAt(4); // remove the element at index 4

    String name = employees.get(0); // get the first element from the Vector
    System.out.println("First employee: " + name); // print the first employee's name
    System.out.println(employees); // print the entire Vector
    System.out.println("The size of the Vector is: " + employees.size()); // print the size of the Vector
    System.out.println("The capacity of the Vector is: " + employees.capacity()); // print the capacity of the Vector
    System.out.println("The first index of Abdulrahman is: " + employees.indexOf("Abdulrahman")); // find the index of "Abdulrahman"
}
}