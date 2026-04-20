package br.com.clientes.clientes.services;

import br.com.clientes.clientes.dtos.request.ClientRequestDTO;
import br.com.clientes.clientes.dtos.response.ClientResponseDTO;
import br.com.clientes.clientes.entities.Client;
import br.com.clientes.clientes.repositories.ClientRepository;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ClientService {

    @Autowired
    private ClientRepository clientRepository;

    public ClientResponseDTO save(final ClientRequestDTO clientRequestDTO){

        var clientEntity = new Client();

        BeanUtils.copyProperties(clientRequestDTO, clientEntity);

        clientEntity.setName(clientRequestDTO.name());
        clientEntity.setCpf(clientRequestDTO.cpf());
        clientEntity.setPhone(clientRequestDTO.phone());

        clientRepository.save(clientEntity);

        return new ClientResponseDTO(
                clientEntity.getIdClient(),
                clientEntity.getName(),
                clientEntity.getCpf(),
                clientEntity.getPhone()
        );
    }

    public ClientResponseDTO update(final String idClient, final ClientRequestDTO clientRequestDTO){
        var clientEntity = clientRepository.findById(UUID.fromString(idClient)).orElseThrow(() -> new RuntimeException("Cliente não encontrado"));

        clientEntity.setName(clientRequestDTO.name());
        clientEntity.setCpf(clientRequestDTO.cpf());
        clientEntity.setPhone(clientRequestDTO.phone());

        clientRepository.save(clientEntity);

        return new ClientResponseDTO(
                clientEntity.getIdClient(),
                clientEntity.getName(),
                clientEntity.getCpf(),
                clientEntity.getPhone()
        );
    }

    public List<ClientResponseDTO> findAll(){
        return clientRepository.findAll().stream()
                .map(client -> new ClientResponseDTO(
                        client.getIdClient(),
                        client.getName(),
                        client.getCpf(),
                        client.getPhone()
                ))
                .toList();
    }

    public void delete(UUID idClient){
        if(!clientRepository.existsById(idClient)){
            throw new RuntimeException("Cliente não encontrado");
        }
        clientRepository.deleteById(idClient);
    }
}
