package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.modelos.Usuario;
import ec.edu.esfot.instituto.util.Navegador;
import ec.edu.esfot.instituto.util.Sesion;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import java.io.IOException;

public class MenuProfesorController {
    @FXML private Label lblNombre, lblPerfil;

    @FXML
    public void initialize() {
        Usuario u = Sesion.getActual();
        if (u != null) {
            lblNombre.setText("Usuario: " + u.getUsuario());
            lblPerfil.setText("Perfil: " + u.getPerfil());
        }
    }

    @FXML private void verEstudiantes() throws IOException {
        Navegador.cambiar(lblNombre, "estudiantes-view.fxml", "Estudiantes");
    }
    @FXML private void verAsignaturas() throws IOException {
        Navegador.cambiar(lblNombre, "asignaturas-view.fxml", "Asignaturas");
    }
    @FXML private void registrarNota() throws IOException {
        Navegador.cambiar(lblNombre, "registrar-nota-view.fxml", "Registrar calificación");
    }
    @FXML private void verNotas() throws IOException {
        Navegador.cambiar(lblNombre, "notas-view.fxml", "Calificaciones");
    }
    @FXML private void cerrarSesion() throws IOException {
        Sesion.cerrar();
        Navegador.cambiar(lblNombre, "login-view.fxml", "Instituto - Inicio de sesión");
    }
}