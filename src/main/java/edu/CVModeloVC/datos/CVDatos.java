package edu.CVModeloVC.datos;

import java.util.List;

/** Datos completos preparados para mostrar el CV de un alumno. */
public record CVDatos(
        Long idCV,
        AlumnoDatos alumno,
        List<ExperienciaDatos> experiencias,
        List<FormacionDatos> formaciones,
        List<HabilidadTecnicaDatos> habilidades,
        List<IdiomaDatos> idiomas,
        List<CertificacionDatos> certificaciones
) {
}
