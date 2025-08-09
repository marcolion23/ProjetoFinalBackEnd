package org.example.service;

import org.example.dto.FornecedorDto;
import org.example.entities.Fornecedor;
import org.example.repositories.FornecedorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.persistence.EntityNotFoundException;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class FornecedorService {

    @Autowired
    private FornecedorRepository fornecedorRepository;

    // CREATE ou UPDATE
    public FornecedorDto salvar(FornecedorDto dto) {
        Fornecedor fornecedor = toEntity(dto);
        fornecedor = fornecedorRepository.save(fornecedor);
        return toDto(fornecedor);
    }

    // READ - listar todos
    public List<FornecedorDto> listarTodos() {
        return fornecedorRepository.findAll()
                .stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    // READ - buscar por ID
    public FornecedorDto buscarPorId(Long id) {
        Fornecedor fornecedor = fornecedorRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Fornecedor não encontrado com ID: " + id));
        return toDto(fornecedor);
    }

    // DELETE
    public void deletar(Long id) {
        if (!fornecedorRepository.existsById(id)) {
            throw new EntityNotFoundException("Fornecedor não encontrado com ID: " + id);
        }
        fornecedorRepository.deleteById(id);
    }

    // ============================
    // Conversões DTO ↔ Entity
    // ============================

    private FornecedorDto toDto(Fornecedor fornecedor) {
        FornecedorDto dto = new FornecedorDto();
        dto.setForId(fornecedor.getForId());
        dto.setNome(fornecedor.getNome());
        dto.setCnpj(fornecedor.getCnpj());
        dto.setTelefone(fornecedor.getTelefone());
        dto.setEmail(fornecedor.getEmail());
        dto.setRua(fornecedor.getRua());
        dto.setNumero(fornecedor.getNumero());
        dto.setBairro(fornecedor.getBairro());
        dto.setCidade(fornecedor.getCidade());
        dto.setEstado(fornecedor.getEstado());
        dto.setCep(fornecedor.getCep());
        dto.setContatoPrincipal(fornecedor.getContatoPrincipal());
        dto.setTelefoneContato(fornecedor.getTelefoneContato());
        dto.setObservacoes(fornecedor.getObservacoes());
        dto.setStatus(fornecedor.getStatus());
        dto.setForDescricao(fornecedor.getForDescricao());
        dto.setOutraCidade(fornecedor.getOutraCidade());
        dto.setComplemento(fornecedor.getComplemento());
        return dto;
    }

    private Fornecedor toEntity(FornecedorDto dto) {
        Fornecedor fornecedor = new Fornecedor();
        fornecedor.setForId(dto.getForId());
        fornecedor.setNome(dto.getNome());
        fornecedor.setCnpj(dto.getCnpj());
        fornecedor.setTelefone(dto.getTelefone());
        fornecedor.setEmail(dto.getEmail());
        fornecedor.setRua(dto.getRua());
        fornecedor.setNumero(dto.getNumero());
        fornecedor.setBairro(dto.getBairro());
        fornecedor.setCidade(dto.getCidade());
        fornecedor.setEstado(dto.getEstado());
        fornecedor.setCep(dto.getCep());
        fornecedor.setContatoPrincipal(dto.getContatoPrincipal());
        fornecedor.setTelefoneContato(dto.getTelefoneContato());
        fornecedor.setObservacoes(dto.getObservacoes());
        fornecedor.setStatus(dto.getStatus());
        fornecedor.setForDescricao(dto.getForDescricao());
        fornecedor.setOutraCidade(dto.getOutraCidade());
        fornecedor.setComplemento(dto.getComplemento());
        return fornecedor;
    }
}
