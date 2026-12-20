package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.dao.AsignaturaDAO;
import ec.edu.esfot.instituto.modelos.Asignatura;
import ec.edu.esfot.instituto.util.Navegador;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.io.IOException;
import java.sql.SQLException;

public class AsignaturasController {
    @FXML private TableView<Asignatura> tabla;
    @FXML private TableColumn<Asignatura, Integer> colId, colCreditos;
    @FXML private TableColumn<Asignatura, String> colNombre;
    @FXML private Label lblMensaje;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colCreditos.setCellValueFactory(new PropertyValueFactory<>("creditos"));
        try {
            tabla.setItems(FXCollections.observableArrayList(
                    new AsignaturaDAO().consultarAsignaturas()));
        } catch (SQLException e) {
            lblMensaje.setText("Error al consultar la base de datos");
        } catch (SecurityException e) {
            lblMensaje.setText("Acceso denegado");
        }
    }

    @FXML
    private void volver() throws IOException {
        Navegador.cambiar(tabla, "profesor-menu-view.fxml", "Menú profesor");
    }
}