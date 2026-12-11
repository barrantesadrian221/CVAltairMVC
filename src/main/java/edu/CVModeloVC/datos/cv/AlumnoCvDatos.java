package edu.CVModeloVC.datos.cv;

/**
 * Datos de contacto no sensibles que se muestran en el encabezado del CV.
 *
 * @param nombre nombre del alumno
 * @param apellidos apellidos del alumno
 * @param email correo de contacto
 */
public record AlumnoCvDatos(
        String nombre,
        String apellidos,
        String email,
        String telefono
) {
}
