package com.spindola.framewise.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import com.spindola.framewise.model.enums.StatusPedido;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "TB_PEDIDO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pedido {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private BigDecimal valor;
    private LocalDate data;

    @Enumerated(EnumType.STRING)
    private StatusPedido status;

    // --- Entidade Embutida ---
    @Embedded // Os campos de Instituicao virarão colunas em TB_PEDIDO
    private Instituicao instituicao;

    // --- Relacionamentos com outras Entidades ---
    
    @ManyToOne
    @JoinColumn(name = "cliente_id")
    private Cliente cliente;

    @ManyToOne
    @JoinColumn(name = "funcionario_id")
    private Funcionario funcionario;

    // --- Relacionamento com os "Filhos" ---
    
    @OneToMany(
        mappedBy = "pedido", // "pedido" é o nome do campo em Item.java
        cascade = CascadeType.ALL, // Salvar/Deletar Itens junto com o Pedido
        orphanRemoval = true // Remove itens que não estão mais na lista
    )
    private List<ItemPedido> itens = new ArrayList<>();
}
