package br.com.arqhexagonal.adapters.out.persistence.repository;

import br.com.arqhexagonal.adapters.out.persistence.entity.ClienteEntity;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ClientePanacheRepository implements PanacheRepository<ClienteEntity>{
}
