# InstitutoJavaFX

**Estudiante:** Daniel Bravo — ESFOT, EPN
**Asignatura:** Programación Orientada a Objetos

## Descripción
Aplicación de escritorio para autenticar usuarios, consultar información
académica y registrar calificaciones, con perfiles ESTUDIANTE y PROFESOR.

## Tecnologías
Java 21, JavaFX 21, FXML, Scene Builder, Maven, JDBC, MySQL 8,
phpMyAdmin, IntelliJ IDEA, Git/GitHub.

## Arquitectura
Usuario → FXML → Controladores → DAO → Conexión JDBC → MySQL

- `modelos/`: Estudiante, Asignatura, Usuario, Nota
- `dao/`: UsuarioDAO, EstudianteDAO, AsignaturaDAO, NotaDAO
- `controladores/`: un controlador por vista
- `conexiones/`: conectorMysql
- `util/`: Sesion, Navegador (control de acceso)

## Modelo de datos
- estudiantes(id, nombre, apellido, carrera, edad, promedio)
- asignaturas(id, nombre, creditos)
- usuarios(id, usuario, contrasena, perfil, estudiante_id)
- notas(id, estudiante_id, asignatura_id, profesor_id, calificacion)
  - UNIQUE(estudiante_id, asignatura_id); calificación entre 0 y 10

## Instalación
1. Instalar JDK 21, MySQL 8 (XAMPP) y IntelliJ.
2. Ejecutar `sql/instituto.sql` en la pestaña SQL de phpMyAdmin.
3. Clonar el repositorio y abrirlo en IntelliJ (importar como Maven).

## Configuración MySQL
Editar `conectorMysql.java`: URL `localhost:3306/instituto`,
usuario `root` y contraseña local.

## Ejecución
Ejecutar la clase `Launcher`.

## Cuentas ficticias
| Usuario | Contraseña | Perfil |
|---|---|---|
| ana | ana123 | ESTUDIANTE |
| luis | luis123 | ESTUDIANTE |
| maria | maria123 | ESTUDIANTE |
| diego | diego123 | ESTUDIANTE |
| sofia | sofia123 | ESTUDIANTE |
| carlos | carlos123 | ESTUDIANTE |
| elena | elena123 | ESTUDIANTE |
| jorge | jorge123 | ESTUDIANTE |
| profesor | profe123 | PROFESOR |
| profesor2 | profe456 | PROFESOR |

SHA2 se usa solo con fines académicos; en producción se requieren
hashes con salt (bcrypt, Argon2).

## Capturas
![Login](capturas/menu_ana.jpg)
![Notas](capturas/calf_profe.jpg)

## Resultados de pruebas
| N.º | Prueba | Resultado |
|---|---|---|
| 1 | Login estudiante válido | OK |
| 2 | Login profesor válido | OK |
| 3 | Credenciales incorrectas | OK |
| 4 | Campos vacíos | OK |
| 5 | Notas propias | OK |
| 6 | Consultar estudiantes | OK |
| 7 | Consultar asignaturas | OK |
| 8 | Registrar nota válida | OK |
| 9 | Nota negativa | OK |
| 10 | Nota > 10 | OK |
| 11 | Texto como nota | OK |
| 12 | Nota duplicada | OK |
| 13 | Sin estudiante | OK |
| 14 | Sin asignatura | OK |
| 15 | Todas las notas | OK |
| 16 | Estudiante intenta función de profesor | OK |
| 17 | Cerrar sesión | OK |
| 18 | Otro usuario | OK |
| 19 | Reinicio de aplicación | OK |
| 20 | MySQL no disponible | OK |
