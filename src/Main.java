import classes.Portfolio;
import data.ReadData;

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
        IO.println("7. Save Portfolio");
        IO.println(". Save Portfolio");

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
            switch ()

        }
    }
}
