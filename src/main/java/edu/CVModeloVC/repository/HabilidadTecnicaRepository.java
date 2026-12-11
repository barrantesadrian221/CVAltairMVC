package edu.CVModeloVC.repository;

import edu.CVModeloVC.entity.HabilidadTecnica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Consultas JPA de las habilidades técnicas.
 */
@Repository
public interface HabilidadTecnicaRepository extends JpaRepository<HabilidadTecnica, Long> {
    /**
     * Lista las habilidades de un alumno por nombre en orden alfabético.
     *
     * @param idAlumno propietario de las habilidades
     * @return habilidades ordenadas; lista vacía si no hay resultados
     */
    List<HabilidadTecnica> findByAlumno_IdAlumnoOrderByNombreAsc(Long idAlumno);
}
