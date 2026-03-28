package com.saas.tarefaapiserver.contato;

import org.springframework.stereotype.Service;

import java.util.List;

/**
 * SERVICE - Camada de lógica de negócio para Contato.
 *
 * Fica entre o Controller e o Repository:
 *   Controller -> Service -> Repository -> Banco de Dados
 *
 * Responsabilidades:
 * - Aplicar regras de negócio (ex: e-mail duplicado)
 * - Coordenar chamadas ao Repository
 * - Lançar exceções com mensagens claras
 */
@Service
public class ContatoService {

    // Injeção de dependência via construtor (boa prática Spring)
    private final ContatoRepository repository;

    public ContatoService(ContatoRepository repository) {
        this.repository = repository;
    }

    /**
     * Retorna todos os contatos cadastrados.
     * Internamente executa: SELECT * FROM contatos
     */
    public List<Contato> listarTodos() {
        return repository.findAll();
    }

    /**
     * Busca um contato pelo ID.
     * Lança ContatoNotFoundException com mensagem clara se não encontrar.
     */
    public Contato buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ContatoNotFoundException(id));
    }

    /**
     * Cria um novo contato.
     * Verifica se o e-mail já está cadastrado antes de salvar.
     * O save() faz INSERT quando o objeto não tem ID.
     */
    public Contato criar(Contato contato) {
        // Regra de negócio: e-mail deve ser único
        if (repository.findByEmail(contato.getEmail()).isPresent()) {
            throw new RuntimeException("Já existe um contato cadastrado com o e-mail: " + contato.getEmail());
        }
        return repository.save(contato);
    }

    /**
     * Atualiza um contato existente.
     * Primeiro busca pelo ID (lança exceção se não existir).
     * Depois atualiza os campos e salva — o save() faz UPDATE porque o objeto já tem ID.
     */
    public Contato atualizar(Long id, Contato contatoAtualizado) {
        Contato contato = buscarPorId(id);

        // Verifica se o novo e-mail já pertence a outro contato
        repository.findByEmail(contatoAtualizado.getEmail()).ifPresent(existente -> {
            if (!existente.getId().equals(id)) {
                throw new RuntimeException("Já existe outro contato com o e-mail: " + contatoAtualizado.getEmail());
            }
        });

        contato.setNome(contatoAtualizado.getNome());
        contato.setEmail(contatoAtualizado.getEmail());
        contato.setTelefone(contatoAtualizado.getTelefone());
        return repository.save(contato);
    }

    /**
     * Remove um contato pelo ID.
     * Verifica existência antes de deletar para retornar erro claro se não existir.
     */
    public void deletar(Long id) {
        Contato contato = buscarPorId(id);
        repository.delete(contato);
    }

    /**
     * Pesquisa contatos por nome (parcial e case-insensitive).
     * Ex: pesquisar("joão") encontra "João Silva", "JOÃO LIMA", etc.
     */
    public List<Contato> pesquisarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }
}
