import org.springframework.security.crypto.factory.PasswordEncoderFactories;
import java.io.Console;
import java.util.Scanner;

public class EncodePassword {

    public static void main(String[] args) {

        String password;

        Console console = System.console();

        if (console != null) {
            password = new String(console.readPassword("Password: "));
        } else {
            System.out.print("Password: ");
            Scanner scanner = new Scanner(System.in);
            password = scanner.nextLine();
        }

        var encoder =
            PasswordEncoderFactories.createDelegatingPasswordEncoder();

        System.out.println("\nEncoded password:");
        System.out.println(encoder.encode(password));
    }
}