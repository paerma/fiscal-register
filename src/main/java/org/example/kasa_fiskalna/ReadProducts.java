package org.example.kasa_fiskalna;

import java.io.*;
import java.util.*;

public class ReadProducts {
    public static ArrayList<Product> loadProducts(String fileName) {
        ArrayList<Product> list = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(";");
                Product p = new Product(
                        Integer.parseInt(parts[0]), // ID
                        parts[1],                    // name
                        Double.parseDouble(parts[2]),// cost
                        Boolean.parseBoolean(parts[3])// if on weight
                );
                list.add(p);
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
        return list;
    }
}