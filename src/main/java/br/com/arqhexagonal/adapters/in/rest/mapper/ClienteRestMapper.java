package br.com.arqhexagonal.adapters.in.rest.mapper;

import br.com.arqhexagonal.adapters.in.rest.dto.ClienteResponse;
import br.com.arqhexagonal.domain.model.Cliente;

public class ClienteRestMapper {
	
	public static ClienteResponse toResponse(Cliente cliente) {
		return new ClienteResponse(cliente.id(), cliente.nome());
	}
}
