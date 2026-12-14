package edu.CVModeloVC.datos.perfil;

/**
 * Identidad mínima que la aplicación conserva en una sesión autenticada.
 *
 * @param idAlumno identificador usado para localizar los datos del propietario
 * @param nombre nombre mostrado en la interfaz
 * @param apellidos apellidos mostrados en la interfaz
 * @param email correo asociado a la cuenta
 * @param tutorialCompletado indica si el alumno ya completó el tutorial
 */
public record AlumnoSesionDatos(
        Long idAlumno,
        String nombre,
        String apellidos,
        String email,
        boolean tutorialCompletado
) {
}
