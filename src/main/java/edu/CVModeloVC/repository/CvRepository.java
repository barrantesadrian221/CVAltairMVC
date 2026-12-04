package edu.CVModeloVC.repository;

import edu.CVModeloVC.entity.CV;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CvRepository extends JpaRepository<CV, Long> {
    Optional<CV> findByAlumno_IdAlumno(Long idAlumno);
}
