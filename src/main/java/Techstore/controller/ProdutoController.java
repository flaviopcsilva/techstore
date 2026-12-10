
package Techstore.controller;

import Techstore.model.Produto;
import Techstore.service.ProdutoService;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import java.util.List;

// Anotações do Swagger / OpenAPI
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.media.ArraySchema;

/**
 * Controller responsável por receber as requisições HTTP
 * relacionadas aos produtos da Techstore.
 *
 * Aqui ficam os endpoints da API REST.
 */
@RestController
@RequestMapping("/produtos")

// Identificação e descrição do grupo de endpoints no Swagger
@Tag(
    name = "Produtos",
    description = "Operações para cadastrar, consultar, atualizar e excluir produtos."
)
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
    @Operation(
        summary = "Listar todos os produtos",
        description = "Retorna uma lista com todos os produtos cadastrados na Techstore."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Lista de produtos retornada com sucesso.",
            content = @Content(
                mediaType = "application/json",
                array = @ArraySchema(
                    schema = @Schema(implementation = Produto.class)
                )
            )
        )
    })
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
    @Operation(
        summary = "Cadastrar produto",
        description = "Cadastra um novo produto na Techstore."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "201",
            description = "Produto cadastrado com sucesso.",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = Produto.class)
            )
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Dados inválidos. Verifique os campos enviados."
        )
    })
    public ResponseEntity<Produto> cadastrar(

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Dados do produto que será cadastrado.",
                required = true,
                content = @Content(
                    schema = @Schema(implementation = Produto.class)
                )
            )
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
    @Operation(
        summary = "Buscar produto por ID",
        description = "Localiza e retorna um produto utilizando seu identificador."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Produto encontrado.",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = Produto.class)
            )
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Produto não encontrado."
        )
    })
    public ResponseEntity<Produto> buscarPorId(

            @Parameter(
                description = "Identificador único do produto.",
                example = "1",
                required = true
            )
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
    @Operation(
        summary = "Atualizar produto",
        description = "Atualiza os dados de um produto existente utilizando seu ID."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "200",
            description = "Produto atualizado com sucesso.",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = Produto.class)
            )
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Dados inválidos. Verifique os campos enviados."
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Produto não encontrado."
        )
    })
    public ResponseEntity<Produto> atualizar(

            @Parameter(
                description = "Identificador do produto que será atualizado.",
                example = "1",
                required = true
            )
            @PathVariable Long id,

            @io.swagger.v3.oas.annotations.parameters.RequestBody(
                description = "Novos dados do produto.",
                required = true,
                content = @Content(
                    schema = @Schema(implementation = Produto.class)
                )
            )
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
    @Operation(
        summary = "Excluir produto",
        description = "Remove permanentemente um produto utilizando seu identificador."
    )
    @ApiResponses({
        @ApiResponse(
            responseCode = "204",
            description = "Produto excluído com sucesso."
        ),
        @ApiResponse(
            responseCode = "404",
            description = "Produto não encontrado."
        )
    })
    public ResponseEntity<Void> excluir(

            @Parameter(
                description = "Identificador do produto que será excluído.",
                example = "1",
                required = true
            )
            @PathVariable Long id) {

        boolean excluido = produtoService.excluir(id);

        if (!excluido) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}
