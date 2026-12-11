package edu.CVModeloVC.service;

import edu.CVModeloVC.entity.Formacion;

import java.util.List;
import java.util.Optional;

/** Operaciones CRUD de las formaciones de un alumno. */
public interface FormacionService {
    /**
     * Lista la formación académica del alumno.
     *
     * @param idAlumno propietario de los registros
     * @return formaciones encontradas; lista vacía si no tiene
     */
    List<Formacion> listarPorAlumno(Long idAlumno);

    /**
     * Busca una formación por su identificador.
     *
     * @param idFormacion identificador del registro
     * @return la formación si existe
     */
    Optional<Formacion> buscarPorId(Long idFormacion);

    /**
     * Crea una formación y la asocia al alumno indicado.
     *
     * @param idAlumno propietario
     * @param formacion datos que se van a guardar
     * @return formación persistida
     */
    Formacion crear(Long idAlumno, Formacion formacion);

    /**
     * Actualiza una formación solo si pertenece al alumno indicado.
     *
     * @param idAlumno propietario autorizado
     * @param idFormacion registro que se actualizará
     * @param datosActualizados nuevos datos
     * @return formación actualizada
     */
    Formacion actualizar(Long idAlumno, Long idFormacion, Formacion datosActualizados);

    /**
     * Elimina una formación perteneciente al alumno indicado.
     *
     * @param idAlumno propietario autorizado
     * @param idFormacion registro que se eliminará
     */
    void eliminar(Long idAlumno, Long idFormacion);
}
