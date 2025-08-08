package org.example.service;

import org.example.dto.FornecedorDto;
import org.example.entities.Fornecedor;
import org.example.entities.Contato;
import org.example.entities.Endereco;
import org.example.repositories.FornecedorRepository;
import org.example.repositories.EnderecoRepository;
import org.example.service.exeption.ResourceNotFoundException;
import org.example.services.exeptions.ValueBigForAtributeException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class FornecedorService {

    @Autowired
    private FornecedorRepository repository;

    @Autowired
    private EnderecoRepository enderecoRepository;

    public List<Fornecedor> findAll() {
        return repository.findAll();
    }

    public Fornecedor findById(Long id) {
        Optional<Fornecedor> obj = repository.findById(id);
        return obj.orElseThrow(() -> new ResourceNotFoundException(id));
    }

    public Fornecedor insert(Fornecedor obj) {
        try {
            obj.setForId(null);
            obj = repository.save(obj);
            enderecoRepository.saveAll(obj.getEnderecos());
            return obj;
        } catch (DataIntegrityViolationException e) {
            throw new ValueBigForAtributeException(e.getMessage());
        }
    }

    public Fornecedor update(Long id, FornecedorDto objDto) {
        try {
            Fornecedor entity = findById(id);

            // Atualiza os dados do fornecedor
            entity.setNome(objDto.getForNome());
            entity.setForCnpj(objDto.getForCnpj());

            // Atualiza os dados do endereço (assumindo apenas um)
            Endereco endereco = entity.getEnderecos().get(0);
            endereco.setEndRua(objDto.getForRua());
            endereco.setEndNumero(objDto.getForNumero());
            endereco.setEndBairro(objDto.getForBairro());
            endereco.setEndCidade(objDto.getForCidade());
            endereco.setEndCep(objDto.getForCep());
            endereco.setEndEstado(objDto.getForEstado());

            // Atualiza os dados do contato (assumindo apenas um)
            Contato contato = entity.getContatos().get(0);
            contato.setConCelular(objDto.getForCelular());
            contato.setConEmail(objDto.getForEmail());

            repository.save(entity);
            return entity;
        } catch (DataIntegrityViolationException e) {
            throw new ValueBigForAtributeException(e.getMessage());
        }
    }

    public void deleteFornecedor(Long id) {
        try {
            repository.deleteById(id);
        } catch (EmptyResultDataAccessException e) {
            throw new ResourceNotFoundException(id);
        }
    }

    public Fornecedor fromDTO(FornecedorDto objDto) {
        Fornecedor fornec = new Fornecedor(
                null,
                objDto.getForNome(),
                objDto.getForCnpj()
        );

        Endereco ender = new Endereco(
                null,
                fornec,
                objDto.getForRua(),
                objDto.getForNumero(),
                objDto.getForBairro(),
                objDto.getForCidade(),
                objDto.getForCep(),
                objDto.getForEstado()
        );

        Contato contato = new Contato(
                null,
                objDto.getForCelular(),
                fornec,
                objDto.getForEmail()
        );

        fornec.getEnderecos().add(ender);
        fornec.getContatos().add(contato);

        return fornec;
    }

    public FornecedorDto toNewDto(Fornecedor obj) {
        FornecedorDto dto = new FornecedorDto();
        dto.setForId(obj.getForId());
        dto.setForNome(obj.getNome());
        dto.setForCnpj(obj.getForCnpj());

        Endereco endereco = obj.getEnderecos().get(0);
        dto.setForRua(endereco.getEndRua());
        dto.setForNumero(endereco.getEndNumero());
        dto.setForBairro(endereco.getEndBairro());
        dto.setForCidade(endereco.getEndCidade());
        dto.setForCep(endereco.getEndCep());
        dto.setForEstado(endereco.getEndEstado());

        Contato contato = obj.getContatos().get(0);
        dto.setForCelular(contato.getConCelular());
        dto.setForEmail(contato.getConEmail());

        return dto;
    }
}