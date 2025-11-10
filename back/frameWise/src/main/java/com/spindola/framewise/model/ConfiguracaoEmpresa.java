package com.spindola.framewise.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name = "TB_CONFIGURACAO_EMPRESA")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ConfiguracaoEmpresa {

    @Id
    private Long id;

    @Column(name = "margem_lucro_percentual")
    private BigDecimal margemLucroPercentual; // Ex: 20.0 (para 20%)

    @Column(name = "imposto_percentual")
    private BigDecimal impostoPercentual; // Ex: 5.0 (para 5%)

    @Column(name = "comissao_vendedor_percentual")
    private BigDecimal comissaoVendedorPercentual; // Ex: 3.0 (para 3%)

    @Embedded // Os campos (nome, email, etc.) serão colunas na TB_CONFIGURACAO
    private Instituicao dadosDaEmpresa;
}
