import java.util.Scanner;

public class PartyAffiliation {
    public static void main(String[] args) {

        // create Scanner
        Scanner in = new Scanner(System.in);

        // display menu
        System.out.println("Choose your party affiliation:");
        System.out.println("D - Democrat");
        System.out.println("R - Republican");
        System.out.println("I - Independent");
        System.out.print("Enter your choice: ");

        String choice = in.nextLine();

        // cascaded if structure
        if (choice.equalsIgnoreCase("D")) {
            System.out.println("You get a Democratic Donkey.");
        }
        else if (choice.equalsIgnoreCase("R")) {
            System.out.println("You get a Republican Elephant.");
        }
        else if (choice.equalsIgnoreCase("I")) {
            System.out.println("You get an Independent Person.");
        }
        else {
            System.out.println("Other party affiliation selected.");
        }
    }
}