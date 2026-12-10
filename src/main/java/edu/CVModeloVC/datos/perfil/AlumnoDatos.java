package edu.CVModeloVC.datos.perfil;

/** Datos personales del alumno para la gestión de su perfil. */
public record AlumnoDatos(
        String nombre,
        String apellidos,
        String email,
        String dni,
        String telefono,
        String numeroSeguridadSocial
) {
}
