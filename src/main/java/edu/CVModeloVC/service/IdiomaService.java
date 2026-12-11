package edu.CVModeloVC.service;

import edu.CVModeloVC.entity.Idioma;

import java.util.List;
import java.util.Optional;

/** Operaciones CRUD de los idiomas de un alumno. */
public interface IdiomaService {
    /**
     * Lista los idiomas asociados al alumno.
     *
     * @param idAlumno propietario de los registros
     * @return idiomas encontrados; lista vacía si no tiene
     */
    List<Idioma> listarPorAlumno(Long idAlumno);

    /**
     * Busca un idioma por su identificador.
     *
     * @param idIdioma identificador del registro
     * @return el idioma si existe
     */
    Optional<Idioma> buscarPorId(Long idIdioma);

    /**
     * Crea un idioma y lo asocia al alumno indicado.
     *
     * @param idAlumno propietario
     * @param idioma datos que se van a guardar
     * @return idioma persistido
     */
    Idioma crear(Long idAlumno, Idioma idioma);

    /**
     * Actualiza un idioma solo si pertenece al alumno indicado.
     *
     * @param idAlumno propietario autorizado
     * @param idIdioma registro que se actualizará
     * @param datosActualizados nuevos datos
     * @return idioma actualizado
     */
    Idioma actualizar(Long idAlumno, Long idIdioma, Idioma datosActualizados);

    /**
     * Elimina un idioma perteneciente al alumno indicado.
     *
     * @param idAlumno propietario autorizado
     * @param idIdioma registro que se eliminará
     */
    void eliminar(Long idAlumno, Long idIdioma);
}
