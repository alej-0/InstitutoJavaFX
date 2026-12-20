module ec.edu.esfot.instituto {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;

    opens ec.edu.esfot.instituto to javafx.fxml;
    opens ec.edu.esfot.instituto.controladores to javafx.fxml;
    opens ec.edu.esfot.instituto.modelos to javafx.base;

    exports ec.edu.esfot.instituto;
    exports ec.edu.esfot.instituto.controladores;
    exports ec.edu.esfot.instituto.modelos;
}