package edu.CVModeloVC.service;

import edu.CVModeloVC.datos.perfil.AlumnoSesionDatos;

import java.util.Optional;

/** Consultas y autenticación de alumnos ya registrados. */
public interface AlumnoService {
    /**
     * Busca un alumno por su identificador.
     *
     * @param idAlumno identificador de la cuenta
     * @return datos mínimos del alumno o vacío si no existe
     */
    Optional<AlumnoSesionDatos> buscarPorId(Long idAlumno);

    /**
     * Busca un alumno por el correo usado como nombre de acceso.
     *
     * @param email correo electrónico de la cuenta
     * @return datos mínimos del alumno o vacío si no se encuentra
     */
    Optional<AlumnoSesionDatos> buscarPorEmail(String email);

    /**
     * Verifica las credenciales de un alumno ya registrado.
     *
     * @param email correo de acceso
     * @param password contraseña original presentada por el usuario
     * @return datos mínimos del alumno si las credenciales son válidas; vacío en caso contrario
     */
    Optional<AlumnoSesionDatos> autenticar(String email, String password);
}
