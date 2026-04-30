package br.com.arqhexagonal.domain.exception;

import br.com.arqhexagonal.domain.types.ErrorType;

public class ClienteNaoEncontradoException extends DomainException {
	private static final long serialVersionUID = 1L;

	public ClienteNaoEncontradoException(String mensagem) {
		super(ErrorType.NOT_FOUND, mensagem);
	}
}