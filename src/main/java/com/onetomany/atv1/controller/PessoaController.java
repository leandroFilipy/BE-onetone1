package com.onetomany.atv1.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.onetomany.atv1.dto.PessoaRequest;
import com.onetomany.atv1.dto.PessoaResponse;
import com.onetomany.atv1.service.PessoaService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("/pessoas")
public class PessoaController {
    
    private final PessoaService pessoaService;

    @PostMapping
    public ResponseEntity<PessoaResponse> create(@RequestBody PessoaRequest pessoaRequest){
        return ResponseEntity.status(201).body(pessoaService.create(pessoaRequest));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PessoaResponse> findById(@PathVariable long id){
        return ResponseEntity.status(200).body(pessoaService.findById(id));
    }

}
