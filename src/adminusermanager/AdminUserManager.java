package adminusermanager;

import java.util.*;
import java.util.regex.Pattern;

// User class
class User {
    private String name;
    private String email;
    private List<String> mobileNumbers;

    public User(String name, String email, List<String> mobileNumbers) {
        this.name = name;
        this.email = email;
        this.mobileNumbers = new ArrayList<>(mobileNumbers);
    }

    public String getName() { return name; }
    public String getEmail() { return email; }
    public List<String> getMobileNumbers() { return mobileNumbers; }

    public void setName(String name) { this.name = name; }
    public void setMobileNumbers(List<String> mobileNumbers) {
        this.mobileNumbers = new ArrayList<>(mobileNumbers);
    }

    @Override
    public String toString() {
        return "Name: " + name + ", Email: " + email + ", Mobile Numbers: " + mobileNumbers;
    }
}

// Custom Exception
class UserNotFoundException extends Exception {
    public UserNotFoundException(String message) {
        super(message);
    }
}

// Main application
public class AdminUserManager {
    private static final Map<String, User> userDatabase = new HashMap<>();
    private static final Scanner scanner = new Scanner(System.in);

    // Email and Mobile validation
    private static boolean isValidEmail(String email) {
        return Pattern.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$", email);
    }

    private static boolean isValidMobileNumber(String number) {
        return Pattern.matches("^\\d{10}$", number); // 10-digit mobile number
    }

    // Name validation (only one space between words, no leading/trailing spaces)
    private static boolean isValidName(String name) {
        return Pattern.matches("^[A-Za-z]+( [A-Za-z]+)*$", name);
    }

    // ====================== CREATE USER ======================
    private static void createUser() {
        System.out.println("Type 'BACK' anytime to cancel and return to the menu.");

        System.out.print("Enter name: ");
        String name = scanner.nextLine().trim();
        if (name.equalsIgnoreCase("BACK")) return;

        if (!isValidName(name)) {
            System.out.println("Invalid name! Name should only contain alphabets with single spaces in between.");
            return;
        }

        System.out.print("Enter email: ");
        String email = scanner.nextLine().trim();
        if (email.equalsIgnoreCase("BACK")) return;

        if (!isValidEmail(email)) {
            System.out.println("Invalid email format!");
            return;
        }

        if (userDatabase.containsKey(email)) {
            System.out.println("User already exists with this email!");
            return;
        }

        System.out.print("Enter number of mobile numbers: ");
        String countInput = scanner.nextLine().trim();
        if (countInput.equalsIgnoreCase("BACK")) return;
        int count = Integer.parseInt(countInput);

        List<String> mobileNumbers = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            System.out.print("Enter mobile number " + (i + 1) + ": ");
            String number = scanner.nextLine().trim();
            if (number.equalsIgnoreCase("BACK")) return;

            if (!isValidMobileNumber(number)) {
                System.out.println("Invalid mobile number format!");
                return;
            }
            mobileNumbers.add(number);
        }

