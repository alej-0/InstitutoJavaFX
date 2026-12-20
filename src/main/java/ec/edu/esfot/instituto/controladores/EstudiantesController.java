package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.dao.EstudianteDAO;
import ec.edu.esfot.instituto.modelos.Estudiante;
import ec.edu.esfot.instituto.util.Navegador;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import java.io.IOException;
import java.sql.SQLException;

public class EstudiantesController {
    @FXML private TableView<Estudiante> tabla;
    @FXML private TableColumn<Estudiante, Integer> colId, colEdad;
    @FXML private TableColumn<Estudiante, String> colNombre, colApellido, colCarrera;
    @FXML private TableColumn<Estudiante, Double> colPromedio;
    @FXML private Label lblMensaje;

    @FXML
    public void initialize() {
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colNombre.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colApellido.setCellValueFactory(new PropertyValueFactory<>("apellido"));
        colCarrera.setCellValueFactory(new PropertyValueFactory<>("carrera"));
        colEdad.setCellValueFactory(new PropertyValueFactory<>("edad"));
        colPromedio.setCellValueFactory(new PropertyValueFactory<>("promedio"));
        try {
            tabla.setItems(FXCollections.observableArrayList(
                    new EstudianteDAO().consultarEstudiantes()));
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