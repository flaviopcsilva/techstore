
package Techstore.repository;

import Techstore.model.Produto;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository responsável pelo acesso aos dados dos produtos.
 *
 * O Spring Data JPA implementa automaticamente as operações
 * de persistência, consulta, atualização e exclusão.
 *
 * Não precisamos criar uma implementação manual.
 */
@Repository
public interface ProdutoRepository extends JpaRepository<Produto, Long> {

    /*
     * JpaRepository já fornece métodos como:
     *
     * save()       - Salvar ou atualizar um produto.
     * findAll()    - Consultar todos os produtos.
     * findById()   - Consultar um produto pelo ID.
     * deleteById() - Excluir um produto pelo ID.
     * existsById() - Verificar se um produto existe.
     * count()      - Contar os produtos cadastrados.
     */
}
