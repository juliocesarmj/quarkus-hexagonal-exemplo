package br.com.arqhexagonal.domain.ports.out;

import java.util.Optional;

import br.com.arqhexagonal.domain.model.Cliente;

public interface ClienteRepository {
	Optional<Cliente> buscarPorId(Long id);
}
