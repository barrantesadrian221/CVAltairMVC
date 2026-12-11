package edu.CVModeloVC.service;

import edu.CVModeloVC.entity.Certificacion;

import java.util.List;
import java.util.Optional;

/** Operaciones CRUD de las certificaciones de un alumno. */
public interface CertificacionService {
    /**
     * Lista las certificaciones asociadas al alumno.
     *
     * @param idAlumno propietario de los registros
     * @return certificaciones encontradas; lista vacía si no tiene
     */
    List<Certificacion> listarPorAlumno(Long idAlumno);

    /**
     * Busca una certificación por su identificador.
     *
     * @param idCertificacion identificador del registro
     * @return la certificación si existe
     */
    Optional<Certificacion> buscarPorId(Long idCertificacion);

    /**
     * Crea una certificación y la asocia al alumno indicado.
     *
     * @param idAlumno propietario
     * @param certificacion datos que se van a guardar
     * @return certificación persistida
     */
    Certificacion crear(Long idAlumno, Certificacion certificacion);

    /**
     * Actualiza una certificación solo si pertenece al alumno indicado.
     *
     * @param idAlumno propietario autorizado
     * @param idCertificacion registro que se actualizará
     * @param datosActualizados nuevos datos
     * @return certificación actualizada
     */
    Certificacion actualizar(Long idAlumno, Long idCertificacion, Certificacion datosActualizados);

    /**
     * Elimina una certificación perteneciente al alumno indicado.
     *
     * @param idAlumno propietario autorizado
     * @param idCertificacion registro que se eliminará
     */
    void eliminar(Long idAlumno, Long idCertificacion);
}
