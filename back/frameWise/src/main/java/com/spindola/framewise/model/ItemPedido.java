package com.spindola.framewise.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import com.spindola.framewise.model.enums.LadoPorta;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "TB_ITEM_PEDIDO")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ItemPedido {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private String descricao;
    private BigDecimal largura;
    private BigDecimal altura;
    private int furos;

    @Enumerated(EnumType.STRING)
    private LadoPorta lado;

    // --- Relacionamentos com os "Produtos" ---
    
    @ManyToOne
    @JoinColumn(name = "perfil_id")
    private ProdutoPerfil perfil;

    @ManyToOne
    @JoinColumn(name = "cor_id")
    private ProdutoCor cor;

    @ManyToOne
    @JoinColumn(name = "vidro_id")
    private ProdutoVidro vidro;

    @ManyToOne
    @JoinColumn(name = "puxador_id")
    private ProdutoPuxador puxador;

    // --- Relacionamento de volta para o "Pai" ---
    
    @ManyToOne(fetch = FetchType.LAZY) // Um Item pertence a um Pedido
    @JoinColumn(name = "pedido_id")
    private Pedido pedido;

    @ManyToMany
    @JoinTable(
        name = "TB_ITEM_SERVICOS", // Nome da tabela de ligação
        joinColumns = @JoinColumn(name = "item_id"),
        inverseJoinColumns = @JoinColumn(name = "servico_id")
    )
    private List<ServicoAdicional> servicosAdicionais = new ArrayList<>();
}
