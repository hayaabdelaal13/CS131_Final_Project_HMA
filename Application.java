import java.util.Scanner;

public class Application {
	public static void main(String[] args) {
		Scanner scnr = new Scanner(System.in);
		
		System.out.println("Welcome to the coffee shop!");
        System.out.print("What is your name? ");
        String name = scnr.nextLine();
        
        String answer = "";
        while (!answer.equalsIgnoreCase("y") && !answer.equalsIgnoreCase("n")) {
            System.out.print("Are you a member? (y/n): ");
            answer = scnr.nextLine();
        }
        boolean isMember = answer.equalsIgnoreCase("y");
        
        Customer customer = new Customer(name, isMember);
        Shop shop = new Shop(customer);
        
        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("1. View menu");
            System.out.println("2. Add an item");
            System.out.println("3. Remove an item");
            System.out.println("4. Check out");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");
            String choice = scnr.nextLine();

            switch (choice) {
                case "1":
                    shop.showMenu();
                    break;

                case "2": {
                    shop.showMenu();
                    System.out.print("Enter the item number to add: ");
                    if (scnr.hasNextInt()) {
                        int number = scnr.nextInt();
                        scnr.nextLine();
                        if (!shop.addItem(number)) {
                            System.out.println("That number is not on the menu.");
                        }
                    } else {
                        scnr.nextLine();
                        System.out.println("Please enter a number.");
                    }
                    break;
                }

                case "3": {
                    shop.showOrder();
                    if (!shop.isOrderEmpty()) {
                        System.out.print("Enter the item number to remove: ");
                        if (scnr.hasNextInt()) {
                            int number = scnr.nextInt();
                            scnr.nextLine();
                            if (!shop.removeItem(number)) {
                                System.out.println("That number is not in your order.");
                            }
                        } else {
                            scnr.nextLine();
                            System.out.println("Please enter a number.");
                        }
                    }
                    break;
                }

                case "4":
                    if (shop.isOrderEmpty()) {
                        System.out.println("Your order is empty. Add something first.");
                    } else {
                        shop.checkout();
                        running = false;
                    }
                    break;

                case "5":
                    System.out.println("Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Please choose a number from 1 to 5.");
            }
        }

        scnr.close();
	}
}