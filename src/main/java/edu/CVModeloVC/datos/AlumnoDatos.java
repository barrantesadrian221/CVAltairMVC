package edu.CVModeloVC.datos;

/** Datos del alumno que se muestran en el CV. */
public record AlumnoDatos(
        String nombre,
        String apellidos,
        String email,
        String dni,
        String telefono,
        String numeroSeguridadSocial
) {
}
