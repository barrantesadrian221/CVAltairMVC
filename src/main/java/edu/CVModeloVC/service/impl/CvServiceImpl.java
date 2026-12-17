package edu.CVModeloVC.service.impl;

import edu.CVModeloVC.datos.cv.AlumnoCvDatos;
import edu.CVModeloVC.datos.cv.CVDatos;
import edu.CVModeloVC.datos.cv.CertificacionDatos;
import edu.CVModeloVC.datos.cv.ExperienciaDatos;
import edu.CVModeloVC.datos.cv.FormacionDatos;
import edu.CVModeloVC.datos.cv.HabilidadTecnicaDatos;
import edu.CVModeloVC.datos.cv.IdiomaDatos;
import edu.CVModeloVC.entity.*;
import edu.CVModeloVC.repository.AlumnoRepository;
import edu.CVModeloVC.repository.CvRepository;
import edu.CVModeloVC.repository.ExperienciaRepository;
import edu.CVModeloVC.repository.HabilidadTecnicaRepository;
import edu.CVModeloVC.service.CvService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class CvServiceImpl implements CvService {

    private final CvRepository cvRepository;
    private final AlumnoRepository alumnoRepository;
    private final HabilidadTecnicaRepository habilidadTecnicaRepository;
    private final ExperienciaRepository experienciaRepository;

    public CvServiceImpl(
            CvRepository cvRepository,
            AlumnoRepository alumnoRepository,
            HabilidadTecnicaRepository habilidadTecnicaRepository,
            ExperienciaRepository experienciaRepository
    ) {
        this.cvRepository = cvRepository;
        this.alumnoRepository = alumnoRepository;
        this.habilidadTecnicaRepository = habilidadTecnicaRepository;
        this.experienciaRepository = experienciaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<CVDatos> obtenerPorAlumno(Long idAlumno) {
        return cvRepository.findByAlumno_IdAlumno(idAlumno)
        .map(this::mapToCVDatos);
    }



    @Override
    @Transactional
    public CVDatos obtenerOCrear(Long idAlumno) {
        return mapToCVDatos(obtenerOCrearCvEntidad(idAlumno));
    }

    @Override
    @Transactional
    public void agregarHabilidad(Long idAlumno, String nombre, String descripcion, boolean destacada) {
        CV cv = obtenerOCrearCvEntidad(idAlumno);
        HabilidadTecnica habilidad = new HabilidadTecnica();
        habilidad.setNombre(nombre);
        habilidad.setDescripcion(descripcion);
        habilidad.setDestacada(destacada);
        habilidad.setAlumno(cv.getAlumno());

        HabilidadTecnica habilidadGuardada = habilidadTecnicaRepository.save(habilidad);

        CvHabilidad relacion = new CvHabilidad();
        relacion.setCv(cv);
        relacion.setHabilidad(habilidadGuardada);
        relacion.setPosicion(cv.getHabilidades().size());
        cv.getHabilidades().add(relacion);
        cvRepository.save(cv);
    }

    @Override
    @Transactional
    public void agregarExperiencia(Long idAlumno, String puesto, String empresa, String periodo, String descripcion) {
        CV cv = obtenerOCrearCvEntidad(idAlumno);
        Experiencia experiencia = new Experiencia();
        experiencia.setPuesto(puesto);
        experiencia.setEmpresa(empresa);
        experiencia.setPeriodo(periodo);
        experiencia.setDescripcion(descripcion);
        experiencia.setAlumno(cv.getAlumno());

        Experiencia experienciaGuardada = experienciaRepository.save(experiencia);

        CvExperiencia relacion = new CvExperiencia();
        relacion.setCv(cv);
        relacion.setExperiencia(experienciaGuardada);
        relacion.setPosicion(cv.getExperiencias().size());
          cv.getExperiencias().add(relacion);
        cvRepository.save(cv);
    }


    private CV obtenerOCrearCvEntidad(Long idAlumno) {
        Optional<CV> cvEncontrado = cvRepository.findByAlumno_IdAlumno(idAlumno);
        CV cv;

        if (cvEncontrado.isPresent()) {
            cv = cvEncontrado.get();
        } else {
            Alumno alumno = alumnoRepository.findById(idAlumno)
                    .orElseThrow(() -> new EntityNotFoundException(
                            "No existe el alumno con ID " + idAlumno
                    ));
            CV nuevoCv = new CV();
            nuevoCv.setAlumno(alumno);
            cv = cvRepository.save(nuevoCv);
        }

        return cv;
    }

//METODO AUXILIAR PARA MAPEAR CV A CVDATOS
    private CVDatos mapToCVDatos(CV cv) {
        return new CVDatos(
                cv.getIdCV(),
                new AlumnoCvDatos(
                        cv.getAlumno().getNombre(),
                        cv.getAlumno().getApellidos(),
                        cv.getAlumno().getEmail(),
                        cv.getAlumno().getTelefono()
                ),
                cv.getExperiencias().stream()
                        .map(relacion -> new ExperienciaDatos(
                                relacion.getExperiencia().getIdExperiencia(),
                                relacion.getExperiencia().getPuesto(),
                                relacion.getExperiencia().getEmpresa(),
                                relacion.getExperiencia().getPeriodo(),
                                relacion.getExperiencia().getDescripcion(),
                                relacion.getPosicion()
                        ))
                        .toList(),
                cv.getFormaciones().stream()
                        .map(relacion -> new FormacionDatos(
                                relacion.getFormacion().getIdFormacion(),
                                relacion.getFormacion().getTitulo(),
                                relacion.getFormacion().getCentro(),
                                relacion.getFormacion().getPeriodo(),
                                relacion.getFormacion().isEnCurso(),
                                relacion.getPosicion()
                        ))
                        .toList(),
                cv.getHabilidades().stream()
                        .map(relacion -> new HabilidadTecnicaDatos(
                                relacion.getHabilidad().getIdHabilidadTecnica(),
                                relacion.getHabilidad().getNombre(),
                                relacion.getHabilidad().getDescripcion(),
                                relacion.getHabilidad().isDestacada(),
                                relacion.getPosicion()
                        ))
                        .toList(),
                cv.getIdiomas().stream()
                        .map(relacion -> new IdiomaDatos(
                                relacion.getIdioma().getIdIdioma(),
                                relacion.getIdioma().getNombre(),
                                relacion.getIdioma().getNivel(),
                                relacion.getPosicion()
                        ))
                        .toList(),
                cv.getCertificaciones().stream()
                        .map(relacion -> new CertificacionDatos(
                                relacion.getCertificacion().getIdCertificacion(),
                                relacion.getCertificacion().getTitulo(),
                                relacion.getCertificacion().getEmision(),
                                relacion.getCertificacion().getFechaObtencion(),
                                relacion.getPosicion()
                        ))
                        .toList()
        );
    }
}
