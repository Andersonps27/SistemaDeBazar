package sistemadebazar.dao;

import sistemadebazar.model.Produto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class ProdutoDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void salvar(Produto produto) {
        String sql = "INSERT INTO produto (nome, descricao) VALUES (?, ?)";
        jdbcTemplate.update(sql, produto.getNome(), produto.getDescricao());
    }

    public List<Produto> buscarTodos() {
        String sql = "SELECT codigo, nome, descricao FROM produto ORDER BY nome";
        return jdbcTemplate.query(sql, new ProdutoMapper());
    }

    public Produto buscarPorId(Integer codigo) {
        String sql = "SELECT codigo, nome, descricao FROM produto WHERE codigo = ?";
        List<Produto> resultados = jdbcTemplate.query(sql, new ProdutoMapper(), codigo);
        return resultados.isEmpty() ? null : resultados.get(0);
    }

    public void atualizar(Produto produto) {
        String sql = "UPDATE produto SET nome = ?, descricao = ? WHERE codigo = ?";
        jdbcTemplate.update(sql, produto.getNome(), produto.getDescricao(), produto.getCodigo());
    }

    public void excluir(Integer codigo) {
        String sql = "DELETE FROM produto WHERE codigo = ?";
        jdbcTemplate.update(sql, codigo);
    }

    // Buscar produtos associados a um lote
    public List<Produto> buscarPorLote(Integer loteId) {
        String sql = "SELECT p.codigo, p.nome, p.descricao " +
                    "FROM produto p " +
                    "INNER JOIN lote_produto lp ON p.codigo = lp.produto_codigo " +
                    "WHERE lp.lote_id = ? " +
                    "ORDER BY p.nome";
        return jdbcTemplate.query(sql, new ProdutoMapper(), loteId);
    }

    private static class ProdutoMapper implements RowMapper<Produto> {
        @Override
        public Produto mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new Produto(
                rs.getInt("codigo"),
                rs.getString("nome"),
                rs.getString("descricao")
            );
        }
    }
}