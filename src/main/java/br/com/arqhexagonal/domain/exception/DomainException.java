package br.com.arqhexagonal.domain.exception;

import java.util.Objects;

import br.com.arqhexagonal.domain.types.ErrorType;

public abstract class DomainException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	private final ErrorType errorType;

	protected DomainException(ErrorType errorType, String message) {
		super(message);
		this.errorType = Objects.requireNonNull(errorType);
	}

	public ErrorType getErrorType() {
		return errorType;
	}
}