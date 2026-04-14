import java.util.Arrays;
import java.util.Scanner;

public class Arrays_Function {
    public static void main(String[] args)
    {
      Scanner input = new Scanner(System.in);
        // Arrays
        // datatype[] myArray;
        // datatype myArray[];
        // datatype []myArray;
      int[] myArray = {10, 20, 30, 40, 50, 60, 70, 80, 90,100}; // Declaration and initialization
      myArray[0] = 11;  // Reassigning value at index 0
      myArray[9] = 101; // Reassigning value at index 9
      for (int i=0; i  < myArray.length; i++) // ArrayName.length gives the size of the array
      {
        System.out.println("Element at index "+ (i+1) +" is "+ myArray[i]);
      }

      int[] myArray2 =  new int[5]; // Declaration and initialization
      
      for (int i=0; i < myArray2.length; i++)
      {
        System.out.println("Please  enter the value for index "+ (i+1)+":  ");
        myArray2 [i] = input.nextInt(); // Assigning value to the array at index i
      }

      Arrays.sort(myArray2); // Sort the array in ascending order;

      for (int i = myArray2.length -1 ; i>=0 ; i-- ) // Reverse order of the array
      {
        System.out.println("Element at index "+ (i+1) +" is "+ myArray2[i]);
      }
      
    }
}
