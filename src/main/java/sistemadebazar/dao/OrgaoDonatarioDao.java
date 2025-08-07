package sistemadebazar.dao;

import sistemadebazar.model.OrgaoDonatario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class OrgaoDonatarioDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public void salvar(OrgaoDonatario orgao) {
        String sql = "INSERT INTO orgao_donatario (nome, endereco, telefone, horario_funcionamento, descricao) VALUES (?, ?, ?, ?, ?)";
        jdbcTemplate.update(sql, 
            orgao.getNome(), 
            orgao.getEndereco(), 
            orgao.getTelefone(),
            orgao.getHorarioFuncionamento(), 
            orgao.getDescricao()
        );
    }

    public List<OrgaoDonatario> buscarTodos() {
        String sql = "SELECT id, nome, endereco, telefone, horario_funcionamento, descricao FROM orgao_donatario ORDER BY nome";
        return jdbcTemplate.query(sql, new OrgaoDonatarioMapper());
    }

    public OrgaoDonatario buscarPorId(Integer id) {
        String sql = "SELECT id, nome, endereco, telefone, horario_funcionamento, descricao FROM orgao_donatario WHERE id = ?";
        List<OrgaoDonatario> resultados = jdbcTemplate.query(sql, new OrgaoDonatarioMapper(), id);
        return resultados.isEmpty() ? null : resultados.get(0);
    }

    public void atualizar(OrgaoDonatario orgao) {
        String sql = "UPDATE orgao_donatario SET nome = ?, endereco = ?, telefone = ?, horario_funcionamento = ?, descricao = ? WHERE id = ?";
        jdbcTemplate.update(sql, 
            orgao.getNome(), 
            orgao.getEndereco(), 
            orgao.getTelefone(),
            orgao.getHorarioFuncionamento(), 
            orgao.getDescricao(),
            orgao.getId()
        );
    }

    public void excluir(Integer id) {
        String sql = "DELETE FROM orgao_donatario WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }

    private static class OrgaoDonatarioMapper implements RowMapper<OrgaoDonatario> {
        @Override
        public OrgaoDonatario mapRow(ResultSet rs, int rowNum) throws SQLException {
            return new OrgaoDonatario(
                rs.getInt("id"),
                rs.getString("nome"),
                rs.getString("endereco"),
                rs.getString("telefone"),
                rs.getString("horario_funcionamento"),
                rs.getString("descricao")
            );
        }
    }
}