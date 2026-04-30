package br.com.arqhexagonal.adapters.out.persistence.mapper;

import br.com.arqhexagonal.adapters.out.persistence.entity.ClienteEntity;
import br.com.arqhexagonal.domain.model.Cliente;

public class ClienteEntityMapper {
	
	public static Cliente toDomain(ClienteEntity cliente) {
		return new Cliente(cliente.getId(), cliente.getNome());
	}
	
	public static ClienteEntity toEntity(Cliente cliente) {
		ClienteEntity clienteVO = new ClienteEntity();
		clienteVO.setId(cliente.id());
		clienteVO.setNome(cliente.nome());
		return clienteVO;
	}
}