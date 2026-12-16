module ec.edu.espoch.yasuniexplora {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.base;

    opens ec.edu.espoch.yasuniexplora.Controlador.ControladorInterfaz to javafx.fxml;

    exports ec.edu.espoch.yasuniexplora.Modelo;
    exports ec.edu.espoch.yasuniexplora.DAO;
    exports ec.edu.espoch.yasuniexplora.Controlador.ControladorInterfaz;
    exports ec.edu.espoch.yasuniexplora.Prueba;
}