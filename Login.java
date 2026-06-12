import java.util.Scanner;

public class Login {
    
    private String storedUsername;
    private String storedPassword;
    private String storedFirstName;
    private String storedLastName;
    private String storedPhone;
    
    public boolean checkUserName(String username) {
        if (username == null) {
            return false;
        }
        return username.contains("_") && username.length() <= 5;
    }
    
    public boolean checkPasswordComplexity(String password) {
        if (password == null) {
            return false;
        }
        boolean hasMinLength = password.length() >= 8;
        boolean hasCapital = !password.equals(password.toLowerCase());
        boolean hasNumber = password.matches(".*\\d.*");
        boolean hasSpecial = !password.matches("[A-Za-z0-9]*");
        return hasMinLength && hasCapital && hasNumber && hasSpecial;
    }
    
    public boolean checkCellPhoneNumber(String phone) {
        if (phone == null) {
            return false;
        }
        return phone.startsWith("+") && phone.length() >= 10 && phone.length() <= 14;
    }
    
    public String registerUser(String username, String password, String firstName, 
                                String lastName, String phone) {
        if (!checkUserName(username)) {
            return "Username is not correctly formatted; please ensure that " +
                   "your username contains an underscore and is no more than five characters in length.";
        }
        if (!checkPasswordComplexity(password)) {
            return "Password is not correctly formatted; please ensure that the password " +
                   "contains at least eight characters, a capital letter, a number, and a special character.";
        }
        if (!checkCellPhoneNumber(phone)) {
            return "Cell number is incorrectly formatted or does not contain an international code; " +
                   "please correct the number and try again.";
        }
        this.storedUsername = username;
        this.storedPassword = password;
        this.storedFirstName = firstName;
        this.storedLastName = lastName;
        this.storedPhone = phone;
        return "User successfully registered!";
    }
    
    public boolean loginUser(String username, String password) {
        if (storedUsername == null || storedPassword == null) {
            return false;
        }
        return storedUsername.equals(username) && storedPassword.equals(password);
    }
    
    public String returnLoginStatus(String username, String password) {
        if (loginUser(username, password)) {
            return "Welcome " + storedFirstName + " " + storedLastName + ", it is great to see you again.";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
    
    public static void runTests() {
        Login testApp = new Login();
        
        System.out.println("\n========== RUNNING TESTS ==========\n");
        
        System.out.println("Test 1: Username 'kyl_1'");
        boolean r1 = testApp.checkUserName("kyl_1");
        System.out.println("   Expected: true | Got: " + r1 + " | " + (r1 ? "PASS ✅" : "FAIL ❌"));
        
        System.out.println("\nTest 2: Username 'kylellili'");
        boolean r2 = testApp.checkUserName("kylellili");
        System.out.println("   Expected: false | Got: " + r2 + " | " + (!r2 ? "PASS ✅" : "FAIL ❌"));
        
        System.out.println("\nTest 3: Password 'Ch&sec@ke99!'");
        boolean r3 = testApp.checkPasswordComplexity("Ch&sec@ke99!");
        System.out.println("   Expected: true | Got: " + r3 + " | " + (r3 ? "PASS ✅" : "FAIL ❌"));
        
        System.out.println("\nTest 4: Password 'password'");
        boolean r4 = testApp.checkPasswordComplexity("password");
        System.out.println("   Expected: false | Got: " + r4 + " | " + (!r4 ? "PASS ✅" : "FAIL ❌"));
        
        System.out.println("\nTest 5: Phone '+27838968976'");
        boolean r5 = testApp.checkCellPhoneNumber("+27838968976");
        System.out.println("   Expected: true | Got: " + r5 + " | " + (r5 ? "PASS ✅" : "FAIL ❌"));
        
        System.out.println("\nTest 6: Phone '08966553'");
        boolean r6 = testApp.checkCellPhoneNumber("08966553");
        System.out.println("   Expected: false | Got: " + r6 + " | " + (!r6 ? "PASS ✅" : "FAIL ❌"));
        
        System.out.println("\nTest 7: Login Successful");
        testApp.registerUser("j_doe", "MyP@ssw0rd", "John", "Doe", "+27831234567");
        boolean r7 = testApp.loginUser("j_doe", "MyP@ssw0rd");
        System.out.println("   Expected: true | Got: " + r7 + " | " + (r7 ? "PASS ✅" : "FAIL ❌"));
        
        System.out.println("\nTest 8: Login Failed");
        boolean r8 = testApp.loginUser("j_doe", "wrong");
        System.out.println("   Expected: false | Got: " + r8 + " | " + (!r8 ? "PASS ✅" : "FAIL ❌"));
        
        System.out.println("\n========== TESTS COMPLETE ==========");
    }
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=".repeat(50));
        System.out.println("     WELCOME TO THE REGISTRATION SYSTEM");
        System.out.println("=".repeat(50));
        
        System.out.println("\n1. Run Application");
        System.out.println("2. Run Tests");
        System.out.print("Choose (1 or 2): ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        if (choice == 2) {
            runTests();
            scanner.close();
            return;
        }
        
        Login app = new Login();
        
        System.out.println("\n--- REGISTRATION ---");
        
        System.out.print("Enter First Name: ");
        String firstName = scanner.nextLine();
        
        System.out.print("Enter Last Name: ");
        String lastName = scanner.nextLine();
        
        System.out.print("Enter Username (must contain _ and be max 5 chars): ");
        String username = scanner.nextLine();
        
        System.out.print("Enter Password (min 8 chars, 1 capital, 1 number, 1 special char): ");
        String password = scanner.nextLine();
        
        System.out.print("Enter Cell Phone (with + and country code, e.g., +27831234567): ");
        String phone = scanner.nextLine();
        
        String result = app.registerUser(username, password, firstName, lastName, phone);
        System.out.println("\n" + result);
        
        if (result.equals("User successfully registered!")) {
            System.out.println("\n--- LOGIN ---");
            System.out.print("Enter Username: ");
            String loginUser = scanner.nextLine
            System.out.print("Enter Password: ");
            String loginPass = scanner.nextLine();
            
            String loginResult = app.returnLoginStatus(loginUser, loginPass);
            System.out.println("\n" + loginResult);
        }
        
        scanner.close();
    }
}2
public static void runTests() {
        // your existing test code...
    }
    
    // ========== NEW GETTER METHODS FOR PART 2 ==========
    
    public String getStoredFirstName() {
        return storedFirstName;
    }
    
    public String getStoredLastName() {
        return storedLastName;
    }
    
    public String getStoredUsername() {
        return storedUsername;
    }
    
    public boolean isLoggedIn() {
        return storedUsername != null;
    }
    
}  // END OF CLASS