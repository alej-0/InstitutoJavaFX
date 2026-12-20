package ec.edu.esfot.instituto.dao;

import ec.edu.esfot.instituto.conexiones.conectorMysql;
import ec.edu.esfot.instituto.modelos.Estudiante;
import ec.edu.esfot.instituto.modelos.Usuario;
import ec.edu.esfot.instituto.util.Sesion;
import java.sql.*;
import java.util.ArrayList;

public class EstudianteDAO {

    public ArrayList<Estudiante> consultarEstudiantes() throws SQLException {
        Usuario u = Sesion.getActual();
        if (u == null || !u.esProfesor())
            throw new SecurityException("Acceso denegado");

        ArrayList<Estudiante> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, apellido, carrera, edad, promedio " +
                "FROM estudiantes ORDER BY id";
        try (Connection c = conectorMysql.conectar();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Estudiante(rs.getInt("id"), rs.getString("nombre"),
                        rs.getString("apellido"), rs.getString("carrera"),
                        rs.getInt("edad"), rs.getDouble("promedio")));
            }
        }
        return lista;
    }
}