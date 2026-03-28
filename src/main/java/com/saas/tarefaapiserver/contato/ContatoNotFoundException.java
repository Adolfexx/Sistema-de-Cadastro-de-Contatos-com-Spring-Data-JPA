package com.saas.tarefaapiserver.contato;

/**
 * Exceção lançada quando um contato não é encontrado pelo ID informado.
 * Estende RuntimeException para não exigir try/catch obrigatório.
 */
public class ContatoNotFoundException extends RuntimeException {

    public ContatoNotFoundException(Long id) {
        super("Contato não encontrado com o ID: " + id);
    }
}
