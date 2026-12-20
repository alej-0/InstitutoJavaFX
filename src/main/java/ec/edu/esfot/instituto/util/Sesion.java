package ec.edu.esfot.instituto.util;

import ec.edu.esfot.instituto.modelos.Usuario;

public class Sesion {
    private static Usuario actual;

    public static void iniciar(Usuario u) { actual = u; }
    public static Usuario getActual() { return actual; }
    public static void cerrar() { actual = null; }
    public static boolean activa() { return actual != null; }
}