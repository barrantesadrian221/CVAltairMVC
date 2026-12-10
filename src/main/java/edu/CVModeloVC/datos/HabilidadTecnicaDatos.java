package edu.CVModeloVC.datos;

/** Datos de una habilidad técnica preparados para mostrarse en el CV. */
public record HabilidadTecnicaDatos(
        Long idHabilidadTecnica,
        String nombre,
        String descripcion,
        boolean destacada,
        int posicion
) {
}
