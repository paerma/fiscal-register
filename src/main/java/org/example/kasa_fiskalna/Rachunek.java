package org.example.kasa_fiskalna;

import java.time.LocalDateTime;
import java.util.List;

abstract class Rachunek {
    List<Product> basket;
    double tax;
    double sum;
    LocalDateTime dateTime;

    Rachunek(List<Product> basket, double tax) {
    this.basket = basket;
    this.tax = tax;
    }

    double calculateSum() {
        double totalValue = 0;
    for(Product p : basket){
        totalValue += p.price;
    }
    sum = totalValue + totalValue * tax;
    return sum;
    }
    double calculateTax(){
        double totalValue = 0;
        for(Product p : this.basket){
            totalValue += p.price;
        }
        this.sum = totalValue * tax;
        return this.sum;
    }
    public abstract String formatLog();
}


class Paragon extends Rachunek {

    Paragon(List<Product> basket) {
        super(basket,0.08);

    }
    public String formatLog() {
        StringBuilder res = new StringBuilder("\n---------- PARAGON ----------\n");

        for (Product p : basket) {
            res.append(p.toString()).append("\n");
        }

        res.append("-------------------------\n");
        res.append(String.format("SUMA PTU: %.2f zł\n", calculateTax()));
        res.append(String.format("SUMA PLN: %.2f zł\n", calculateSum()));
        res.append("-------------------------\n");

        return res.toString();
    }
}

class Faktura extends Rachunek {
    Faktura(List<Product> basket) {
        super(basket, 0.23);

    }

    public String formatLog() {
            StringBuilder res = new StringBuilder("\n---------- FAKTURA ----------\n");
            for (Product p : basket) {
                res.append(p.toString()).append("\n");
            }
            res.append("-------------------------\n");
        res.append(String.format("SUMA PTU: %.2f zł\n", calculateTax()));
            res.append(String.format("SUMA PLN: %.2f zł\n", calculateSum()));
            res.append("-------------------------\n");

            return res.toString();
        }
    }

