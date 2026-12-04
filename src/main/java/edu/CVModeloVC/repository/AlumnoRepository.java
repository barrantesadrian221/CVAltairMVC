package edu.CVModeloVC.repository;

import edu.CVModeloVC.entity.Alumno;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface AlumnoRepository extends JpaRepository<Alumno, Long> {
    Optional<Alumno> findByEmail(String email);

    // Para comprobar en el alta opcional si ese email ya está registrado
    boolean existsByEmail(String email);


    Optional<Alumno>findByDni(String dni);

    boolean existsByDni(String dni);

}
