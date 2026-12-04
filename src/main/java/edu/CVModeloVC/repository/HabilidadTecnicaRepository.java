package edu.CVModeloVC.repository;

import edu.CVModeloVC.entity.HabilidadTecnica;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HabilidadTecnicaRepository extends JpaRepository<HabilidadTecnica, Long> {
    List<HabilidadTecnica> findByAlumno_IdAlumnoOrderByNombreAsc(Long idAlumno);
}
