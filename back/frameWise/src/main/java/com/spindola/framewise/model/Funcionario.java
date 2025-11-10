package com.spindola.framewise.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "TB_FUNCIONARIO")
@Data // Adiciona Getters, Setters, toString, equals, hashCode
@NoArgsConstructor // Adiciona construtor padrão
@AllArgsConstructor // Adiciona construtor com todos os argumentos
public class Funcionario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nome;
    private String telefone;
    private String email;
    private String documento;
    private String senha;
}