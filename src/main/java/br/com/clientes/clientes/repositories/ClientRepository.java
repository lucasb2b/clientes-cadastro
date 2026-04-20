package br.com.clientes.clientes.repositories;

import br.com.clientes.clientes.entities.Client;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface ClientRepository extends JpaRepository<Client, UUID> {
}
