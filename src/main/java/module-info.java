module org.example.kasa_fiskalna {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens org.example.kasa_fiskalna to javafx.fxml;
    exports org.example.kasa_fiskalna;
}