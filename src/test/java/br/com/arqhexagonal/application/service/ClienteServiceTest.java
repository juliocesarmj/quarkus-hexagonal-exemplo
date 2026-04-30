package br.com.arqhexagonal.application.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.Test;

import br.com.arqhexagonal.domain.exception.ClienteNaoEncontradoException;
import br.com.arqhexagonal.domain.model.Cliente;
import br.com.arqhexagonal.domain.ports.out.ClienteRepository;

class ClienteServiceTest {

	@Test
	void deveRetornarClienteQuandoEncontrado() {
		ClienteRepository repository = mock(ClienteRepository.class);
		ClienteService service = new ClienteService(repository);

		Cliente cliente = new Cliente(1L, "João");

		when(repository.buscarPorId(1L)).thenReturn(Optional.of(cliente));

		Cliente resultado = service.buscarPorId(1L);

		assertNotNull(resultado);
		assertEquals("João", resultado.nome());

		verify(repository).buscarPorId(1L);
	}
	
	@Test
    void deveLancarExcecaoQuandoClienteNaoEncontrado() {
        ClienteRepository repository = mock(ClienteRepository.class);
        ClienteService service = new ClienteService(repository);

        when(repository.buscarPorId(1L)).thenReturn(Optional.empty());

        assertThrows(ClienteNaoEncontradoException.class, () -> {
            service.buscarPorId(1L);
        });

        verify(repository).buscarPorId(1L);
    }
}
