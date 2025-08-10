package org.example.service;

import org.example.dto.ClienteDto;
import org.example.entities.Cliente;
import org.example.entities.Contato;
import org.example.entities.Endereco;
import org.example.repositories.ClienteRepository;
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
public class ClienteService {

    @Autowired
    private ClienteRepository repository;

    @Autowired
    private EnderecoRepository enderecoRepository;

    public List<Cliente> findAll() {
        return repository.findAll();
    }

    public Cliente findById(Long id) {
        Optional<Cliente> obj = repository.findById(id);
        return obj.orElseThrow(() -> new ResourceNotFoundException(id));
    }

    public Cliente insert(Cliente obj) {
        try {
            obj.setCliId(null);
            obj = repository.save(obj);
            enderecoRepository.saveAll(obj.getEnderecos());
            return obj;
        } catch (DataIntegrityViolationException e) {
            throw new ValueBigForAtributeException(e.getMessage());
        }
    }

    public Cliente update(Long id, ClienteDto objDto) {
        try {
            Cliente entity = findById(id);

            // Validação simples para cidade "Outra Cidade"
            if ("Outra Cidade".equalsIgnoreCase(objDto.getCliCidade()) &&
                    (objDto.getCliCidade() == null || objDto.getCliCidade().trim().isEmpty())) {
                throw new IllegalArgumentException("Nome da outra cidade deve ser informado.");
            }

            // Atualiza os dados do cliente
            entity.setCliNome(objDto.getCliNome());
            entity.setCliCpf(objDto.getCliCpf());
            entity.setCliDataNascimento(objDto.getCliDataNascimento());

            // Atualiza o endereço do cliente (assumindo que há apenas um)
            if (entity.getEnderecos().isEmpty()) {
                throw new RuntimeException("Cliente não possui endereço cadastrado.");
            }

            Endereco endereco = entity.getEnderecos().get(0);
            endereco.setEndRua(objDto.getCliRua());
            endereco.setEndNumero(objDto.getCliNumero());
            endereco.setEndBairro(objDto.getCliBairro());
            endereco.setEndCidade(objDto.getCliCidade());
            endereco.setEndCep(objDto.getCliCep());
            endereco.setEndEstado(objDto.getCliEstado());

            // Atualiza o contato (assumindo que há apenas um)
            if (entity.getContatos().isEmpty()) {
                throw new RuntimeException("Cliente não possui contato cadastrado.");
            }

            Contato contato = entity.getContatos().get(0);
            contato.setConCelular(objDto.getCliTelefone());
            contato.setConEmail(objDto.getCliEmail());

            // Salva as alterações
            repository.save(entity);
            return entity;
        } catch (DataIntegrityViolationException e) {
            throw new ValueBigForAtributeException(e.getMessage());
        }
    }

    public void deleteCliente(Long id) {
        try {
            repository.deleteById(id);
        } catch (EmptyResultDataAccessException e) {
            throw new ResourceNotFoundException(id);
        }
    }

    public Cliente fromDTO(ClienteDto objDto) {
        Cliente cliente = new Cliente(
                null,
                objDto.getCliNome(),
                objDto.getCliCpf(),
                objDto.getCliDataNascimento()
        );

        Endereco endereco = new Endereco(
                null,
                objDto.getCliRua(),
                objDto.getCliNumero(),
                objDto.getCliBairro(),
                objDto.getCliCidade(),
                objDto.getCliCep(),
                cliente,
                objDto.getCliEstado()
        );

        Contato contato = new Contato(
                null,
                cliente,
                objDto.getCliTelefone(),
                objDto.getCliEmail()
        );

        cliente.getEnderecos().add(endereco);
        cliente.getContatos().add(contato);

        return cliente;
    }

    public ClienteDto toNewDto(Cliente obj) {
        ClienteDto dto = new ClienteDto();

        // Atributos comuns
        dto.setCliId(obj.getCliId());
        dto.setCliNome(obj.getCliNome());
        dto.setCliCpf(obj.getCliCpf());
        dto.setCliDataNascimento(obj.getCliDataNascimento());

        // Atributos de endereço (assumindo que há pelo menos um)
        if (!obj.getEnderecos().isEmpty()) {
            Endereco endereco = obj.getEnderecos().get(0);
            dto.setCliRua(endereco.getEndRua());
            dto.setCliNumero(endereco.getEndNumero());
            dto.setCliBairro(endereco.getEndBairro());
            dto.setCliCidade(endereco.getEndCidade());
            dto.setCliCep(endereco.getEndCep());
            dto.setCliEstado(endereco.getEndEstado());
        }

        // Atributos de contato (assumindo que há pelo menos um)
        if (!obj.getContatos().isEmpty()) {
            Contato contato = obj.getContatos().get(0);
            dto.setCliTelefone(contato.getConCelular());
            dto.setCliEmail(contato.getConEmail());
        }
        return dto;
    }
}
