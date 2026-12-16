module ec.edu.espoch.leccion {
    requires javafx.controls;
    requires javafx.fxml;

    opens ec.edu.espoch.leccion to javafx.fxml;
    exports ec.edu.espoch.leccion;
}
