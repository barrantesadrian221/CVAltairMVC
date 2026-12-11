package edu.CVModeloVC.datos.perfil;

/**
 * Datos personales destinados a formularios de gestión del perfil.
 * No debe usarse como DTO de sesión porque incluye identificadores personales.
 *
 * @param nombre nombre del alumno
 * @param apellidos apellidos del alumno
 * @param email correo electrónico
 * @param dni dni del alumno
 * @param telefono teléfono de contacto, si se recopila
 * @param numeroSeguridadSocial identificador de seguridad social
 */
public record AlumnoDatos(
        String nombre,
        String apellidos,
        String email,
        String dni,
        String telefono,
        String numeroSeguridadSocial
) {
}
