package org.example.resources;

import org.example.dto.FornecedorDto;
import org.example.service.FornecedorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import javax.validation.Valid;
import java.net.URI;
import java.util.List;

@CrossOrigin(origins = "*", allowedHeaders = "*")
@RestController
@RequestMapping(value = "/fornecedores")
public class FornecedorResource {

    @Autowired
    private FornecedorService service;

    // Listar todos
    @GetMapping
    public ResponseEntity<List<FornecedorDto>> getAll() {
        List<FornecedorDto> listDto = service.listarTodos();
        return ResponseEntity.ok().body(listDto);
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<FornecedorDto> findById(@PathVariable Long id) {
        FornecedorDto dto = service.buscarPorId(id);
        return ResponseEntity.ok().body(dto);
    }

    // Criar novo fornecedor
    @PostMapping
    public ResponseEntity<FornecedorDto> insert(@Valid @RequestBody FornecedorDto objDto) {
        FornecedorDto fornecedorSalvo = service.salvar(objDto);
        URI uri = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(fornecedorSalvo.getForId())
                .toUri();
        return ResponseEntity.created(uri).body(fornecedorSalvo);
    }

    // Atualizar fornecedor
    @PutMapping("/{id}")
    public ResponseEntity<FornecedorDto> update(@PathVariable Long id, @Valid @RequestBody FornecedorDto objDto) {
        objDto.setForId(id); // garante que estamos atualizando o certo
        FornecedorDto fornecedorAtualizado = service.salvar(objDto);
        return ResponseEntity.ok().body(fornecedorAtualizado);
    }

    // Deletar fornecedor
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFornecedor(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
