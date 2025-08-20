package org.example;

import org.jdbi.v3.core.Jdbi;
import java.util.List;

// Repositório simples para Clientes usando JDBI
public class ClientRepository {
    private final Jdbi jdbi;

    public ClientRepository(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public List<Client> listAll() {
        return jdbi.withHandle(handle ->
            handle.createQuery("SELECT * FROM clients")
                  .mapToBean(Client.class)
                  .list()
        );
    }

    public Client findById(Long id) {
        return jdbi.withHandle(handle ->
            handle.createQuery("SELECT * FROM clients WHERE id = :id")
                  .bind("id", id)
                  .mapToBean(Client.class)
                  .findOne()
                  .orElse(null)
        );
    }

    public void insert(Client client) {
        jdbi.useHandle(handle -> {
            handle.createUpdate("INSERT INTO clients (nome, telefone, email, documento, tipo_documento) VALUES (:nome, :telefone, :email, :documento, :tipoDocumento)")
                  .bindBean(client)
                  .execute();
        });
    }
}
