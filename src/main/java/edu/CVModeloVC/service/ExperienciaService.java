package edu.CVModeloVC.service;

import edu.CVModeloVC.entity.Experiencia;

import java.util.List;
import java.util.Optional;

/** Operaciones CRUD de las experiencias de un alumno. */
public interface ExperienciaService {
    /**
     * Lista las experiencias asociadas al alumno.
     *
     * @param idAlumno propietario de las experiencias
     * @return experiencias del alumno; lista vacía si no tiene
     */
    List<Experiencia> listarPorAlumno(Long idAlumno);

    /**
     * Busca una experiencia por su identificador.
     *
     * @param idExperiencia identificador de la experiencia
     * @return la experiencia si existe
     */
    Optional<Experiencia> buscarPorId(Long idExperiencia);

    /**
     * Crea una experiencia y la asocia al alumno indicado.
     *
     * @param idAlumno propietario
     * @param experiencia datos que se van a guardar
     * @return experiencia persistida
     */
    Experiencia crear(Long idAlumno, Experiencia experiencia);

    /**
     * Actualiza una experiencia solo si pertenece al alumno indicado.
     *
     * @param idAlumno propietario autorizado
     * @param idExperiencia registro que se actualizará
     * @param datosActualizados nuevos datos
     * @return experiencia actualizada
     */
    Experiencia actualizar(Long idAlumno, Long idExperiencia, Experiencia datosActualizados);

    /**
     * Elimina una experiencia perteneciente al alumno indicado.
     *
     * @param idAlumno propietario autorizado
     * @param idExperiencia registro que se eliminará
     */
    void eliminar(Long idAlumno, Long idExperiencia);
}
