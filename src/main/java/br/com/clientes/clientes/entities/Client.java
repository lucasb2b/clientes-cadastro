package br.com.clientes.clientes.entities;

import jakarta.persistence.*;

import java.util.UUID;

@Entity
@Table(name = "TB_CLIENTE")
public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private UUID idClient;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String cpf;

    @Column(nullable = false)
    private String phone;

    public UUID getIdClient() {
        return idClient;
    }

    public void setIdClient(UUID idClient) {
        this.idClient = idClient;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }
}
