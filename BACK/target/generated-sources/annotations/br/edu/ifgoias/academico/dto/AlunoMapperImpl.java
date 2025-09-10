package br.edu.ifgoias.academico.dto;

import br.edu.ifgoias.academico.entities.Aluno;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-10T15:38:41-0300",
    comments = "version: 1.5.5.Final, compiler: Eclipse JDT (IDE) 3.43.0.v20250819-1513, environment: Java 21.0.8 (Eclipse Adoptium)"
)
@Component
public class AlunoMapperImpl implements AlunoMapper {

    @Override
    public AlunoDTO toDTO(Aluno aluno) {
        if ( aluno == null ) {
            return null;
        }

        AlunoDTO alunoDTO = new AlunoDTO();

        alunoDTO.setDt_nasc( aluno.getDt_nasc() );
        alunoDTO.setIdaluno( aluno.getIdaluno() );
        alunoDTO.setNome( aluno.getNome() );
        alunoDTO.setSexo( aluno.getSexo() );

        return alunoDTO;
    }

    @Override
    public Aluno toEntity(AlunoDTO alunoDTO) {
        if ( alunoDTO == null ) {
            return null;
        }

        Aluno aluno = new Aluno();

        aluno.setDt_nasc( alunoDTO.getDt_nasc() );
        aluno.setIdaluno( alunoDTO.getIdaluno() );
        aluno.setNome( alunoDTO.getNome() );
        aluno.setSexo( alunoDTO.getSexo() );

        return aluno;
    }
}
