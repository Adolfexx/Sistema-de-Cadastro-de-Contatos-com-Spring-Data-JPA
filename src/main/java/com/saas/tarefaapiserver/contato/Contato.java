package com.saas.tarefaapiserver.contato;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

/**
 * ENTIDADE JPA - Representa a tabela "contatos" no banco de dados.
 * Cada instância corresponde a uma linha na tabela.
 */
@Schema(description = "Entidade que representa um contato pessoal no sistema")
@Entity
@Table(name = "contatos")
public class Contato {

    // Chave primária gerada automaticamente pelo banco (auto-incremento)
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Schema(description = "ID único do contato (gerado automaticamente)", example = "1", accessMode = Schema.AccessMode.READ_ONLY)
    private Long id;

    // Nome obrigatório, máximo 100 caracteres
    @NotBlank(message = "O nome é obrigatório")
    @Size(max = 100, message = "O nome deve ter no máximo 100 caracteres")
    @Column(nullable = false, length = 100)
    @Schema(description = "Nome do contato (obrigatório, máximo 100 caracteres)", example = "João Silva")
    private String nome;

    // Email obrigatório e único na tabela
    @NotBlank(message = "O e-mail é obrigatório")
    @Email(message = "Formato de e-mail inválido")
    @Column(nullable = false, unique = true)
    @Schema(description = "E-mail do contato (obrigatório e único)", example = "joao@email.com")
    private String email;

    // Telefone opcional
    @Column
    @Schema(description = "Telefone do contato (opcional)", example = "(45) 99999-1234")
    private String telefone;

    // Data de cadastro preenchida automaticamente pelo @PrePersist
    // updatable = false: nunca é alterado após a inserção
    @Column(nullable = false, updatable = false)
    @Schema(description = "Data e hora do cadastro (preenchida automaticamente)", example = "2026-03-28T10:00:00", accessMode = Schema.AccessMode.READ_ONLY)
    private LocalDateTime dataCadastro;

    // Construtor vazio OBRIGATÓRIO para o JPA funcionar (usa reflexão)
    public Contato() {
    }

    // Construtor de conveniência para criar contatos no código
    public Contato(String nome, String email, String telefone) {
        this.nome = nome;
        this.email = email;
        this.telefone = telefone;
    }

    // @PrePersist: executado automaticamente ANTES de inserir no banco.
    // Preenche a dataCadastro com o momento atual sem precisar fazer isso manualmente.
    @PrePersist
    protected void onCreate() {
        this.dataCadastro = LocalDateTime.now();
    }

    // ========== GETTERS E SETTERS ==========
    // O JPA e o Jackson precisam deles para ler e gravar os atributos.

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public LocalDateTime getDataCadastro() { return dataCadastro; }
    public void setDataCadastro(LocalDateTime dataCadastro) { this.dataCadastro = dataCadastro; }
}
