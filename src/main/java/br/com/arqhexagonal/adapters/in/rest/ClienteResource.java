package br.com.arqhexagonal.adapters.in.rest;

import br.com.arqhexagonal.adapters.in.rest.dto.ClienteResponse;
import br.com.arqhexagonal.adapters.in.rest.mapper.ClienteRestMapper;
import br.com.arqhexagonal.domain.ports.in.BuscarClienteUseCase;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/clientes")
@Produces(MediaType.APPLICATION_JSON)
public class ClienteResource {
	
	private BuscarClienteUseCase useCase;

	public ClienteResource(BuscarClienteUseCase useCase) {
		this.useCase = useCase;
	}
	
	@GET
	@Path("/{id}")
	public ClienteResponse buscar(@PathParam("id") Long id) {
		return ClienteRestMapper.toResponse(useCase.executar(id));
	}
}