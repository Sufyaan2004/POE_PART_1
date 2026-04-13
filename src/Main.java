//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Login userLogin = new Login();

        // Step 1: Register user
        System.out.println("=== USER REGISTRATION ===");
        String registrationDetails = userLogin.registerUser();
        System.out.println(registrationDetails);

        // Step 2 & 3: Login Loop
        boolean userLoggedIn = false;
        while (!userLoggedIn) {
            boolean status = userLogin.loginUser();
            System.out.println(userLogin.returnLoginStatus(status));

            if (status) {
                userLoggedIn = true; // Exits the loop if the login was successful
            }
        }

        System.out.println("\nThank you for using our system!");
    }
}