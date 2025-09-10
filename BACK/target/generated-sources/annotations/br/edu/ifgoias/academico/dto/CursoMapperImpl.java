package br.edu.ifgoias.academico.dto;

import br.edu.ifgoias.academico.entities.Curso;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-10T15:38:41-0300",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.43.0.v20250819-1513, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class CursoMapperImpl implements CursoMapper {

    @Override
    public CursoDTO toDTO(Curso curso) {
        if ( curso == null ) {
            return null;
        }

        CursoDTO cursoDTO = new CursoDTO();

        cursoDTO.setIdCurso( curso.getIdCurso() );
        cursoDTO.setNomeCurso( curso.getNomeCurso() );

        return cursoDTO;
    }

    @Override
    public Curso toEntity(CursoDTO cursoDTO) {
        if ( cursoDTO == null ) {
            return null;
        }

        Curso curso = new Curso();

        curso.setIdCurso( cursoDTO.getIdCurso() );
        curso.setNomeCurso( cursoDTO.getNomeCurso() );

        return curso;
    }
}
