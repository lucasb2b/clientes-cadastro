package br.com.clientes.clientes.dtos.request;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.br.CPF;

public record ClientRequestDTO(
        @NotBlank(message = "O campo nome não pode estar em branco.")
        String name,
        @CPF(message = "O CPF deve ser válido.")
        String cpf,
        @NotBlank(message = "O telefone deve estar preenchido.")
        String phone
) {
}
