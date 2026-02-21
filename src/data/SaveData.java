package data;

import classes.Portfolio;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

public class SaveData {

    public static void save(String file, Portfolio p) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(file))) {
            oos.writeObject(p);
            System.out.println("Portfolio saved on: " + file);
        } catch (Exception e) {
            System.out.println("Error saving: " + e.getMessage());
        }
    }
}
