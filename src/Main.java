import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    //Taking input Full name from user and assigning the value in a String type variable
    String fullName = sc.nextLine();
    // Declaring two string type variables to store fixed message
    String purpose = "Java is a very strong language to build enterprise level application. That's why i am learning Java";
    String goal = "My career goal is to became a enterprise level Java developer";
    // Printing the full message using the declared variables
        System.out.println("Hello and welcome! I am " + fullName);
        System.out.println("I am learning Java because " + purpose);
        System.out.println(goal);
    // closing the scanner function
    sc.close();

    }
}