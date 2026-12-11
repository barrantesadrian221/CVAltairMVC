package edu.CVModeloVC.repository;

import edu.CVModeloVC.entity.Alumno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Consultas JPA para localizar alumnos existentes por sus datos de acceso o identidad.
 */
@Repository
public interface AlumnoRepository extends JpaRepository<Alumno, Long> {
    /**
     * Busca una cuenta por su dirección de correo electrónico.
     *
     * @param email correo registrado
     * @return cuenta encontrada o vacío
     */
    Optional<Alumno> findByEmail(String email);

    /**
     * Comprueba si ya existe una cuenta con ese email.
     *
     * @param email correo que se comprobará
     * @return true si hay una cuenta con el correo
     */
    boolean existsByEmail(String email);

    /**
     * Busca una cuenta por su DNI.
     *
     * @param dni documento nacional de identidad
     * @return cuenta encontrada o vacío
     */
    Optional<Alumno> findByDni(String dni);

    /**
     * Comprueba si el DNI ya está asociado a un alumno.
     *
     * @param dni documento que se comprobará
     * @return true si ya está registrado
     */
    boolean existsByDni(String dni);
}