        User user = new User(name, email, mobileNumbers);
        userDatabase.put(email, user);
        System.out.println("User created successfully!");
    }

    // ====================== FETCH SINGLE USER ======================
    private static void fetchUser() {
        System.out.println("Type 'BACK' to return to menu.");
        System.out.print("Enter email of user to fetch: ");
        String email = scanner.nextLine().trim();
        if (email.equalsIgnoreCase("BACK")) return;

        try {
            User user = getUserByEmail(email);
            System.out.println(user);
        } catch (UserNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    // ====================== FETCH ALL USERS ======================
    private static void fetchAllUsers() {
        System.out.println("Type 'BACK' to return to menu or press Enter to continue.");
        String input = scanner.nextLine().trim();
        if (input.equalsIgnoreCase("BACK")) return;

        if (userDatabase.isEmpty()) {
            System.out.println("No users found.");
            return;
        }
        for (User user : userDatabase.values()) {
            System.out.println(user);
        }
    }

    // ====================== UPDATE USER ======================
    private static void updateUser() {
        System.out.println("Type 'BACK' anytime to cancel and return to the menu.");
        System.out.print("Enter email of user to update: ");
        String email = scanner.nextLine().trim();
        if (email.equalsIgnoreCase("BACK")) return;

        try {
            User user = getUserByEmail(email);

            System.out.println("\n--- Update Options ---");
            System.out.println("1. Update Name");
            System.out.println("2. Update Mobile Numbers");
            System.out.println("3. Update Both");
            System.out.print("Choose an option: ");
            String option = scanner.nextLine().trim();
            if (option.equalsIgnoreCase("BACK")) return;

            switch (option) {
                case "1": // Update Name
                    System.out.print("Enter new name: ");
                    String newName = scanner.nextLine().trim();
                    if (newName.equalsIgnoreCase("BACK")) return;

                    if (!isValidName(newName)) {
                        System.out.println("Invalid name! Name should only contain alphabets with single spaces in between.");
                        return;
                    }
                    user.setName(newName);
                    System.out.println("Name updated successfully!");
                    break;

                case "2": // Update Mobile Numbers
                    System.out.print("Enter number of new mobile numbers: ");
                    String countInput = scanner.nextLine().trim();
                    if (countInput.equalsIgnoreCase("BACK")) return;
                    int count = Integer.parseInt(countInput);

                    List<String> newMobileNumbers = new ArrayList<>();
                    for (int i = 0; i < count; i++) {
                        System.out.print("Enter mobile number " + (i + 1) + ": ");
                        String number = scanner.nextLine().trim();
                        if (number.equalsIgnoreCase("BACK")) return;

                        if (!isValidMobileNumber(number)) {
                            System.out.println("Invalid mobile number format!");
                            return;
                        }
                        newMobileNumbers.add(number);
                    }
                    user.setMobileNumbers(newMobileNumbers);
                    System.out.println("Mobile numbers updated successfully!");
                    break;

                case "3": // Update Both
                    System.out.print("Enter new name: ");
                    String bothName = scanner.nextLine().trim();
                    if (bothName.equalsIgnoreCase("BACK")) return;

                    if (!isValidName(bothName)) {
                        System.out.println("Invalid name! Name should only contain alphabets with single spaces in between.");
                        return;
                    }

                    System.out.print("Enter number of new mobile numbers: ");
                    String bothCountInput = scanner.nextLine().trim();
                    if (bothCountInput.equalsIgnoreCase("BACK")) return;
                    int bothCount = Integer.parseInt(bothCountInput);

                    List<String> bothMobileNumbers = new ArrayList<>();
                    for (int i = 0; i < bothCount; i++) {
                        System.out.print("Enter mobile number " + (i + 1) + ": ");
                        String number = scanner.nextLine().trim();
                        if (number.equalsIgnoreCase("BACK")) return;

                        if (!isValidMobileNumber(number)) {
                            System.out.println("Invalid mobile number format!");
                            return;
                        }
                        bothMobileNumbers.add(number);
                    }

                    user.setName(bothName);
                    user.setMobileNumbers(bothMobileNumbers);
                    System.out.println("Name and Mobile numbers updated successfully!");
                    break;

                default:
                    System.out.println("Invalid option. No changes made.");
            }
        } catch (UserNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    // ====================== DELETE USER ======================
    private static void deleteUser() {
        System.out.println("Type 'BACK' to return to menu.");
        System.out.print("Enter email of user to delete: ");
        String email = scanner.nextLine().trim();
        if (email.equalsIgnoreCase("BACK")) return;

        try {
            User user = getUserByEmail(email);
            userDatabase.remove(email);
            System.out.println("User deleted successfully!");
        } catch (UserNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }
   // Helper to fetch user or throw exception
    private static User getUserByEmail(String email) throws UserNotFoundException {
        if (!userDatabase.containsKey(email)) {
            throw new UserNotFoundException("User with email '" + email + "' not found.");
        }
        return userDatabase.get(email);
    }

    // Menu
    private static void showMenu() {
        System.out.println("\n--- Admin User Management ---");
        System.out.println("1. Create User");
        System.out.println("2. Fetch Single User");
        System.out.println("3. Fetch All Users");
        System.out.println("4. Update User");
        System.out.println("5. Delete User");
        System.out.println("6. Exit");
        System.out.print("Choose an option: ");
    }

    public static void main(String[] args) {
        while (true) {
            showMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1": createUser(); break;
                case "2": fetchUser(); break;
                case "3": fetchAllUsers(); break;
                case "4": updateUser(); break;
                case "5": deleteUser(); break;
                case "6": System.out.println("Exiting..."); return;
                default: System.out.println("Invalid option. Try again.");
            }
        }
    }
}
