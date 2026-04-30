package br.com.arqhexagonal.adapters.in.rest.handler;

import java.time.OffsetDateTime;

import org.jboss.logging.Logger;

import br.com.arqhexagonal.adapters.in.rest.dto.ErrorResponse;
import br.com.arqhexagonal.domain.exception.DomainException;
import br.com.arqhexagonal.domain.types.ErrorType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
public class RestExceptionHandler implements ExceptionMapper<Exception> {

	private static final Logger LOG = Logger.getLogger(RestExceptionHandler.class);

	@Override
	public Response toResponse(Exception ex) {

		String timestamp = OffsetDateTime.now().toString();

		if (ex instanceof DomainException e) {
			LOG.warnf("Erro de domínio: %s", e.getMessage());

			Response.Status status = mapStatus(e.getErrorType());

			return Response.status(status)
				.entity(new ErrorResponse(
					e.getErrorType().name(),
					e.getMessage(), 
					status.getStatusCode(), 
					timestamp))
				.build();
		}

		LOG.error("Erro inesperado", ex);
		return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
				.entity(new ErrorResponse(
					"INTERNAL_ERROR", 
					"Ocorreu um erro interno. Tente novamente.",
					Response.Status.INTERNAL_SERVER_ERROR.getStatusCode(),
					timestamp))
				.build();
	}

	private Response.Status mapStatus(ErrorType type) {
		return switch (type) {
		case NOT_FOUND -> Response.Status.NOT_FOUND;
		case VALIDATION_ERROR -> Response.Status.BAD_REQUEST;
		case BUSINESS_ERROR -> Response.Status.CONFLICT;
		default -> Response.Status.INTERNAL_SERVER_ERROR;
		};
	}
}