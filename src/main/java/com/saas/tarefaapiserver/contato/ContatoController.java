package com.saas.tarefaapiserver.contato;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * CONTROLLER REST - Expõe os endpoints da API de Contatos.
 *
 * @RestController = @Controller + @ResponseBody (retorna JSON automaticamente)
 * @RequestMapping define o caminho base: /api/contatos
 */
@RestController
@RequestMapping("/api/contatos")
@Tag(name = "Contatos", description = "Endpoints para gerenciamento de contatos pessoais")
public class ContatoController {

    private final ContatoService service;

    public ContatoController(ContatoService service) {
        this.service = service;
    }

    // ========== GET /api/contatos — Lista todos ==========

    @Operation(
            summary = "Listar todos os contatos",
            description = "Retorna a lista completa de contatos cadastrados no banco de dados."
    )
    @ApiResponse(responseCode = "200", description = "Lista retornada com sucesso")
    @GetMapping
    public List<Contato> listarTodos() {
        return service.listarTodos();
    }

    // ========== GET /api/contatos/{id} — Busca por ID ==========

    @Operation(
            summary = "Buscar contato por ID",
            description = "Retorna um único contato pelo ID informado na URL. Retorna 404 se não existir."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Contato encontrado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Contato não encontrado com o ID informado")
    })
    @GetMapping("/{id}")
    public ResponseEntity<Contato> buscarPorId(
            @Parameter(description = "ID do contato", example = "1")
            @PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    // ========== GET /api/contatos/pesquisa?nome=... — Pesquisa por nome ==========

    @Operation(
            summary = "Pesquisar contatos por nome",
            description = "Busca contatos cujo nome contenha o texto informado. " +
                    "A busca é parcial (LIKE) e ignora maiúsculas/minúsculas. " +
                    "Exemplo: ?nome=jo encontra 'João', 'Joel', 'Joana'."
    )
    @ApiResponse(responseCode = "200", description = "Resultado da pesquisa retornado com sucesso")
    @GetMapping("/pesquisa")
    public List<Contato> pesquisar(
            @Parameter(description = "Texto para buscar no nome dos contatos", example = "João")
            @RequestParam String nome) {
        return service.pesquisarPorNome(nome);
    }

    // ========== POST /api/contatos — Cria novo contato ==========

    @Operation(
            summary = "Criar novo contato",
            description = "Cadastra um novo contato. Envie nome e email (obrigatórios) e telefone (opcional). " +
                    "O id e dataCadastro são preenchidos automaticamente. " +
                    "O e-mail deve ser único no sistema."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "201", description = "Contato criado com sucesso"),
            @ApiResponse(responseCode = "400", description = "Dados inválidos (campo obrigatório faltando ou e-mail inválido)"),
            @ApiResponse(responseCode = "500", description = "E-mail já cadastrado para outro contato")
    })
    @PostMapping
    public ResponseEntity<Contato> criar(
            @Valid @RequestBody Contato contato) {
        Contato criado = service.criar(contato);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    // ========== PUT /api/contatos/{id} — Atualiza contato ==========

    @Operation(
            summary = "Atualizar contato existente",
            description = "Atualiza os dados de um contato. " +
                    "Informe o ID na URL e os novos valores no corpo. " +
                    "Campos atualizáveis: nome, email, telefone. " +
                    "A dataCadastro nunca é alterada."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Contato atualizado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Contato não encontrado com o ID informado")
    })
    @PutMapping("/{id}")
    public ResponseEntity<Contato> atualizar(
            @Parameter(description = "ID do contato a ser atualizado", example = "1")
            @PathVariable Long id,
            @Valid @RequestBody Contato contato) {
        return ResponseEntity.ok(service.atualizar(id, contato));
    }

    // ========== DELETE /api/contatos/{id} — Remove contato ==========

    @Operation(
            summary = "Deletar contato",
            description = "Remove permanentemente um contato pelo ID. " +
                    "Retorna 204 (sem corpo) em caso de sucesso."
    )
    @ApiResponses({
            @ApiResponse(responseCode = "204", description = "Contato deletado com sucesso"),
            @ApiResponse(responseCode = "404", description = "Contato não encontrado com o ID informado")
    })
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(
            @Parameter(description = "ID do contato a ser deletado", example = "1")
            @PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}
