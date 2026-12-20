package ec.edu.esfot.instituto.dao;

import ec.edu.esfot.instituto.conexiones.conectorMysql;
import ec.edu.esfot.instituto.modelos.Usuario;
import java.sql.*;

public class UsuarioDAO {

    // Devuelve el usuario o null si las credenciales son incorrectas
    public Usuario autenticar(String usuario, String clave) throws SQLException {
        String sql = "SELECT id, usuario, perfil, estudiante_id FROM usuarios " +
                "WHERE usuario=? AND contrasena=SHA2(?,256)";
        try (Connection c = conectorMysql.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, usuario);
            ps.setString(2, clave);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    int est = rs.getInt("estudiante_id");
                    Integer estudianteId = rs.wasNull() ? null : est;
                    return new Usuario(rs.getInt("id"), rs.getString("usuario"),
                            rs.getString("perfil"), estudianteId);
                }
                return null;
            }
        }
    }
}