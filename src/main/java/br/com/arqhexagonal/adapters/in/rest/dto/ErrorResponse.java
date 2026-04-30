package br.com.arqhexagonal.adapters.in.rest.dto;

public record ErrorResponse(String code, String message, int status, String timestamp) {

}
