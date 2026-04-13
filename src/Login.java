import java.util.Scanner;

public class Login {

    static Scanner sc = new Scanner(System.in);

    // Declare variables as private in correlation with encapsulation
    // Prevents inadvertent changes by outside classes
    // Creates a public method in class to call the username, password and phone number

    private String userName;
    private String password;
    private String cellPhoneNumber;
    private String userFirstName, userLastName;

    public String registerUser() {
        System.out.println("Please enter your first name");
        userFirstName = sc.nextLine();
        System.out.println("Please enter your last name");
        userLastName = sc.nextLine();

        // Username validation loop
        do {
            System.out.println("Enter your username: (Username must contain an underscore and be no more than five characters)");
            userName = sc.nextLine();

            if (!checkUserName(userName)) {
                System.out.println("Username is not correctly formatted; please ensure your username contains an underscore and is no more than five characters");
            } else {
                System.out.println("Username successfully captured!");
                break; // Exit the loop when valid
            }
        } while (true);

        // Password validation loop
        do {
            System.out.println("Enter your password: (Password must be at least 8 characters, contain a number, and a special character)");
            password = sc.nextLine();

            if (!checkPasswordComplexity(password)) {
                System.out.println("Password is not correctly formatted; please ensure your password has at least 8 characters, a number, and a special character");
            } else {
                System.out.println("Password successfully captured!");
                break; // Exit the loop when valid
            }
        } while (true);

        // Phone number validation loop
        do {
            System.out.println("Enter your cell phone number: (Format: +27123456789)");
            cellPhoneNumber = sc.nextLine();

            if (!checkCellPhoneNumber(cellPhoneNumber)) {
                System.out.println("Cell phone number is not correctly formatted; please ensure it starts with + and has 12 digits total");
            } else {
                System.out.println("Cell phone number successfully captured!");
                break; // Exit the loop when valid
            }
        } while (true);

        return "Registration successful for user: " + userName;
    }

    public boolean checkUserName(String userName) {
        // Username must contain an underscore and be no more than 5 characters
        return userName != null && userName.contains("_") && userName.length() <= 5;
    }

    public boolean checkPasswordComplexity(String password) {
        // Password must be at least 8 characters, contain a number, and a special character
        if (password == null || password.length() < 8) {
            return false;
        }

        boolean hasNumber = false;
        boolean hasSpecialChar = false;

        for (char c : password.toCharArray()) {
            if (Character.isDigit(c)) {
                hasNumber = true;
            }
            if (!Character.isLetterOrDigit(c)) {
                hasSpecialChar = true;
            }
        }

        return hasNumber && hasSpecialChar;
    }

    public boolean checkCellPhoneNumber(String cellPhoneNumber) {
        // Phone number must start with + and have exactly 12 digits total (including +)
        return cellPhoneNumber != null && cellPhoneNumber.matches("\\+\\d{11}");
    }

    public boolean loginUser() {
        System.out.println("\n--- LOGIN ---");
        System.out.println("Enter username:");
        String enteredUser = sc.nextLine();
        System.out.println("Enter password:");
        String enteredPass = sc.nextLine();

        if (this.userName != null && this.userName.equals(enteredUser) &&
                this.password != null && this.password.equals(enteredPass)) {
            System.out.println("Login successful!");
            return true;
        } else {
            System.out.println("Login failed! Incorrect username or password.");
            return false;
        }
    }

    public String returnLoginStatus(boolean status) {
        if (status) {
            return "Welcome " + userFirstName + " " + userLastName + ", it is great to see you again!";
        } else {
            return "Username or password incorrect, please try again.";
        }
    }
}