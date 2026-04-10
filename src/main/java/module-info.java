
module org.example.week11_lab2 {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.week11_lab2 to javafx.fxml;
    exports org.example.week11_lab2;
}