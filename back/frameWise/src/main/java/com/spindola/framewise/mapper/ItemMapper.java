package com.spindola.framewise.mapper;

import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.spindola.framewise.dto.ItemResponseDTO;
import com.spindola.framewise.model.ItemPedido;

@Component
public class ItemMapper {
    @Autowired private ProdutoPerfilMapper perfilMapper;
    @Autowired private ProdutoCorMapper corMapper;
    @Autowired private ProdutoVidroMapper vidroMapper;
    @Autowired private ProdutoPuxadorMapper puxadorMapper;
    @Autowired private ServicoAdicionalMapper servicoMapper;

    public ItemResponseDTO toResponseDTO(ItemPedido entity) {
        if (entity == null) return null;
        return new ItemResponseDTO(
            entity.getId(),
            entity.getDescricao(),
            entity.getLargura(),
            entity.getAltura(),
            entity.getFuros(),
            entity.getLado() != null ? entity.getLado().name() : null,
            entity.getPerfil() != null ? perfilMapper.toResponseDTO(entity.getPerfil()) : null,
            entity.getCor() != null ? corMapper.toResponseDTO(entity.getCor()) : null,
            entity.getVidro() != null ? vidroMapper.toResponseDTO(entity.getVidro()) : null,
            entity.getPuxador() != null ? puxadorMapper.toResponseDTO(entity.getPuxador()) : null,
            entity.getServicosAdicionais().stream()
                  .map(servicoMapper::toResponseDTO)
                  .collect(Collectors.toList())
        );
    }
}
