package edu.CVModeloVC.repository;

import edu.CVModeloVC.entity.CV;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Persistencia JPA de los currículums.
 */
@Repository
public interface CvRepository extends JpaRepository<CV, Long> {
    /**
     * Busca el único CV asociado al alumno indicado.
     *
     * @param idAlumno identificador del alumno propietario
     * @return CV encontrado o vacío si todavía no existe
     */
    Optional<CV> findByAlumno_IdAlumno(Long idAlumno);
}
