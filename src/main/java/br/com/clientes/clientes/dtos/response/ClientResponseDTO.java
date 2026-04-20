package br.com.clientes.clientes.dtos.response;

import java.util.UUID;

public record ClientResponseDTO(
        UUID idClient,
        String name,
        String cpf,
        String phone
) {
}
