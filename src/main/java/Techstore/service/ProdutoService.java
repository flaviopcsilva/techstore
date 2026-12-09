
package Techstore.service;

import Techstore.model.Produto;
import Techstore.repository.ProdutoRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

/**
 * Camada responsável pelas regras de negócio dos produtos.
 *
 * Agora utiliza o ProdutoRepository para acessar
 * os dados armazenados no PostgreSQL.
 */
@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    /**
     * Injeção de dependência do Repository.
     *
     * O Spring fornece automaticamente uma implementação
     * do ProdutoRepository.
     */
    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    /**
     * Lista todos os produtos cadastrados.
     *
     * @return lista de produtos do banco de dados.
     */
    public List<Produto> listar() {
        return produtoRepository.findAll();
    }

    /**
     * Cadastra um novo produto.
     *
     * @param produto produto recebido pela API.
     * @return produto salvo no PostgreSQL.
     */
    public Produto cadastrar(Produto produto) {
        return produtoRepository.save(produto);
    }

    /**
     * Busca um produto pelo identificador.
     *
     * @param id identificador do produto.
     * @return produto encontrado ou null.
     */
    public Produto buscarPorId(Long id) {

        Optional<Produto> produto = produtoRepository.findById(id);

        return produto.orElse(null);
    }

    /**
     * Atualiza os dados de um produto existente.
     *
     * @param id identificador do produto.
     * @param dadosAtualizados novos dados recebidos.
     * @return produto atualizado ou null se não existir.
     */
    public Produto atualizar(Long id, Produto dadosAtualizados) {

        Optional<Produto> resultado = produtoRepository.findById(id);

        if (resultado.isEmpty()) {
            return null;
        }

        Produto produtoExistente = resultado.get();

        produtoExistente.setNome(dadosAtualizados.getNome());
        produtoExistente.setDescricao(dadosAtualizados.getDescricao());
        produtoExistente.setPreco(dadosAtualizados.getPreco());
        produtoExistente.setQuantidade(dadosAtualizados.getQuantidade());

        return produtoRepository.save(produtoExistente);
    }

    /**
     * Exclui um produto pelo identificador.
     *
     * @param id identificador do produto.
     * @return true se excluído; false se não encontrado.
     */
    public boolean excluir(Long id) {

        if (!produtoRepository.existsById(id)) {
            return false;
        }

        produtoRepository.deleteById(id);

        return true;
    }
}
