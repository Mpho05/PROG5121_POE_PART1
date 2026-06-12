import java.util.Scanner;
public class QuickChat {
    private static Scanner scanner = new Scanner(System.in);
    private static Login loggedInUser = null;
    private static boolean running = true;
    
    public static void main(String[] args) {
        System.out.println("=".repeat(50));
        System.out.println("       WELCOME TO QUICKCHAT");
        System.out.println("=".repeat(50));
        
        
        while (loggedInUser == null) {
            System.out.println("\n1. Login");
            System.out.println("2. Register New Account");
            System.out.println("3. Exit");
            System.out.print("Choose (1-3): ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    login();
                    break;
                case 2:
                    register();
                    break;
                case 3:
                    System.out.println("Goodbye!");
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
        
        
        Message.loadFromJsonFile();
        
        System.out.println("\nWelcome to QuickChat, " + 
                           loggedInUser.getStoredFirstName() + " " + 
                           loggedInUser.getStoredLastName() + "!");
        
        
        System.out.print("\nHow many messages do you want to create? ");
        int numMessages = getIntInput();
        
        
        for (int i = 1; i <= numMessages; i++) {
            System.out.println("\n--- Message " + i + " of " + numMessages + " ---");
            
            System.out.print("Enter recipient phone number (with + and country code): ");
            String recipient = scanner.nextLine();
            
            System.out.print("Enter your message (max 250 characters): ");
            String messageText = scanner.nextLine();
            
            
            Message newMessage = new Message(recipient, messageText);
            
            
            String recipientResult = newMessage.checkRecipientCell();
            System.out.println(recipientResult);
            
            if (!recipientResult.startsWith("Cell phone number successfully")) {
                System.out.println("Skipping this message due to invalid recipient.");
                continue;
            }
            
            
            String lengthResult = newMessage.checkMessageLength();
            System.out.println(lengthResult);
            
            if (!lengthResult.equals("Message ready to send.")) {
                System.out.println("Skipping this message due to length issue.");
                continue;
            }
            
            
            String sendResult = newMessage.sendMessage(scanner);
            System.out.println(sendResult);
            
            
            if (sendResult.equals("Message successfully sent.") || 
                sendResult.equals("Message successfully stored.")) {
                System.out.println("\n--- Message Details ---");
                System.out.println(newMessage.printMessage());
                System.out.println("Message Hash: " + newMessage.getMessageHash());
            }
        }
        
        
        while (running) {
            System.out.println("\n--- QuickChat Menu ---");
            System.out.println("1. Send Messages");
            System.out.println("2. Show Recently Sent Messages");
            System.out.println("3. Quit");
            System.out.print("Choose (1-3): ");
            
            int choice = getIntInput();
            
            switch (choice) {
                case 1:
                    sendAdditionalMessages();
                    break;
                case 2:
                    System.out.println("\nComing Soon.");
                    break;
                case 3:
                    running = false;
                    System.out.println("\n--- Summary ---");
                    System.out.println("Total messages sent: " + Message.returnTotalMessages());
                    System.out.println("\nAll Messages:");
                    System.out.println(Message.printAllMessages());
                    System.out.println("\nThank you for using QuickChat!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
        
        scanner.close();
    }
    
    private static void login() {
        System.out.print("Enter Username: ");
        String username = scanner.nextLine();
        System.out.print("Enter Password: ");
        String password = scanner.nextLine();
        
        Login tempLogin = new Login();
        if (tempLogin.loginUser(username, password)) {
            loggedInUser = tempLogin;
            System.out.println("Login successful!");
        } else {
            System.out.println("Username or password incorrect.");
        }
    }
    
    private static void register() {
        System.out.print("Enter First Name: ");
        String firstName = scanner.nextLine();
        System.out.print("Enter Last Name: ");
        String lastName = scanner.nextLine();
        System.out.print("Enter Username (must contain _ and be max 5 chars): ");
        String username = scanner.nextLine();
        System.out.print("Enter Password (min 8 chars, 1 capital, 1 number, 1 special char): ");
        String password = scanner.nextLine();
        System.out.print("Enter Cell Phone (with + and country code): ");
        String phone = scanner.nextLine();
        
        Login newUser = new Login();
        String result = newUser.registerUser(username, password, firstName, lastName, phone);
        System.out.println(result);
        
        if (result.equals("User successfully registered!")) {
            loggedInUser = newUser;
        }
    }
    
    private static void sendAdditionalMessages() {
        System.out.print("\nHow many messages do you want to send? ");
        int numMessages = getIntInput();
        
        for (int i = 1; i <= numMessages; i++) {
            System.out.println("\n--- Message " + i + " of " + numMessages + " ---");
            
            System.out.print("Enter recipient phone number (with + and country code): ");
            String recipient = scanner.nextLine();
            
            System.out.print("Enter your message (max 250 characters): ");
            String messageText = scanner.nextLine();
            
            Message newMessage = new Message(recipient, messageText);
            
            String recipientResult = newMessage.checkRecipientCell();
            System.out.println(recipientResult);
            
            if (!recipientResult.startsWith("Cell phone number successfully")) {
                continue;
            }
            
            String lengthResult = newMessage.checkMessageLength();
            System.out.println(lengthResult);
            
            if (!lengthResult.equals("Message ready to send.")) {
                continue;
            }
            
            String sendResult = newMessage.sendMessage(scanner);
            System.out.println(sendResult);
        }
    }
    
    private static int getIntInput() {
        while (!scanner.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            scanner.next();
        }
        int input = scanner.nextInt();
        scanner.nextLine();
        return input;
    }

    
}
