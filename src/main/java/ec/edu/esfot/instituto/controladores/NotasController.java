package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.dao.NotaDAO;
import ec.edu.esfot.instituto.modelos.Nota;
import ec.edu.esfot.instituto.modelos.Usuario;
import ec.edu.esfot.instituto.util.Navegador;
import ec.edu.esfot.instituto.util.Sesion;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.io.IOException;
import java.sql.SQLException;

public class NotasController {
    @FXML private TableView<Nota> tabla;
    @FXML private TableColumn<Nota, String> colEstudiante, colAsignatura;
    @FXML private TableColumn<Nota, Double> colNota;
    @FXML private Label lblMensaje;

    private final NotaDAO dao = new NotaDAO();

    @FXML
    public void initialize() {
        colEstudiante.setCellValueFactory(new PropertyValueFactory<>("estudiante"));
        colAsignatura.setCellValueFactory(new PropertyValueFactory<>("asignatura"));
        colNota.setCellValueFactory(new PropertyValueFactory<>("calificacion"));

        Usuario u = Sesion.getActual();
        if (u == null) {
            lblMensaje.setText("Debe iniciar sesión");
            return;
        }
        try {
            if (u.esProfesor()) {
                tabla.setItems(FXCollections.observableArrayList(dao.consultarTodas()));
            } else {
                colEstudiante.setVisible(false);
                tabla.setItems(FXCollections.observableArrayList(dao.consultarMisNotas()));
            }
        } catch (SQLException e) {
            lblMensaje.setText("Error al consultar la base de datos");
        } catch (SecurityException e) {
            lblMensaje.setText("Acceso denegado");
        }
    }

    @FXML
    private void volver() throws IOException {
        Usuario u = Sesion.getActual();
        if (u != null && u.esProfesor()) {
            Navegador.cambiar(tabla, "profesor-menu-view.fxml", "Menú profesor");
        } else if (u != null) {
            Navegador.cambiar(tabla, "estudiante-menu-view.fxml", "Menú estudiante");
        } else {
            Navegador.cambiar(tabla, "login-view.fxml", "Instituto - Inicio de sesión");
        }
    }
}