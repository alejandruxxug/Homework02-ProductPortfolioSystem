package classes;

import exceptions.InsufficientStockException;

import java.io.Serializable;

public class Product implements Serializable {
    private static int counter=0;
    private int code;
    private String name;
    private double price;
    private int stock;
    private Supplier supplier; //girl im not puttint the id here likeee thats for weird people okay NOT me 💋😘

    public Product(String name, double price, int stock, Supplier supplier) {
        code = counter++;
        this.name = name;
        this.price = price;
        this.stock = stock;
        this.supplier = supplier;
    }

    public void addStock(int amount) {
        stock += amount;
        IO.println("The stock is now:" + stock);
    }

    public void sell(int amount) throws InsufficientStockException{
        if ((stock - amount) < 0) {
            throw new InsufficientStockException("Cant sell more that you have dumbassssss");
        } else {
            stock -= amount;
            IO.println("The stock is now: " + stock);
        }
    }

    public int getId() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getStock() {
        return stock;
    }

    public int getIdSupplier() {
        return supplier.getId();
    }

    @Override
    public String toString() {
        return "Product{" +
                "code=" + code +
                ", name='" + name + '\'' +
                ", price=" + price +
                ", stock=" + stock +
                ", supplier=" + supplier.getId() +
                '}';
    }
}
