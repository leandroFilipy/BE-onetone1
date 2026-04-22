package com.onetomany.atv1.model;

import com.fasterxml.jackson.annotation.JsonIgnore;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


@Entity
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class Documento {
    
    @Id
    @GeneratedValue(strategy=GenerationType.AUTO)
    private long id;

    private String nome;
    private String cpf;

    @JsonIgnore
    @OneToOne(mappedBy="documento")
    private Pessoa pessoa;

    public Documento(String nome, String cpf) {
        this.nome = nome;
        this.cpf = cpf;
    }
    
}
