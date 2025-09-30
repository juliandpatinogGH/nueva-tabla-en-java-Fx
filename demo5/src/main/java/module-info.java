module co.edu.uniquindio.demo5 {
    requires javafx.controls;
    requires javafx.fxml;


    opens co.edu.uniquindio.demo5 to javafx.fxml;
    exports co.edu.uniquindio.demo5;
}