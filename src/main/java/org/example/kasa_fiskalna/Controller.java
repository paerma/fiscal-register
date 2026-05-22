package org.example.kasa_fiskalna;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;

import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Controller {
    Rachunek rachunek;
    double paymentSum;
    double sum;
    @FXML
    private Label lastSumLabel, sumLabel;
    @FXML
    private TextField searchID;
    @FXML
    private ListView<String> historyListView;
    @FXML
    private ListView<Product> cartUI;
    @FXML
    private AnchorPane addProductOverlay, payOverlay, lastSumOverlay,historyOverlay;
    private List<Product> allProducts;
    private final ObservableList<Product> basket = FXCollections.observableArrayList();

    @FXML
    protected void initialize(){

        allProducts = ReadProducts.loadProducts("products");
        cartUI.setItems(basket);

    }
    @FXML
    protected void onAddProductButton(){
        int searchId = Integer.parseInt(searchID.getText());

        for (Product p : allProducts){
            if (p.id == searchId){
                basket.add(p);
                break;
            }
        }
        addProductOverlay.setVisible(false);
        summary();
    }
    @FXML
    protected void simulateProduct(){
        Random random = new Random();
        int index = random.nextInt(0, allProducts.size());
        basket.add(allProducts.get(index));
        summary();
    }
    @FXML
    protected void openAddProductWindow() throws Exception {
        addProductOverlay.setVisible(true);
    }
    @FXML
    protected void summary() {
        sum = 0;
        for(Product p : basket){
            sum += p.price;
            sumLabel.setText("Sum - " + sum + " zl");
        }
    }
    @FXML
    protected void goToPayment(){
        if(!basket.isEmpty()) {
            payOverlay.setVisible(true);
        }

    }
    @FXML
    protected void onParagonPayment() {
        rachunek = new Paragon(basket);
        paymentSum = rachunek.calculateSum();
        showSum();
        saveTransaction(rachunek);

    }
    @FXML
    protected void onFakturaPayment() {
        rachunek = new Faktura(basket);
        paymentSum = rachunek.calculateSum();
        showSum();
        saveTransaction(rachunek);

    }
    public void saveTransaction(Rachunek doc) {
        try (FileWriter writer = new FileWriter("transactions.txt", true)) {
            String date = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            writer.write(date + " | " + doc.formatLog() + "\n");
            basket.clear();
            payOverlay.setVisible(false);
            sumLabel.setText("");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
@FXML
    protected void showSum() {
        lastSumOverlay.setVisible(true);
    lastSumLabel.setText(String.format("%.2f zl", paymentSum));
}
@FXML
    protected void closeSum() {
        lastSumOverlay.setVisible(false);
}
    public void showHistory() {
        File file = new File("transactions.txt");
        if (!file.exists()) return;

        try {
            List<String> lines = Files.readAllLines(file.toPath());
            Collections.reverse(lines);
            List<String> lastTen = lines.stream().limit(10).toList();
            historyListView.getItems().setAll(lastTen);
            historyOverlay.setVisible(true);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    @FXML
    public void openHistory() {
        refreshHistory();
        historyOverlay.setVisible(true);
    }

    @FXML
    public void closeHistory() {
        historyOverlay.setVisible(false);
    }

    @FXML
    public void refreshHistory() {
        File file = new File("transactions.txt");
        if (!file.exists()) {
            historyListView.getItems().setAll("No transactions found.");
            return;
        }

        try {

            List<String> lines = Files.readAllLines(file.toPath());

            historyListView.getItems().setAll(lines);
        } catch (IOException e) {
            historyListView.getItems().setAll("Error reading file: " + e.getMessage());
        }
    }



}