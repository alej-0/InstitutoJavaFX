package ec.edu.esfot.instituto.modelos;

public class Nota {
    private int id, estudianteId, asignaturaId, profesorId;
    private double calificacion;
    private String estudiante, asignatura; // para mostrar (JOIN)

    //para registrar notas
    public Nota(int estudianteId, int asignaturaId,
                int profesorId, double calificacion) {
        this.estudianteId = estudianteId; this.asignaturaId = asignaturaId;
        this.profesorId = profesorId; this.calificacion = calificacion;
    }
    //para consultar notas
    public Nota(String estudiante, String asignatura, double calificacion) {
        this.estudiante = estudiante; this.asignatura = asignatura;
        this.calificacion = calificacion;
    }
    public int getId() { return id; }
    public int getEstudianteId() { return estudianteId; }
    public int getAsignaturaId() { return asignaturaId; }
    public int getProfesorId() { return profesorId; }
    public double getCalificacion() { return calificacion; }
    public String getEstudiante() { return estudiante; }
    public String getAsignatura() { return asignatura; }
}