package com.spindola.framewise.service;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.CollectionUtils;

import com.spindola.framewise.dto.PedidoRequestDTO;
import com.spindola.framewise.dto.PedidoResponseDTO;
import com.spindola.framewise.mapper.InstituicaoMapper;
import com.spindola.framewise.mapper.PedidoMapper;
import com.spindola.framewise.model.Cliente;
import com.spindola.framewise.model.Funcionario;
import com.spindola.framewise.model.ItemPedido;
import com.spindola.framewise.model.Pedido;
import com.spindola.framewise.model.ProdutoCor;
import com.spindola.framewise.model.ProdutoPerfil;
import com.spindola.framewise.model.ProdutoPuxador;
import com.spindola.framewise.model.ProdutoVidro;
import com.spindola.framewise.model.ServicoAdicional;
import com.spindola.framewise.model.enums.LadoPorta;
import com.spindola.framewise.model.enums.StatusPedido;
import com.spindola.framewise.repository.ClienteRepository;
import com.spindola.framewise.repository.FuncionarioRepository;
import com.spindola.framewise.repository.PedidoRepository;
import com.spindola.framewise.repository.ProdutoCorRepository;
import com.spindola.framewise.repository.ProdutoPerfilRepository;
import com.spindola.framewise.repository.ProdutoPuxadorRepository;
import com.spindola.framewise.repository.ProdutoVidroRepository;
import com.spindola.framewise.repository.ServicoAdicionalRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class PedidoService {
    // --- Repositórios de Entidades Principais ---
    @Autowired private PedidoRepository pedidoRepository;
    @Autowired private ClienteRepository clienteRepository;
    @Autowired private FuncionarioRepository funcionarioRepository;

    // --- Repositórios de "Produtos" (para os Itens) ---
    @Autowired private ProdutoCorRepository corRepository;
    @Autowired private ProdutoPerfilRepository perfilRepository;
    @Autowired private ProdutoVidroRepository vidroRepository;
    @Autowired private ProdutoPuxadorRepository puxadorRepository;
    @Autowired private ServicoAdicionalRepository servicoAdicionalRepository;
    
    // --- Mappers ---
    @Autowired private PedidoMapper pedidoMapper;
    @Autowired private InstituicaoMapper instituicaoMapper;

    // CREATE
    @Transactional
    public PedidoResponseDTO create(PedidoRequestDTO dto) {
        // 1. Validação básica (checa se o pedido, cliente e itens não são nulos)
        if (dto == null || dto.clienteId() == null || CollectionUtils.isEmpty(dto.itens())) {
            throw new IllegalArgumentException("Dados do pedido, cliente e itens são obrigatórios.");
        }

        // 2. Buscar Entidades "Principais" (Cliente e Funcionário)
        Cliente cliente = clienteRepository.findById(dto.clienteId())
            .orElseThrow(() -> new EntityNotFoundException("Cliente não encontrado com ID: " + dto.clienteId()));
        
        // Permite funcionário nulo (opcional), mas se o ID for passado e não existir, dará erro.
        Funcionario funcionario = null;
        if (dto.funcionarioId() != null) {
            funcionario = funcionarioRepository.findById(dto.funcionarioId())
                .orElseThrow(() -> new EntityNotFoundException("Funcionário não encontrado com ID: " + dto.funcionarioId()));
        }

        // 3. Criar a Entidade "Pai" (Pedido)
        Pedido pedido = new Pedido();
        pedido.setValor(dto.valor());
        pedido.setData(dto.data());
        pedido.setStatus(StatusPedido.valueOf(dto.status())); // Converte String "ORCAMENTO" para Enum
        pedido.setInstituicao(instituicaoMapper.toEmbeddable(dto.instituicao()));
        pedido.setCliente(cliente);
        pedido.setFuncionario(funcionario);

        // 4. Mapear a lista de Itens DTOs para Entidades "Filhas"
        List<ItemPedido> itens = dto.itens().stream()
            .map(itemDto -> {
                
                // 4a. Buscar os "Produtos" de cada item
                ProdutoPerfil perfil = perfilRepository.findById(itemDto.perfilId())
                    .orElseThrow(() -> new EntityNotFoundException("Perfil não encontrado com ID: " + itemDto.perfilId()));
                ProdutoCor cor = corRepository.findById(itemDto.corId())
                    .orElseThrow(() -> new EntityNotFoundException("Cor não encontrada com ID: " + itemDto.corId()));
                ProdutoVidro vidro = vidroRepository.findById(itemDto.vidroId())
                    .orElseThrow(() -> new EntityNotFoundException("Vidro não encontrado com ID: " + itemDto.vidroId()));
                ProdutoPuxador puxador = puxadorRepository.findById(itemDto.puxadorId())
                    .orElseThrow(() -> new EntityNotFoundException("Puxador não encontrado com ID: " + itemDto.puxadorId()));

                // 4b. [A MUDANÇA] Buscar os "Serviços Adicionais" de cada item
                List<ServicoAdicional> servicos = new ArrayList<>();
                if (itemDto.servicoIds() != null && !itemDto.servicoIds().isEmpty()) {
                    servicos = itemDto.servicoIds().stream()
                        .map(servicoId -> servicoAdicionalRepository.findById(servicoId)
                            .orElseThrow(() -> new EntityNotFoundException("Serviço Adicional não encontrado com ID: " + servicoId)))
                        .collect(Collectors.toList());
                }

                // 4c. Criar a Entidade "Filha" (Item)
                ItemPedido item = new ItemPedido();
                item.setDescricao(itemDto.descricao());
                item.setLargura(itemDto.largura());
                item.setAltura(itemDto.altura());
                item.setFuros(itemDto.furos());
                item.setLado(LadoPorta.valueOf(itemDto.lado())); // Converte String para Enum
                
                // 4d. Linkar as entidades encontradas ao Item
                item.setPerfil(perfil);
                item.setCor(cor);
                item.setVidro(vidro);
                item.setPuxador(puxador);
                item.setServicosAdicionais(servicos); // [A MUDANÇA]
                
                // 4e. Linkar o Item de volta ao "Pai" (Pedido) - MUITO IMPORTANTE
                item.setPedido(pedido); 
                return item;
                
            }).collect(Collectors.toList());

        // 5. Adicionar a lista de Itens (filhos) ao Pedido (pai)
        pedido.setItens(itens);

        // 6. Salvar (O CascadeType.ALL salvará o Pedido e todos os seus Itens)
        Pedido savedPedido = pedidoRepository.save(pedido);

        // 7. Retornar o DTO de Resposta
        return pedidoMapper.toResponseDTO(savedPedido);
    }

    // READ (All)
    @Transactional(readOnly = true)
    public List<PedidoResponseDTO> getAll() {
        return pedidoRepository.findAll()
            .stream()
            .map(pedidoMapper::toResponseDTO)
            .collect(Collectors.toList());
    }

    // READ (By Id)
    @Transactional(readOnly = true)
    public PedidoResponseDTO getById(Long id) {
        Pedido pedido = pedidoRepository.findById(id)
            .orElseThrow(() -> new EntityNotFoundException("Pedido não encontrado com ID: " + id));
        return pedidoMapper.toResponseDTO(pedido);
    }

    // DELETE
    @Transactional
    public void delete(Long id) {
        if (!pedidoRepository.existsById(id)) {
            throw new EntityNotFoundException("Pedido não encontrado com ID: " + id);
        }
        // Graças ao Cascade, deletará o Pedido e seus Itens.
        pedidoRepository.deleteById(id);
    }
    
    // NOTA: O UPDATE de um Pedido com Itens é extremamente complexo 
    // (precisa ver quais itens são novos, quais foram editados e 
    // quais foram removidos) e foge do escopo de um CRUD simples.
    // O método CREATE acima é a base principal.
}
