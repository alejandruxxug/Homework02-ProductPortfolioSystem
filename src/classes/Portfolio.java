package classes;

import exceptions.*;

import java.io.Serializable;

import static java.util.Objects.isNull;

public class Portfolio implements Serializable {
    private Supplier[] suppliers;
    private Client[] clients;
    private Product[] products;
    private int nSuppliers;
    private int nClients;
    private int nProducts;

    public Portfolio(int nSuppliers, int nClients, int nProducts) {
        this.nSuppliers = nSuppliers;
        suppliers = new Supplier[nSuppliers];
        this.nClients = nClients;
        clients = new Client[nClients];
        this.nProducts = nProducts;
        products = new Product[nProducts];
    }

    public void addSupplier(Supplier supplier){
        try {
            for (Supplier s : suppliers) {
                if (!isNull(s) && s.getId() == supplier.getId()) {
                    throw new DuplicateCodeException("Omg cant have an existing one be a existing one dummmyyy");
                }
            }

            for (int i = 0; i < suppliers.length; i++) {
                if (isNull(suppliers[i])) {
                    suppliers[i] = supplier;
                    IO.println("Supplier added super succesfully!💋");
                    return;
                }
            }
            throw new MaxCapacityException("OMG STOPPP you cant add more than the max capacity DUMBAHHH");
        } catch (DuplicateCodeException e) {
            IO.println(e.getMessage());
        } catch (MaxCapacityException e) {
            IO.println(e.getMessage());
        }

    }

    public void addClient(Client client) {
        try {
            for (Client s : clients) {
                if (!isNull(s) && s.getId() == client.getId()) {
                    throw new DuplicateCodeException("Omg cant have an existing one be a existing one dummmyyy");
                }
            }

            for (int i = 0; i < clients.length; i++) {
                if (isNull(clients[i])) {
                    clients[i] = client;
                    IO.println("Client added super succesfully!💋");
                    return;
                }
            }

            throw new MaxCapacityException("OMG STOPPP you cant add more than the max capacity DUMBAHHH");
        } catch (DuplicateCodeException e) {
            IO.println(e.getMessage());
        } catch (MaxCapacityException e) {
            IO.println(e.getMessage());
        }

    }

    public void addProduct(Product product){
        try {
            for (Product s : products) {
                if (!isNull(s) && s.getId() == product.getId()) {
                    throw new DuplicateCodeException("Omg cant have an existing one be a existing one dummmyyy");
                }
            }

            for (int i=0; i<products.length; i++) {
                if (isNull(products[i])) {
                    products[i] = product;
                    IO.println("Product added super succesfully!💋");
                    return;
                }
            }
        } catch (DuplicateCodeException e) {
            IO.println(e.getMessage());
        }

    }

    public Supplier searchSupplier(int idSupplier){

        for (Supplier s: suppliers) {
            if (!isNull(s) && s.getId()==idSupplier){
                return s;
            }
        }

        throw new SupplierDoesntExistException("OMGGGG it the Supplier DOESNT exist DUMBAHH");
    }

    public Product searchProduct(int idProduct){
        for (Product p: products){
            if (!isNull(p) && p.getId() == idProduct){
                return p;
            }
        }
        throw new ProductDoesntExistException("OMG STOPPP it doesnt exist bitchhhhh");
    }

    public void listSuppliers(){
        for (Supplier s: suppliers){
            if (!isNull(s)) {
                IO.println(s.toString());
            }
        }
    }

    public void listClients(){
        for (Client c: clients){
            if (!isNull(c)) {
                IO.println(c.toString());
            }
        }
    }

    public void listProducts(){
        for (Product p: products) {
            if (!isNull(p)) {
                IO.println(p.toString());
            }
        }
    }

    public void addStockToProduct(int idProduct, int amount){
        try {
            searchProduct(idProduct).addStock(amount);
        } catch (ProductDoesntExistException e) {
            IO.println(e.getMessage());
        }
    }

    public void sellProduct(int idProduct, int amount){
        try {
            searchProduct(idProduct).sell(amount);
        } catch (ProductDoesntExistException e)  {
            IO.println(e.getMessage());
        } catch (InsufficientStockException e) {
            IO.println(e.getMessage());
        }
    }
}
