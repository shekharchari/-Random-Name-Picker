import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Picker {

    public static void main(String[] args) {

        // Create ArrayList to store names
        ArrayList<String> names = new ArrayList<>();

        // Create Scanner to take user input
        Scanner sc = new Scanner(System.in);

        // Project heading
        System.out.println("==============================");
        System.out.println("      RANDOM NAME PICKER");
        System.out.println("==============================");

        // Ask how many names
        System.out.print("How many names do you want to enter? ");

        int count = sc.nextInt();
        sc.nextLine();

        // Take names from the user
        for (int i = 1; i <= count; i++) {

            System.out.print("Enter name " + i + ": ");

            String name = sc.nextLine();

            names.add(name);
        }

        // Display all entered names
        System.out.println("\nAll Participants: " + names);

        // Generate random winner
        Random random = new Random();

        int winnerIndex = random.nextInt(names.size());

        String winner = names.get(winnerIndex);

        // Display winner
        System.out.println("\n==============================");
        System.out.println("       🎉 WINNER 🎉");
        System.out.println("==============================");

        System.out.println("Congratulations " + winner + "!");

        System.out.println("==============================");

        sc.close();
    }
}