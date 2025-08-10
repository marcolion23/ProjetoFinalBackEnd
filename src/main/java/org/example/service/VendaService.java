package org.example.service;

import org.example.dto.VendaDto;
import org.example.entities.Cliente;
import org.example.entities.Produto;
import org.example.entities.Venda;
import org.example.repositories.ClienteRepository;
import org.example.repositories.ProdutoRepository;
import org.example.repositories.VendaRepository;
import org.example.service.exeption.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class VendaService {

    @Autowired
    private VendaRepository vendaRepository;

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @Autowired
    private ProdutoService produtoService;

    /**
     * Lista todas as vendas em DTO.
     */
    public List<VendaDto> getAll() {
        return vendaRepository.findAll()
                .stream()
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    /**
     * Busca uma venda pelo ID e retorna em DTO.
     */
    public VendaDto findDTOById(Long id) {
        Venda venda = vendaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(id));
        return toDTO(venda);
    }

    /**
     * Insere uma nova venda.
     */
    public Venda insert(VendaDto dto) {
        // Valida cliente
        Cliente cliente = clienteRepository.findById(dto.getClienteId())
                .orElseThrow(() -> new ResourceNotFoundException(dto.getClienteId()));

        // Valida produto
        Produto produto = produtoRepository.findById(dto.getProdutoId())
                .orElseThrow(() -> new ResourceNotFoundException(dto.getProdutoId()));

        // Reduz estoque do produto
        produtoService.reduzirEstoque(produto.getProId(), dto.getQuantidade());

        // Calcula valor total
        BigDecimal valorTotal = produto.getProPrecoVenda()
                .multiply(BigDecimal.valueOf(dto.getQuantidade()));

        // Monta entidade Venda
        Venda venda = new Venda();
        venda.setClienteId(cliente.getCliId());
        venda.setClienteNome(cliente.getCliNome());
        venda.setProdutoId(produto.getProId());
        venda.setProdutoNome(produto.getProNome());
        venda.setQuantidade(dto.getQuantidade());
        venda.setValorTotal(valorTotal);
        venda.setDataVenda(LocalDateTime.now());
        venda.setTipoPagamento(dto.getTipoPagamento());

        return vendaRepository.save(venda);
    }

    /**
     * Converte Venda -> VendaDto.
     */
    public VendaDto toDTO(Venda venda) {
        VendaDto dto = new VendaDto();
        dto.setId(venda.getId());
        dto.setClienteId(venda.getClienteId());
        dto.setClienteNome(venda.getClienteNome());
        dto.setProdutoId(venda.getProdutoId());
        dto.setProdutoNome(venda.getProdutoNome());
        dto.setQuantidade(venda.getQuantidade());
        dto.setValorTotal(venda.getValorTotal());
        dto.setDataVenda(venda.getDataVenda());
        dto.setTipoPagamento(venda.getTipoPagamento());
        return dto;
    }

    /**
     * Converte VendaDto -> Venda.
     * (Usado se precisar manipular entidade antes de salvar)
     */
    public Venda fromDTO(VendaDto dto) {
        Venda venda = new Venda();
        venda.setId(dto.getId());
        venda.setClienteId(dto.getClienteId());
        venda.setClienteNome(dto.getClienteNome());
        venda.setProdutoId(dto.getProdutoId());
        venda.setProdutoNome(dto.getProdutoNome());
        venda.setQuantidade(dto.getQuantidade());
        venda.setValorTotal(dto.getValorTotal());
        venda.setDataVenda(dto.getDataVenda());
        venda.setTipoPagamento(dto.getTipoPagamento());
        return venda;
    }
}
