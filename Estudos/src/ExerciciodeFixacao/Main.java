package ExerciciodeFixacao;

import ExerciciodeFixacao.entities.Client;
import ExerciciodeFixacao.entities.Order;
import ExerciciodeFixacao.entities.OrderItem;
import ExerciciodeFixacao.entities.Product;
import ExerciciodeFixacao.entities.enums.OrderStatus;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws ParseException {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        int n;

        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        System.out.print("Enter cliente data:\n");
        System.out.println("Name:");
        String name = sc.nextLine();
        System.out.println("Email:");
        String email = sc.nextLine();
        System.out.print("Birth date (DD/MM/YYYY):");
        Date birthDate = sdf.parse(sc.next());

        Client client = new Client(name, email, birthDate);

        System.out.print("Enter order status:\n");
        System.out.print("Status: ");
        OrderStatus status = OrderStatus.valueOf(sc.next());
        Order order = new Order (new Date(), status, client);

        System.out.println("How many items to this order?");
        n = sc.nextInt();

        for (int i = 0; i < n; i++){
            System.out.println("Enter #" + (i + 1) +" item data:");
            System.out.println("Product name:");
            String nameProduct = sc.next();
            System.out.println("Product price:");
            double priceProduct = sc.nextDouble();
            System.out.println("Quantity:");
            int productQuantity = sc.nextInt();

            Product product = new Product(nameProduct, priceProduct);

            OrderItem item = new OrderItem(productQuantity, priceProduct, product);

            order.addItem(item);
        }

        //s
        System.out.println();
        System.out.println(order);

    }
}