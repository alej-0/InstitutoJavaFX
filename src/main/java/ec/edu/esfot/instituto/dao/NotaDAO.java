package ec.edu.esfot.instituto.dao;

import ec.edu.esfot.instituto.conexiones.conectorMysql;
import ec.edu.esfot.instituto.modelos.Nota;
import ec.edu.esfot.instituto.modelos.Usuario;
import ec.edu.esfot.instituto.util.Sesion;
import java.sql.*;
import java.util.ArrayList;

public class NotaDAO {

    public ArrayList<Nota> consultarMisNotas() throws SQLException {
        Usuario u = Sesion.getActual();
        if (u == null || !u.esEstudiante() || u.getEstudianteId() == null)
            throw new SecurityException("Acceso denegado");

        ArrayList<Nota> lista = new ArrayList<>();
        String sql = "SELECT a.nombre AS asignatura, n.calificacion " +
                "FROM notas n JOIN asignaturas a ON n.asignatura_id=a.id " +
                "WHERE n.estudiante_id=? ORDER BY a.nombre";
        try (Connection c = conectorMysql.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, u.getEstudianteId());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Nota(u.getUsuario(),
                            rs.getString("asignatura"), rs.getDouble("calificacion")));
                }
            }
        }
        return lista;
    }

    public ArrayList<Nota> consultarTodas() throws SQLException {
        Usuario u = Sesion.getActual();
        if (u == null || !u.esProfesor())
            throw new SecurityException("Acceso denegado");

        ArrayList<Nota> lista = new ArrayList<>();
        String sql = "SELECT CONCAT(e.nombre,' ',e.apellido) AS estudiante, " +
                "a.nombre AS asignatura, n.calificacion " +
                "FROM notas n " +
                "JOIN estudiantes e ON n.estudiante_id=e.id " +
                "JOIN asignaturas a ON n.asignatura_id=a.id " +
                "ORDER BY e.apellido, a.nombre";
        try (Connection c = conectorMysql.conectar();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Nota(rs.getString("estudiante"),
                        rs.getString("asignatura"), rs.getDouble("calificacion")));
            }
        }
        return lista;
    }

    public boolean existe(int estudianteId, int asignaturaId) throws SQLException {
        String sql = "SELECT 1 FROM notas WHERE estudiante_id=? AND asignatura_id=?";
        try (Connection c = conectorMysql.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, estudianteId);
            ps.setInt(2, asignaturaId);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        }
    }

    public int registrar(int estudianteId, int asignaturaId, double calificacion)
            throws SQLException {
        Usuario u = Sesion.getActual();
        if (u == null || !u.esProfesor())
            throw new SecurityException("Solo un PROFESOR puede registrar notas");
        if (!Double.isFinite(calificacion) || calificacion < 0 || calificacion > 10)
            throw new IllegalArgumentException("La nota debe estar entre 0 y 10");
        if (existe(estudianteId, asignaturaId))
            throw new IllegalStateException("Ya existe una nota para ese estudiante y asignatura");

        String sql = "INSERT INTO notas " +
                "(estudiante_id, asignatura_id, profesor_id, calificacion) " +
                "VALUES (?,?,?,?)";
        try (Connection c = conectorMysql.conectar();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, estudianteId);
            ps.setInt(2, asignaturaId);
            ps.setInt(3, u.getId());
            ps.setDouble(4, calificacion);
            return ps.executeUpdate();
        }
    }
}