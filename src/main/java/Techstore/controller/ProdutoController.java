
package Techstore.controller;

import Techstore.model.Produto;
import Techstore.service.ProdutoService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;

/**
 * Controller responsável por receber as requisições HTTP
 * relacionadas aos produtos da Techstore.
 *
 * Aqui ficam os endpoints da API REST.
 */
@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private final ProdutoService produtoService;

    /**
     * Injeção de dependência do ProdutoService.
     */
    public ProdutoController(ProdutoService produtoService) {
        this.produtoService = produtoService;
    }

    /**
     * READ - Lista todos os produtos cadastrados.
     *
     * Endpoint: GET /produtos
     */
    @GetMapping
    public List<Produto> listar() {
        return produtoService.listar();
    }

    /**
     * CREATE - Cadastra um novo produto.
     *
     * O @Valid ativa as validações definidas na classe Produto.
     *
     * Endpoint: POST /produtos
     */
    @PostMapping
    public ResponseEntity<Produto> cadastrar(
            @Valid @RequestBody Produto produto) {

        Produto novoProduto = produtoService.cadastrar(produto);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(novoProduto);
    }

    /**
     * READ - Busca um produto pelo ID.
     *
     * Endpoint: GET /produtos/{id}
     */
    @GetMapping("/{id}")
    public ResponseEntity<Produto> buscarPorId(
            @PathVariable Long id) {

        Produto produto = produtoService.buscarPorId(id);

        if (produto == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(produto);
    }

    /**
     * UPDATE - Atualiza os dados de um produto.
     *
     * O @Valid também verifica os dados recebidos
     * durante a atualização.
     *
     * Endpoint: PUT /produtos/{id}
     */
    @PutMapping("/{id}")
    public ResponseEntity<Produto> atualizar(
            @PathVariable Long id,
            @Valid @RequestBody Produto dadosAtualizados) {

        Produto produto = produtoService.atualizar(
                id,
                dadosAtualizados
        );

        if (produto == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(produto);
    }

    /**
     * DELETE - Exclui um produto pelo ID.
     *
     * Endpoint: DELETE /produtos/{id}
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(
            @PathVariable Long id) {

        boolean excluido = produtoService.excluir(id);

        if (!excluido) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
