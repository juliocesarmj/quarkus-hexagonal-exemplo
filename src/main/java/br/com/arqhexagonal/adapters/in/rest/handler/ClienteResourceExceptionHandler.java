package br.com.arqhexagonal.adapters.in.rest.handler;

import br.com.arqhexagonal.adapters.in.rest.dto.ClienteResponseErro;
import br.com.arqhexagonal.application.service.ClienteNaoEncontradoException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class ClienteResourceExceptionHandler implements ExceptionMapper<ClienteNaoEncontradoException>{

	@Override
	public Response toResponse(ClienteNaoEncontradoException exception) {
		ClienteResponseErro erro = new ClienteResponseErro(exception.getMessage(), Status.NOT_FOUND.getStatusCode());
		return Response.status(Status.NOT_FOUND).entity(erro).build();
	}
}