package ec.edu.esfot.instituto.dao;

import ec.edu.esfot.instituto.conexiones.conectorMysql;
import ec.edu.esfot.instituto.modelos.Asignatura;
import ec.edu.esfot.instituto.modelos.Usuario;
import ec.edu.esfot.instituto.util.Sesion;
import java.sql.*;
import java.util.ArrayList;

public class AsignaturaDAO {

    public ArrayList<Asignatura> consultarAsignaturas() throws SQLException {
        Usuario u = Sesion.getActual();
        if (u == null || !u.esProfesor())
            throw new SecurityException("Acceso denegado");

        ArrayList<Asignatura> lista = new ArrayList<>();
        String sql = "SELECT id, nombre, creditos FROM asignaturas ORDER BY id";
        try (Connection c = conectorMysql.conectar();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Asignatura(rs.getInt("id"),
                        rs.getString("nombre"), rs.getInt("creditos")));
            }
        }
        return lista;
    }
}