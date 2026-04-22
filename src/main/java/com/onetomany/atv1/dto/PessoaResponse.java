package com.onetomany.atv1.dto;

import com.onetomany.atv1.model.Documento;

public record PessoaResponse(
    long id,
    String nome,
    Documento documento
) {
}
