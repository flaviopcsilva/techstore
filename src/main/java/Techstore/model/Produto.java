
package Techstore.model;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Id;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Column;

// Importações para validação dos dados
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.PositiveOrZero;

/**
 * Representa um produto da Techstore.
 *
 * Esta classe é uma entidade JPA e será mapeada
 * para uma tabela chamada produtos no PostgreSQL.
 */
@Entity
@Table(name = "produtos")
public class Produto {

    /**
     * Identificador único do produto.
     * O PostgreSQL será responsável por gerar o ID.
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    /**
     * Nome do produto.
     * Não pode ser vazio e deve ter no máximo 150 caracteres.
     */
    @NotBlank(message = "O nome do produto é obrigatório.")
    @Size(max = 150, message = "O nome deve ter no máximo 150 caracteres.")
    @Column(nullable = false, length = 150)
    private String nome;

    /**
     * Descrição detalhada do produto.
     */
    @Column(columnDefinition = "TEXT")
    private String descricao;

    /**
     * Preço do produto.
     * Não pode ser nulo nem negativo.
     */
    @NotNull(message = "O preço do produto é obrigatório.")
    @DecimalMin(value = "0.00", message = "O preço não pode ser negativo.")
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal preco;

    /**
     * Quantidade disponível em estoque.
     * Não pode ser negativa.
     */
    @PositiveOrZero(message = "A quantidade não pode ser negativa.")
    @Column(nullable = false)
    private int quantidade;

    /**
     * Construtor vazio exigido pelo JPA.
     */
    public Produto() {
    }

    /**
     * Construtor para criação de produtos.
     */
    public Produto(String nome, String descricao,
                   BigDecimal preco, int quantidade) {

        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    // Getters e Setters

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public BigDecimal getPreco() {
        return preco;
    }

    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
}
