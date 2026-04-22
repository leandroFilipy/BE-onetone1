package com.onetomany.atv1.service;

import org.springframework.stereotype.Service;

import com.onetomany.atv1.dto.PessoaRequest;
import com.onetomany.atv1.dto.PessoaResponse;
import com.onetomany.atv1.mapper.PessoaMapper;
import com.onetomany.atv1.model.Pessoa;
import com.onetomany.atv1.repository.PessoaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class PessoaService {
    
    private final PessoaMapper pessoaMapper;
    private final PessoaRepository pessoaRepository;

    
    public PessoaResponse create(PessoaRequest pessoaRequest){
        Pessoa pessoa = pessoaMapper.toEntity(pessoaRequest);
        Pessoa pessoa2 = pessoaRepository.save(pessoa);
        PessoaResponse pessoaResponse = pessoaMapper.toResponse(pessoa2);

        return pessoaResponse;
    }

    public PessoaResponse findById(long id){
        Pessoa pessoa = pessoaRepository.findById(id).orElseThrow(() -> new RuntimeException("error"));
        PessoaResponse pessoaResponse = pessoaMapper.toResponse(pessoa);
        
        return pessoaResponse;
    }
}
