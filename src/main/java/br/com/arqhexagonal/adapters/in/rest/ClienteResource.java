package br.com.arqhexagonal.adapters.in.rest;

import br.com.arqhexagonal.adapters.in.rest.dto.ClienteResponse;
import br.com.arqhexagonal.adapters.in.rest.mapper.ClienteRestMapper;
import br.com.arqhexagonal.domain.ports.in.ClienteUseCase;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/clientes")
@Produces(MediaType.APPLICATION_JSON)
@ApplicationScoped
public class ClienteResource {
	
	private final ClienteUseCase useCase;

	public ClienteResource(ClienteUseCase useCase) {
	    this.useCase = useCase;
	}
	
	@GET
	@Path("/{id}")
	public ClienteResponse buscar(@PathParam("id") Long id) {
		return ClienteRestMapper.toResponse(useCase.buscarPorId(id));
	}
}