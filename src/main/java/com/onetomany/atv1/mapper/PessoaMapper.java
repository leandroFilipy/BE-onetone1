package com.onetomany.atv1.mapper;

import org.springframework.stereotype.Component;

import com.onetomany.atv1.dto.PessoaRequest;
import com.onetomany.atv1.dto.PessoaResponse;
import com.onetomany.atv1.model.Documento;
import com.onetomany.atv1.model.Pessoa;

@Component
public class PessoaMapper {
    
    public Pessoa toEntity (PessoaRequest pessoaRequest){
        Pessoa pessoa = new Pessoa();
        pessoa.setNome(pessoaRequest.nome());

        Documento documento = pessoaRequest.documento();
        if(documento != null){
            documento.setPessoa(pessoa);
            pessoa.setDocumento(documento);
        }
        return pessoa;
    }

    public PessoaResponse toResponse(Pessoa pessoa){
        return new PessoaResponse(
            pessoa.getId(),
            pessoa.getNome(),
            pessoa.getDocumento()
        );
    }
}
