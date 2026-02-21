package data;

import classes.Portfolio;

import java.io.FileInputStream;
import java.io.ObjectInputStream;

public class ReadData {

    public static Portfolio read(String archivo) {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(archivo))) {
            Portfolio p = (Portfolio) ois.readObject();
            System.out.println("Porfolio read on: " + archivo);
            return p;
        } catch (Exception e) {
            System.out.println("Error reading: " + e.getMessage());
            return null;
        }
    }
}
