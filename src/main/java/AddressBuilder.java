import java.util.Scanner;

public class AddressBuilder {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        StringBuilder billingAddress = new StringBuilder();
        StringBuilder shippingAddress = new StringBuilder();

        //Prompt for full name
        System.out.println("Full Name: ");
        String fullName = scanner.nextLine();

        //Billing Address
        System.out.println("Billing Street: ");
        billingAddress.append(scanner.nextLine()).append(", ");

        System.out.println("Billing City: ");
        billingAddress.append(scanner.nextLine()).append(", ");

        System.out.println("Billing State: ");
        billingAddress.append(scanner.nextLine()).append(" ");

        System.out.println("Billing Zip");
        billingAddress.append(scanner.nextLine());

        //Shipping Address
        System.out.println("Shipping Street: ");
        shippingAddress.append(scanner.nextLine()).append(", ");

        System.out.println("Shipping City: ");
        shippingAddress.append(scanner.nextLine()).append(", ");

        System.out.println("Shipping State: ");
        shippingAddress.append(scanner.nextLine()).append(" ");

        System.out.println("Shipping Zip: ");
        shippingAddress.append(scanner.nextLine());

        System.out.println("\n--- Adress Information ---");
        System.out.println("Name: " + fullName);
        System.out.println("Billing Address: " + billingAddress.toString());
        System.out.println("Shipping Address: " + shippingAddress.toString());

        scanner.close();
    }
}