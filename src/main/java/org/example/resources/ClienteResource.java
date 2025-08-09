package org.example.resources;

import org.example.dto.ClienteDto;
import org.example.entities.Cliente;
import org.example.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import javax.validation.Valid;
import java.net.URI;
import java.util.List;
import java.util.stream.Collectors;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping(value = "/clientes")
public class ClienteResource {

    @Autowired
    private ClienteService service;

    // Método para retornar todos os clientes
    @GetMapping
    public ResponseEntity<List<ClienteDto>> getAll() {
        List<Cliente> list = service.findAll();
        // Convertendo para DTO
        List<ClienteDto> listDto = list.stream()
                .map(service::toNewDto)  // Usando o método toNewDto para converter
                .collect(Collectors.toList());
        return ResponseEntity.ok().body(listDto);
    }

    // Método para buscar um cliente por ID
    @GetMapping("/{id}")
    public ResponseEntity<ClienteDto> findById(@PathVariable Long id) {
        Cliente obj = service.findById(id);
        ClienteDto dto = service.toNewDto(obj); // Converte o cliente para o DTO
        return ResponseEntity.ok().body(dto);
    }

    // Método para inserir um novo cliente
    @PostMapping
    public ResponseEntity<Void> insert(@Valid @RequestBody ClienteDto objDto) {
        Cliente obj = service.fromDTO(objDto);  // Convertendo o DTO para a entidade Cliente
        obj = service.insert(obj);  // Inserindo o cliente no banco
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest().path("/{id}")
                .buildAndExpand(obj.getCliId()).toUri();  // Criando o URI para a nova entidade
        return ResponseEntity.created(uri).build();  // Retorna um código HTTP 201 com o URI do recurso criado
    }

    // Método para atualizar um cliente existente
    @PutMapping(value = "/{id}")
    public ResponseEntity<Void> update(@Valid @RequestBody ClienteDto objDto, @PathVariable Long id) {
        service.update(id, objDto);  // Atualiza os dados do cliente
        return ResponseEntity.noContent().build();  // Retorna código HTTP 204, indicando sucesso sem conteúdo
    }

    // Método para deletar um cliente
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCliente(@PathVariable Long id) {
        service.deleteCliente(id);  // Deleta o cliente baseado no ID
        return ResponseEntity.noContent().build();  // Retorna código HTTP 204, indicando sucesso sem conteúdo
    }
}
