package application;

import entities.Client;
import entities.Order;
import entities.OrderItem;
import entities.Product;
import entities.enums.OrderStatus;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws ParseException {
        Locale.setDefault(Locale.US);
        Scanner scanner = new Scanner(System.in);

        String name, email;
        Date birthDate;
        SimpleDateFormat sdf_birtDate = new SimpleDateFormat("dd/MM/yyyy");
        System.out.println("Enter client Data: ");
        System.out.print("name: ");
        name = scanner.nextLine();
        System.out.print("Email: ");
        email = scanner.next();
        System.out.print("Birth Date (DD/MM/YYYY): ");
        birthDate = sdf_birtDate.parse(scanner.next());

        Client client = new Client(
                name,
                email,
                birthDate
        );

        System.out.println("Enter order data: ");
        System.out.print("Status: ");
        OrderStatus orderStatus = OrderStatus.valueOf(scanner.next().toUpperCase());

        Order order = new Order(
                new Date(),
                orderStatus,
                client
        );

        System.out.print("How many items to this order? ");
        int n = scanner.nextInt();

        for (int i = 1; i <= n; i++) {
            String productName;
            double price;
            int quantity;
            System.out.printf("Enter #%d item data: \n", i);
            System.out.print("Product name: ");
            scanner.nextLine();
            productName = scanner.nextLine();
            System.out.print("Product price: ");
            price = scanner.nextDouble();
            System.out.print("Quantity: ");
            quantity = scanner.nextInt();

            Product product = new Product(
                    productName,
                    price
            );
            OrderItem orderItem = new OrderItem(
                    quantity,
                    price,
                    product
            );
            order.addItem(orderItem);
        }

        System.out.println();
        System.out.println(order);

        scanner.close();
    }
}
