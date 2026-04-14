public class About_Strings {
    public static void main(String[]args)
    {
      String welcome = "Welcome to barmaja online ";
      // here we are using ArrayList to store the string
      // and then we are printing the string using System.out.println

      System.out.println("the string is : '"+welcome+"'");
      System.out.println("------------------------------------------");
      System.out.println("The length of the string is        : "+welcome.length()); // prints the length of the string
      System.out.println("The first character of the string  : "+welcome.charAt(0)); // prints the first character of the string
      System.out.println("the first index of the J letter    : "+welcome.indexOf("a")); // prints the index of the first occurrence of "P" in the string
      System.out.println("the index  of the word 'welcome'   : "+welcome.indexOf("barmaja")); // prints the index of the first occurrence of "Java" in the string
      System.out.println("the index that see letter fromindex: "+welcome.indexOf('a', 13 )); // prints the index of the first occurrence of "a" in the string after index 12
      System.out.println("the best player is Ronaldo CR7?    : "+welcome.indexOf("year")); // prints the index of the first occurrence of "year" in the string
      System.out.println("the last index  of the letter      : "+welcome.lastIndexOf("a")); // prints the index of the last occurrence of "a" in the string
      System.out.println("the substring of the string from 11: "+welcome.substring(11)); // prints the substring of the string from index 11 to the end of the string

      //-----------------------------------------------------------------


      String subText = welcome.substring(11, 18); // prints the substring of the string from index 11 to index 17
      System.out.println("the new sub text is                : "+subText); // prints the substring of the string from index 11 to index 17
      System.out.println("changing Letter a to X             : "+subText.replace("a", "X")); // prints the string with "a" replaced by "X"
      System.out.println("changing first a to letter X       : "+subText.replaceFirst("a", "X")); // prints the string with the first occurrence of "a" replaced by "X"
      System.out.println("to Upper Case                      : "+subText.toUpperCase()); // prints the string in uppercase
      System.out.println("to Lower Case                      : "+subText.toLowerCase()); // prints the string in lowercase
      System.out.println(subText.trim()); // prints the string with leading and trailing whitespace removed
      System.out.println(welcome.contains("barmaja")); // checks if the string contains "barmaja"
      System.out.println(welcome.startsWith("Wel")); // checks if the string starts with "wea"
      System.out.println(welcome.endsWith("online ")); // checks if the string ends with "online"
      System.out.println("the string is empty                : "+welcome.isEmpty()); // checks if the string is empty
      System.out.println("the string is blank                : "+welcome.isBlank()); // checks if the string is blank
      System.out.println("the string is equal to             : "+welcome.equals("Welcome to barmaja online ")); // checks if the string is equal to "Welcome to barmaja online"
    }
}
