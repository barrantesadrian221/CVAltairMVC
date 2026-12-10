package edu.CVModeloVC.datos.cv;

import java.util.List;

/** Datos completos preparados para mostrar el CV de un alumno. */
public record CVDatos(
        Long idCV,
        AlumnoCvDatos alumno,
        List<ExperienciaDatos> experiencias,
        List<FormacionDatos> formaciones,
        List<HabilidadTecnicaDatos> habilidades,
        List<IdiomaDatos> idiomas,
        List<CertificacionDatos> certificaciones
) {
}
