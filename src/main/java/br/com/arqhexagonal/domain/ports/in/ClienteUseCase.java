package br.com.arqhexagonal.domain.ports.in;

import br.com.arqhexagonal.domain.model.Cliente;

public interface ClienteUseCase {
	Cliente buscarPorId(Long id);
}
