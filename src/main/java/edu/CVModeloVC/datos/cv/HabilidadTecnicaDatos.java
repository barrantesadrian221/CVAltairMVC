package edu.CVModeloVC.datos.cv;

/** Datos de una habilidad técnica preparados para mostrarse en el CV. */
public record HabilidadTecnicaDatos(
        Long idHabilidadTecnica,
        String nombre,
        String descripcion,
        boolean destacada,
        int posicion
) {
}
