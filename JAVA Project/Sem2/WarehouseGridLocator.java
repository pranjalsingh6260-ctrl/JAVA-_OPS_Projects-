import java.util.Scanner;

public class WarehouseGridLocator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Create a simple 5x5 grid using a 2D String array
        String[][] grid = new String[5][5];

        // Step 1: Fill the grid with "Empty" initially
        for (int row = 0; row < 5; row++) {
            for (int col = 0; col < 5; col++) {
                grid[row][col] = "Empty";
            }
        }

        // Step 2: Manually add a few starting items cause it feels odd if nothing is here!!
        grid[0][0] = "Laptop";
        grid[0][2] = "Phone";
        grid[1][1] = "Tablet";
        grid[2][3] = "Mouse";
        grid[4][4] = "USB Hub";

        System.out.println("Welcome to the Simple Warehouse!");

        boolean running = true;

        // Step 3: ak theek thak sa menu ...
        while (running) {
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. View entire grid");
            System.out.println("2. Search for an item");
            System.out.println("3. Add or replace an item");
            System.out.println("4. Remove an item");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // This consumes the extra 'enter' key press

            // Option 1: View Grid
            if (choice == 1) {
                System.out.println("\nWarehouse Grid:");
                for (int row = 0; row < 5; row++) {
                    System.out.print("Row " + row + ": ");
                    for (int col = 0; col < 5; col++) {
                        System.out.print(grid[row][col] + "\t| ");
                    }
                    System.out.println(); // Move to the next line after finishing a row
                }
            } 
            // Option 2: Search Item
            else if (choice == 2) {
                System.out.print("Enter the name of the item to search: ");
                String target = scanner.nextLine();
                boolean found = false;

                for (int row = 0; row < 5; row++) {
                    for (int col = 0; col < 5; col++) {
                        // Check if the current slot matches what we typed
                        if (grid[row][col].equalsIgnoreCase(target)) {
                            System.out.println("Found '" + target + "' at Row " + row + ", Column " + col);
                            found = true;
                        }
                    }
                }
                
                if (found == false) {
                    System.out.println("Item not found in the warehouse.");
                }
            } 
            // Option 3: Add/Update Item
            else if (choice == 3) {
                System.out.print("Enter row (0-4): ");
                int row = scanner.nextInt();
                System.out.print("Enter column (0-4): ");
                int col = scanner.nextInt();
                scanner.nextLine(); // Consume the 'enter' key

                System.out.print("Enter the new item name: ");
                String newItem = scanner.nextLine();

                // Assign the string to that specific spot in the 2D array
                grid[row][col] = newItem;
                System.out.println("Item added successfully.");
            } 
            // Option 4: Remove Item
            else if (choice == 4) {
                System.out.print("Enter row to clear (0-4): ");
                int row = scanner.nextInt();
                System.out.print("Enter column to clear (0-4): ");
                int col = scanner.nextInt();

                // Replace whatever is there with "Empty"
                grid[row][col] = "Empty";
                System.out.println("Slot cleared.");
            } 
            // Option 0: Exit
            else if (choice == 0) {
                running = false;
                System.out.println("Goodbye!");
            } 
            // Invalid Input
            else {
                System.out.println("Invalid choice. Please pick a number from the menu.");
            }
        }

        scanner.close();
    }

}