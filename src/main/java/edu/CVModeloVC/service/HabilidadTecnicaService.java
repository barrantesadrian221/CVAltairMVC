package edu.CVModeloVC.service;

import edu.CVModeloVC.entity.HabilidadTecnica;

import java.util.List;
import java.util.Optional;

/** Operaciones CRUD de las habilidades técnicas de un alumno. */
public interface HabilidadTecnicaService {
    /**
     * Lista las habilidades técnicas del alumno.
     *
     * @param idAlumno propietario de los registros
     * @return habilidades encontradas; lista vacía si no tiene
     */
    List<HabilidadTecnica> listarPorAlumno(Long idAlumno);

    /**
     * Busca una habilidad por su identificador.
     *
     * @param idHabilidadTecnica identificador del registro
     * @return la habilidad si existe
     */
    Optional<HabilidadTecnica> buscarPorId(Long idHabilidadTecnica);

    /**
     * Crea una habilidad y la asocia al alumno indicado.
     *
     * @param idAlumno propietario
     * @param habilidad datos que se van a guardar
     * @return habilidad persistida
     */
    HabilidadTecnica crear(Long idAlumno, HabilidadTecnica habilidad);

    /**
     * Actualiza una habilidad solo si pertenece al alumno indicado.
     *
     * @param idAlumno propietario autorizado
     * @param idHabilidadTecnica registro que se actualizará
     * @param datosActualizados nuevos datos
     * @return habilidad actualizada
     */
    HabilidadTecnica actualizar(Long idAlumno, Long idHabilidadTecnica, HabilidadTecnica datosActualizados);

    /**
     * Elimina una habilidad perteneciente al alumno indicado.
     *
     * @param idAlumno propietario autorizado
     * @param idHabilidadTecnica registro que se eliminará
     */
    void eliminar(Long idAlumno, Long idHabilidadTecnica);
}
