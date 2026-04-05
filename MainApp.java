import model.User;
import service.ATMService;

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        User user = new User("admin", "1234", 10000);

        System.out.print("Enter User ID: ");
        String id = sc.next();

        System.out.print("Enter PIN: ");
        String pin = sc.next();

        if (!id.equals(user.userId) || !pin.equals(user.pin)) {
            System.out.println("Invalid login");
            return;
        }

        System.out.println("Login successful");

        ATMService atm = new ATMService(user);
        atm.menu(sc);
    }
}