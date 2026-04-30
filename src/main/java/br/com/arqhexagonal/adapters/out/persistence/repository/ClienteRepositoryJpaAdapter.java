package br.com.arqhexagonal.adapters.out.persistence.repository;

import java.util.Optional;

import br.com.arqhexagonal.adapters.out.persistence.mapper.ClienteEntityMapper;
import br.com.arqhexagonal.domain.model.Cliente;
import br.com.arqhexagonal.domain.ports.out.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ClienteRepositoryJpaAdapter implements ClienteRepository {
	
	private final ClientePanacheRepository clientePanacheRepository;
	
	public ClienteRepositoryJpaAdapter(ClientePanacheRepository clientePanacheRepository) {
		this.clientePanacheRepository = clientePanacheRepository;
	}

	@Override
	public Optional<Cliente> buscarPorId(Long id) {
		return clientePanacheRepository.findByIdOptional(id).map(ClienteEntityMapper::toDomain);
	}
}