import classes.Client;
import classes.Portfolio;
import classes.Product;
import classes.Supplier;
import data.ReadData;
import data.SaveData;
import exceptions.SupplierDoesntExistException;

import java.util.Scanner;

public class Main {

    public static void showOptions(){
        IO.println("Options:");
        IO.println("1. Add Client");
        IO.println("2. Add Product");
        IO.println("3. Add Supplier");
        IO.println("4. List Clients");
        IO.println("5. List Products");
        IO.println("6. List Suppliers");
        IO.println("7. Sell a product");
        IO.println("8. Add stock to a product");
        IO.println("9. Save Portfolio");
        IO.println("0. Save & Exit ");
    }

    static void main() {
        Scanner scanner = new Scanner(System.in);

        Portfolio portfolio = ReadData.read("portfolio.slay");
        if (portfolio != null) {
            System.out.println("Portfolio loaded successfully:");
            System.out.println(portfolio);
        } else {
            IO.println("Portfolio Creation:");
            IO.println("Enter the max number of clients:");
            int clients = Integer.parseInt(scanner.nextLine());
            IO.println("Enter the max number of products:");
            int products = Integer.parseInt(scanner.nextLine());
            IO.println("Enter the max number of suppliers:");
            int suppliers = Integer.parseInt(scanner.nextLine());

            portfolio = new Portfolio(suppliers, clients, products);
        }

        while (true) {
            showOptions();
            int option = Integer.parseInt(scanner.nextLine());
            switch (option) {
                case 1 -> {
                    IO.println("Enter the name of the client:");
                    String name = scanner.nextLine();
                    IO.println("Enter the email of the client:");
                    String email = scanner.nextLine();
                    Client c = new Client(name, email);
                    portfolio.addClient(c);
                }
                case 2 -> {
                    IO.println("Enter the name of the product:");
                    String name = scanner.nextLine();
                    IO.println("Enter the price of the product:");
                    double price = Double.parseDouble(scanner.nextLine());
                    IO.println("Enter the Initial stock of the product:");
                    int stock = Integer.parseInt(scanner.nextLine());
                    IO.println("Enter the id of the supplier:");
                    portfolio.listSuppliers();
                    int idSupplier = Integer.parseInt(scanner.nextLine());
                    try {
                        Product p = new Product(name, price, stock, portfolio.searchSupplier(idSupplier));
                        portfolio.addProduct(p);
                    } catch (SupplierDoesntExistException e) {
                        IO.println(e.getMessage());
                    }

                }
                case 3 -> {
                    IO.println("Enter the name of the supplier:");
                    String name = scanner.nextLine();
                    IO.println("Enter the phone of the supplier:");
                    String phone = scanner.nextLine();
                    Supplier s = new Supplier(name, phone);
                    portfolio.addSupplier(s);
                }
                case 4 -> {
                    portfolio.listClients();
                }
                case 5 -> {
                    portfolio.listProducts();
                }
                case 6 -> {
                    portfolio.listSuppliers();
                }
                case 7 -> {
                    IO.println("Enter the id of the product:");
                    portfolio.listProducts();
                    int idProduct = Integer.parseInt(scanner.nextLine());
                    IO.println("Enter the amount to sell:");
                    int amount = Integer.parseInt(scanner.nextLine());
                    portfolio.sellProduct(idProduct, amount);
                }
                case 8 -> {
                    IO.println("Enter the id of the product:");
                    portfolio.listProducts();
                    int idProduct = Integer.parseInt(scanner.nextLine());
                    IO.println("Enter the amount to add:");
                    int amount = Integer.parseInt(scanner.nextLine());
                    portfolio.addStockToProduct(idProduct, amount);
                }
                case 9 -> {
                    SaveData.save("portfolio.slay", portfolio);
                    IO.println("Portfolio saved successfully!");
                }
                case 0 -> {
                    SaveData.save("portfolio.slay", portfolio);
                    System.exit(1);
                }
            }

        }
    }
}
