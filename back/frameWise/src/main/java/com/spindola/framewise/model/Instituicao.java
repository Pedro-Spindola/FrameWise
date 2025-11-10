package com.spindola.framewise.model;

import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Instituicao {
    private String nome;
    private String telefone;
    private String email;
    private String documento;
}
