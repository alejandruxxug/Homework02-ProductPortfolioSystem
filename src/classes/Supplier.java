package classes;

import java.io.Serializable;

public class Supplier implements Serializable {
    private static int counter =0;
    private int id;
    private String name;
    private String phone;

    public Supplier(String name, String phone) {
        id = counter++;
        this.name = name;
        this.phone = phone;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        return "Supplier{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
