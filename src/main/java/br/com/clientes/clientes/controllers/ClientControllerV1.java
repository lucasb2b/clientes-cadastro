package br.com.clientes.clientes.controllers;

import br.com.clientes.clientes.dtos.request.ClientRequestDTO;
import br.com.clientes.clientes.dtos.response.ClientResponseDTO;
import br.com.clientes.clientes.services.ClientService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("v1/clientes")
public class ClientControllerV1 {

    @Autowired
    private ClientService clientService;

    @PostMapping
    public ResponseEntity<ClientResponseDTO> save(@Valid @RequestBody ClientRequestDTO clientRequestDTO){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(clientService.save(clientRequestDTO));

    }

    @PutMapping("/{idClient}")
    public ResponseEntity<ClientResponseDTO> update(@PathVariable String idClient, @Valid @RequestBody ClientRequestDTO clientRequestDTO){
        return ResponseEntity.ok(clientService.update(idClient, clientRequestDTO));
    }

    @GetMapping
    public ResponseEntity<List<ClientResponseDTO>> findAll() {
        return ResponseEntity.ok(clientService.findAll());
    }

    @DeleteMapping("/{idClient}")
    public ResponseEntity<Void> delete(@PathVariable String idClient){
        clientService.delete(UUID.fromString(idClient));
        return ResponseEntity.noContent().build();
    }

}
