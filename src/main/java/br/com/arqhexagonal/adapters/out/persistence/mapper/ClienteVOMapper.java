package br.com.arqhexagonal.adapters.out.persistence.mapper;

import br.com.arqhexagonal.adapters.out.persistence.entity.ClienteVO;
import br.com.arqhexagonal.domain.model.Cliente;

public class ClienteVOMapper {
	
	public static Cliente toDomain(ClienteVO clienteVO) {
		return new Cliente(clienteVO.getId(), clienteVO.getNome());
	}
	
	public static ClienteVO toEntity(Cliente cliente) {
		ClienteVO clienteVO = new ClienteVO();
		clienteVO.setId(cliente.id());
		clienteVO.setNome(cliente.nome());
		return clienteVO;
	}
}