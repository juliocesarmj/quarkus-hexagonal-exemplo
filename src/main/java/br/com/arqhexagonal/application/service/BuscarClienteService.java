package br.com.arqhexagonal.application.service;

import br.com.arqhexagonal.domain.exception.ClienteNaoEncontradoException;
import br.com.arqhexagonal.domain.model.Cliente;
import br.com.arqhexagonal.domain.ports.in.BuscarClienteUseCase;
import br.com.arqhexagonal.domain.ports.out.ClienteRepository;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class BuscarClienteService implements BuscarClienteUseCase {
	
	private final ClienteRepository clienteRepository;
	
	public BuscarClienteService(ClienteRepository clienteRepository) {
		this.clienteRepository = clienteRepository;
	}

	@Override
	public Cliente buscarPorId(Long id) {
		return clienteRepository.buscarPorId(id).orElseThrow(() -> new ClienteNaoEncontradoException("Cliente nao encontrado"));
	}
}