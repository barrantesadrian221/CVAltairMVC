package edu.CVModeloVC.repository;

import edu.CVModeloVC.entity.Idioma;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Consultas JPA de los idiomas registrados por los alumnos.
 */
@Repository
public interface IdiomaRepository extends JpaRepository<Idioma, Long> {
    /**
     * Lista los idiomas de un alumno por nombre en orden alfabético.
     *
     * @param idAlumno propietario de los idiomas
     * @return idiomas ordenados; lista vacía si no hay resultados
     */
    List<Idioma> findByAlumno_IdAlumnoOrderByNombreAsc(Long idAlumno);
}
