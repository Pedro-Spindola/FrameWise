package com.spindola.framewise.mapper;

import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.spindola.framewise.dto.PedidoResponseDTO;
import com.spindola.framewise.model.Pedido;

@Component
public class PedidoMapper {
    @Autowired private InstituicaoMapper instituicaoMapper;
    @Autowired private ClienteMapper clienteMapper;
    @Autowired private FuncionarioMapper funcionarioMapper;
    @Autowired private ItemMapper itemMapper;
    
    // Novamente, o toEntity é muito complexo e será feito no Service.

    public PedidoResponseDTO toResponseDTO(Pedido entity) {
        if (entity == null) return null;
        return new PedidoResponseDTO(
            entity.getId(),
            entity.getValor(),
            entity.getData(),
            entity.getStatus() != null ? entity.getStatus().name() : null,
            instituicaoMapper.toDTO(entity.getInstituicao()),
            clienteMapper.toResponseDTO(entity.getCliente()),
            funcionarioMapper.toResponseDTO(entity.getFuncionario()),
            entity.getItens().stream()
                  .map(itemMapper::toResponseDTO)
                  .collect(Collectors.toList())
        );
    }
}
