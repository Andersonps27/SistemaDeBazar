package sistemadebazar.dao;

import sistemadebazar.model.OrgaoFiscalizador;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class OrgaoFiscalizadorDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void salvar(OrgaoFiscalizador orgao) {
        String sql = "INSERT INTO orgao_fiscalizador (nome, descricao) VALUES (?, ?)";
        jdbcTemplate.update(sql, orgao.getNome(), orgao.getDescricao());
    }

    public List<OrgaoFiscalizador> buscarTodos() {
        String sql = "SELECT id, nome, descricao FROM orgao_fiscalizador ORDER BY nome";
        return jdbcTemplate.query(sql, new OrgaoFiscalizadorMapper());
    }

    public OrgaoFiscalizador buscarPorId(Integer id) {
        String sql = "SELECT id, nome, descricao FROM orgao_fiscalizador WHERE id = ?";
        List<OrgaoFiscalizador> resultados = jdbcTemplate.query(sql, new OrgaoFiscalizadorMapper(), id);
        return resultados.isEmpty() ? null : resultados.get(0);
    }

    public void atualizar(OrgaoFiscalizador orgao) {
        String sql = "UPDATE orgao_fiscalizador SET nome = ?, descricao = ? WHERE id = ?";
        jdbcTemplate.update(sql, orgao.getNome(), orgao.getDescricao(), orgao.getId());
    }

    public void excluir(Integer id) {
        String sql = "DELETE FROM orgao_fiscalizador WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }

    private static class OrgaoFiscalizadorMapper implements RowMapper<OrgaoFiscalizador> {
        @Override
        public OrgaoFiscalizador mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new OrgaoFiscalizador(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("descricao")
            );
        }
    }
}