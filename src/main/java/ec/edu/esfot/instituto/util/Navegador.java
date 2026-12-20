package ec.edu.esfot.instituto.util;

import ec.edu.esfot.instituto.modelos.Usuario;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.Set;

public class Navegador {
    private static final Set<String> SOLO_PROFESOR = Set.of(
            "profesor-menu-view.fxml", "estudiantes-view.fxml",
            "asignaturas-view.fxml", "registrar-nota-view.fxml");
    private static final Set<String> SOLO_ESTUDIANTE = Set.of(
            "estudiante-menu-view.fxml");

    private static boolean permitido(String fxml, Usuario u) {
        if (fxml.equals("login-view.fxml")) return true;
        if (u == null) return false;
        if (SOLO_PROFESOR.contains(fxml)) return u.esProfesor();
        if (SOLO_ESTUDIANTE.contains(fxml)) return u.esEstudiante();
        return true; // notas-view: cualquier usuario autenticado
    }

    public static void cambiar(Node origen, String fxml, String titulo)
            throws IOException {
        Usuario u = Sesion.getActual();
        if (!permitido(fxml, u)) {
            new Alert(Alert.AlertType.ERROR,
                    "Acceso denegado. No tiene permiso para esta pantalla.").showAndWait();
            if (u != null) return;              // se queda donde está
            fxml = "login-view.fxml";           // sin sesión: al login
            titulo = "Instituto - Inicio de sesión";
        }
        FXMLLoader loader = new FXMLLoader(
                Navegador.class.getResource("/ec/edu/esfot/instituto/" + fxml));
        Stage stage = (Stage) origen.getScene().getWindow();
        stage.setScene(new Scene(loader.load()));
        stage.setTitle(titulo);
        stage.centerOnScreen();
    }
}