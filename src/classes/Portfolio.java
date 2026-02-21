package classes;

import exceptions.DuplicateCodeException;
import exceptions.ProductDoesntExistException;
import exceptions.SupplierDoesntExistException;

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
        for (Supplier s: suppliers) {
            if (!isNull(s) && s.getId() == supplier.getId()) {
                throw new DuplicateCodeException("Omg cant have an existing one be a existing one dummmyyy");
            }
        }

        for (Supplier s: suppliers) {
            if(isNull(s)) {
                s = supplier;
                return;
            }
        }

    }

    public void addClient(Client client){
        for (Client s: clients) {
            if (!isNull(s) && s.getId() == client.getId()) {
                throw new DuplicateCodeException("Omg cant have an existing one be a existing one dummmyyy");
            }
        }

        for (Client s: clients) {
            if(isNull(s)) {
                s = client;
                return;
            }
        }

    }

    public void addProduct(Product product){
        for (Product s: products) {
            if (!isNull(s) && s.getId() == product.getId()) {
                throw new DuplicateCodeException("Omg cant have an existing one be a existing one dummmyyy");
            }
        }

        for (Product s: products) {
            if(isNull(s)) {
                s = product;
                return;
            }
        }

    }

    public Supplier seachSupplier(int idSupplier){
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
            IO.println(s.toString());
        }
    }

    public void listClients(){
        for (Client c: clients){
            IO.println(c.toString());
        }
    }

    public void listProducts(){
        for (Product p: products){
            IO.println(p.toString());
        }
    }

    public void addStockToProduct(int idProduct, int amount){
        searchProduct(idProduct).addStock(amount);
    }

    public void sellProduct(int idProduct, int amount){
        searchProduct(idProduct).addStock(amount);
    }
}
