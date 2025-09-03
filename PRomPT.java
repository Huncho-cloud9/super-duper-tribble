import java.util.Scanner;
public class PRomPT {
    public static void main(String[] args) 
    {

        Scanner scanner = new Scanner(System.in);

        String[] userData = new String[4];
        System.out.println("Enter your First Name");
        userData[0] = scanner.nextLine();

        System.out.println("Enter your Second Name");
        userData[1] = scanner.nextLine();
        
        System.out.println("Enter your Month of birth");
        userData[2] = scanner.nextLine();

        System.out.println("Enter your Marital Status (married or not-married)");
        userData[3] = scanner.nextLine();

        System.out.println("\n---User Information ---");
        System.out.println("First Name: " + userData[0]);
        System.out.println("Second Name: " + userData[1]);
        System.out.println("Month of Birth: " + userData[2]);
        System.out.println("Marital Status: " + userData[3]);

        scanner.close();
    }
    
}
