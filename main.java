import java.nio.file.*;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        try {
            Scanner scanner = new Scanner(System.in);

            System.out.println("1- Encrypt");
            System.out.println("2- Decrypt");
            System.out.print("Choose: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter file path: ");
            String filePath = scanner.nextLine();

            System.out.print("Enter secret key: ");
            String key = scanner.nextLine();

            key = String.format("%-16s", key).substring(0,16);

            byte[] fileBytes = Files.readAllBytes(Paths.get(filePath));

            if(choice == 1){
                byte[] result = CryptoUtils.process(fileBytes, key, true);
                Files.write(Paths.get(filePath), result);
                System.out.println("Encrypted Successfully.");
            }
            else if(choice == 2){
                byte[] result = CryptoUtils.process(fileBytes, key, false);
                Files.write(Paths.get(filePath), result);
                System.out.println("Decrypted Successfully.");
            }

            System.out.println("SHA-256: " + HashUtil.hash(fileBytes));

        } catch (Exception e) {
            System.out.println("Error: Wrong key or corrupted file.");
        }
    }
}