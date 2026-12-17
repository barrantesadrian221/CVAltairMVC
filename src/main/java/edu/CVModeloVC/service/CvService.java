package edu.CVModeloVC.service;

import edu.CVModeloVC.datos.cv.CVDatos;

import java.util.Optional;

/** Operaciones de consulta y creación del CV de un alumno. */
public interface CvService {
    /**
     * Obtiene los datos del CV asociado a un alumno, si ya existe.
     *
     * @param idAlumno identificador del propietario
     * @return datos del CV o vacío si todavía no se ha creado
     */
    Optional<CVDatos> obtenerPorAlumno(Long idAlumno);

    /**
     * Recupera el CV del alumno o crea uno vacío si aún no tiene.
     *
     * @param idAlumno identificador del alumno existente
     * @return datos del CV recuperado o recién creado
     */
    CVDatos obtenerOCrear(Long idAlumno);

    /**
     * Añade una habilidad técnica al CV del alumno.
     *
     * @param idAlumno identificador del propietario
     * @param nombre nombre de la habilidad
     * @param descripcion detalle opcional de la habilidad
     * @param destacada indica si la habilidad debe resaltarse en el CV
     */
    void agregarHabilidad(Long idAlumno, String nombre, String descripcion, boolean destacada);
    void agregarExperiencia(Long idAlumno, String puesto, String empresa, String periodo, String descripcion);
}
