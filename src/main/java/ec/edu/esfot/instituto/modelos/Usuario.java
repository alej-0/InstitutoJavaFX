package ec.edu.esfot.instituto.modelos;

public class Usuario {
    private int id;
    private String usuario, perfil;
    private Integer estudianteId;

    public Usuario(int id, String usuario, String perfil, Integer estudianteId) {
        this.id = id; this.usuario = usuario;
        this.perfil = perfil; this.estudianteId = estudianteId;
    }
    public int getId() { return id; }
    public String getUsuario() { return usuario; }
    public String getPerfil() { return perfil; }
    public Integer getEstudianteId() { return estudianteId; }
    public boolean esProfesor() { return "PROFESOR".equals(perfil); }
    public boolean esEstudiante() { return "ESTUDIANTE".equals(perfil); }
}