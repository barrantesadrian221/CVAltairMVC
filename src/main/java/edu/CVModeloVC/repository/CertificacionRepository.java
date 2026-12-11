package edu.CVModeloVC.repository;

import edu.CVModeloVC.entity.Certificacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Consultas JPA de las certificaciones profesionales.
 */
@Repository
public interface CertificacionRepository extends JpaRepository<Certificacion, Long> {
    /**
     * Lista las certificaciones de un alumno de la fecha más reciente a la más antigua.
     *
     * @param idAlumno propietario de las certificaciones
     * @return certificaciones ordenadas; lista vacía si no hay resultados
     */
    List<Certificacion> findByAlumno_IdAlumnoOrderByFechaObtencionDesc(Long idAlumno);
}
