package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.dao.AsignaturaDAO;
import ec.edu.esfot.instituto.dao.EstudianteDAO;
import ec.edu.esfot.instituto.dao.NotaDAO;
import ec.edu.esfot.instituto.modelos.Asignatura;
import ec.edu.esfot.instituto.modelos.Estudiante;
import ec.edu.esfot.instituto.util.Navegador;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import java.io.IOException;
import java.sql.SQLException;

public class RegistrarNotaController {
    @FXML private ComboBox<Estudiante> cmbEstudiante;
    @FXML private ComboBox<Asignatura> cmbAsignatura;
    @FXML private TextField txtNota;
    @FXML private Label lblResultado;

    private final NotaDAO notaDAO = new NotaDAO();

    @FXML
    public void initialize() {
        try {
            cmbEstudiante.setItems(FXCollections.observableArrayList(
                    new EstudianteDAO().consultarEstudiantes()));
            cmbAsignatura.setItems(FXCollections.observableArrayList(
                    new AsignaturaDAO().consultarAsignaturas()));
        } catch (SQLException e) {
            mostrar("Error al cargar datos de la base de datos", false);
        } catch (SecurityException e) {
            mostrar("Acceso denegado", false);
        }
    }

    @FXML
    private void registrar() {
        Estudiante est = cmbEstudiante.getValue();
        Asignatura asig = cmbAsignatura.getValue();
        String texto = txtNota.getText().trim().replace(',', '.');

        if (est == null) { mostrar("Seleccione un estudiante", false); return; }
        if (asig == null) { mostrar("Seleccione una asignatura", false); return; }
        if (texto.isEmpty()) { mostrar("Ingrese la calificación", false); return; }

        try {
            double nota = Double.parseDouble(texto);
            int filas = notaDAO.registrar(est.getId(), asig.getId(), nota);
            if (filas == 1) {
                mostrar("Calificación registrada correctamente", true);
                limpiarCampos();
            } else {
                mostrar("No se pudo registrar la calificación", false);
            }
        } catch (NumberFormatException e) {
            mostrar("La calificación debe ser numérica", false);
        } catch (IllegalArgumentException e) {
            mostrar(e.getMessage(), false);          // fuera de rango / no finita
        } catch (IllegalStateException e) {
            mostrar(e.getMessage(), false);          // duplicada
        } catch (SecurityException e) {
            mostrar("Acceso denegado: solo un profesor puede registrar notas", false);
        } catch (SQLException e) {
            mostrar("Error de base de datos al registrar", false);
        }
    }

    @FXML
    private void limpiar() {
        limpiarCampos();
        lblResultado.setText("");
    }

    private void limpiarCampos() {
        cmbEstudiante.setValue(null);
        cmbAsignatura.setValue(null);
        txtNota.clear();
    }

    private void mostrar(String msg, boolean ok) {
        lblResultado.setStyle(ok ? "-fx-text-fill: green;" : "-fx-text-fill: red;");
        lblResultado.setText(msg);
    }

    @FXML
    private void volver() throws IOException {
        Navegador.cambiar(txtNota, "profesor-menu-view.fxml", "Menú profesor");
    }
}