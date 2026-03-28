package com.saas.tarefaapiserver.contato;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * REPOSITORY - Camada de acesso a dados para Contato.
 *
 * Estende JpaRepository e ganha de graça: findAll, findById, save, delete, count...
 * Sem escrever uma linha de SQL para as operações básicas.
 *
 * As queries derivadas abaixo são geradas automaticamente pelo Spring Data JPA
 * com base no NOME do método.
 */
@Repository
public interface ContatoRepository extends JpaRepository<Contato, Long> {

    // Query derivada 1:
    // O Spring analisa o nome e gera automaticamente:
    // SELECT * FROM contatos WHERE LOWER(nome) LIKE LOWER('%nome%')
    // "Containing" = busca parcial (LIKE %...%)
    // "IgnoreCase" = ignora maiúsculas/minúsculas
    List<Contato> findByNomeContainingIgnoreCase(String nome);

    // Query derivada 2:
    // SELECT * FROM contatos WHERE email = ?
    // Retorna Optional porque o e-mail pode não existir no banco.
    // Usado para verificar duplicidade antes de salvar.
    Optional<Contato> findByEmail(String email);
}
