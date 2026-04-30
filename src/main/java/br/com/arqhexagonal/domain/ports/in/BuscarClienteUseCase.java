package br.com.arqhexagonal.domain.ports.in;

import br.com.arqhexagonal.domain.model.Cliente;

public interface BuscarClienteUseCase {
	Cliente buscarPorId(Long id);
}
