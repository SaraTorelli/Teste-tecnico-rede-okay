package org.example;

import org.jdbi.v3.core.Jdbi;
import java.util.List;

// Repositório simples para Endereços usando JDBI
public class AddressRepository {
    private final Jdbi jdbi;

    public AddressRepository(Jdbi jdbi) {
        this.jdbi = jdbi;
    }

    public List<Address> listByClient(Long clientId) {
        return jdbi.withHandle(handle ->
            handle.createQuery("SELECT * FROM addresses WHERE client_id = :id")
                  .bind("id", clientId)
                  .mapToBean(Address.class)
                  .list()
        );
    }

    public void insert(Address address) {
        jdbi.useHandle(handle -> {
            handle.createUpdate("INSERT INTO addresses (client_id, rua, cidade, estado, cep) VALUES (:clientId, :rua, :cidade, :estado, :cep)")
                  .bindBean(address)
                  .execute();
        });
    }

    public void delete(Long id) {
        jdbi.useHandle(handle ->
            handle.createUpdate("DELETE FROM addresses WHERE id = :id")
                  .bind("id", id)
                  .execute()
        );
    }
}
