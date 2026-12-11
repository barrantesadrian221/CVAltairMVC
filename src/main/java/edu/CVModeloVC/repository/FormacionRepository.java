package edu.CVModeloVC.repository;

import edu.CVModeloVC.entity.Formacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Consultas JPA de los registros de formación académica.
 */
@Repository
public interface FormacionRepository extends JpaRepository<Formacion, Long> {
    /**
     * Lista la formación de un alumno ordenada por ID descendente.
     *
     * @param idAlumno propietario de los registros
     * @return formaciones ordenadas; lista vacía si no hay resultados
     */
    List<Formacion> findByAlumno_IdAlumnoOrderByIdFormacionDesc(Long idAlumno);
}
