package edu.CVModeloVC.repository;

import edu.CVModeloVC.entity.Experiencia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Acceso JPA a experiencias y consulta ordenada por identificador descendente.
 */
@Repository
public interface ExperienciaRepository extends JpaRepository<Experiencia, Long> {
    /**
     * Obtiene las experiencias de un alumno, de la más reciente por ID a la más antigua.
     *
     * @param idAlumno propietario de las experiencias
     * @return lista ordenada; vacía si el alumno no tiene experiencias
     */
    List<Experiencia> findByAlumno_IdAlumnoOrderByIdExperienciaDesc(Long idAlumno);
}
