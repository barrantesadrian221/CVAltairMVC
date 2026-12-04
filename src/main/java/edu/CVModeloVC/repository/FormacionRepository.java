package edu.CVModeloVC.repository;

import edu.CVModeloVC.entity.Formacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface FormacionRepository extends JpaRepository<Formacion, Long> {
    List<Formacion> findByAlumno_IdAlumnoOrderByIdFormacionDesc(Long idAlumno);
}
