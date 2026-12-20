package ec.edu.esfot.instituto.controladores;

import ec.edu.esfot.instituto.dao.UsuarioDAO;
import ec.edu.esfot.instituto.modelos.Usuario;
import ec.edu.esfot.instituto.util.Navegador;
import ec.edu.esfot.instituto.util.Sesion;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import java.io.IOException;
import java.sql.SQLException;

public class LoginController {
    @FXML private TextField txtUsuario;
    @FXML private PasswordField txtClave;
    @FXML private Label lblMensaje;

    private final UsuarioDAO dao = new UsuarioDAO();

    @FXML
    private void ingresar() {
        String usuario = txtUsuario.getText().trim();
        String clave = txtClave.getText();

        if (usuario.isEmpty() || clave.isEmpty()) {
            lblMensaje.setText("Ingrese usuario y contraseña");
            return;
        }
        try {
            Usuario u = dao.autenticar(usuario, clave);
            if (u == null) {
                lblMensaje.setText("Credenciales incorrectas");
                txtClave.clear();
                return;
            }
            Sesion.iniciar(u);
            if (u.esProfesor()) {
                Navegador.cambiar(txtUsuario, "profesor-menu-view.fxml", "Menú profesor");
            } else {
                Navegador.cambiar(txtUsuario, "estudiante-menu-view.fxml", "Menú estudiante");
            }
        } catch (SQLException e) {
            lblMensaje.setText("Error de conexión con la base de datos");
        } catch (IOException | RuntimeException e) {
        Sesion.cerrar();
        lblMensaje.setText("No se pudo cargar la pantalla");
    }

    }

    @FXML
    private void limpiar() {
        txtUsuario.clear();
        txtClave.clear();
        lblMensaje.setText("");
        txtUsuario.requestFocus();
    }
}