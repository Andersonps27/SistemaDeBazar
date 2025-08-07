package sistemadebazar.dao;

import sistemadebazar.model.Lote;
import sistemadebazar.model.OrgaoFiscalizador;
import sistemadebazar.model.OrgaoDonatario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
@SuppressWarnings({"SqlResolve", "SqlNoDataSourceInspection"})
public class LoteDao {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @Autowired
    private ProdutoDao produtoDao;

    public void salvar(Lote lote) {
        String sql = "INSERT INTO lote (data_entrega, observacao, orgao_fiscalizador_id, orgao_donatario_id) VALUES (?, ?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();
        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, new String[]{"id"});
            ps.setDate(1, lote.getDataEntrega() != null ? java.sql.Date.valueOf(lote.getDataEntrega()) : null);
            ps.setString(2, lote.getObservacao());
            ps.setInt(3, lote.getOrgaoFiscalizadorId());
            ps.setInt(4, lote.getOrgaoDonatarioId());
            return ps;
        }, keyHolder);

        Integer loteId = keyHolder.getKey().intValue();

        if (lote.getProdutoIds() != null && !lote.getProdutoIds().isEmpty()) {
            associarProdutos(loteId, lote.getProdutoIds());
        }
    }

    public List<Lote> buscarTodos() {
        String sql = "SELECT l.id, l.data_entrega, l.observacao, l.orgao_fiscalizador_id, l.orgao_donatario_id, " +
                "of.nome as fiscalizador_nome, od.nome as donatario_nome " +
                "FROM lote l " +
                "LEFT JOIN orgao_fiscalizador of ON l.orgao_fiscalizador_id = of.id " +
                "LEFT JOIN orgao_donatario od ON l.orgao_donatario_id = od.id " +
                "ORDER BY l.id ASC";

        List<Lote> lotes = jdbcTemplate.query(sql, new LoteMapper());

        for (Lote lote : lotes) {
            lote.setProdutos(produtoDao.buscarPorLote(lote.getId()));
        }

        return lotes;
    }

    public Lote buscarPorId(Integer id) {
        String sql = "SELECT l.id, l.data_entrega, l.observacao, l.orgao_fiscalizador_id, l.orgao_donatario_id, " +
                "of.nome as fiscalizador_nome, od.nome as donatario_nome " +
                "FROM lote l " +
                "LEFT JOIN orgao_fiscalizador of ON l.orgao_fiscalizador_id = of.id " +
                "LEFT JOIN orgao_donatario od ON l.orgao_donatario_id = od.id " +
                "WHERE l.id = ?";

        List<Lote> resultados = jdbcTemplate.query(sql, new LoteMapper(), id);

        if (!resultados.isEmpty()) {
            Lote lote = resultados.get(0);
            lote.setProdutos(produtoDao.buscarPorLote(id));
            return lote;
        }

        return null;
    }

    public void atualizar(Lote lote) {
        String sql = "UPDATE lote SET data_entrega = ?, observacao = ?, orgao_fiscalizador_id = ?, orgao_donatario_id = ? WHERE id = ?";
        jdbcTemplate.update(sql,
                lote.getDataEntrega(),
                lote.getObservacao(),
                lote.getOrgaoFiscalizadorId(),
                lote.getOrgaoDonatarioId(),
                lote.getId());

        removerProdutos(lote.getId());

        if (lote.getProdutoIds() != null && !lote.getProdutoIds().isEmpty()) {
            associarProdutos(lote.getId(), lote.getProdutoIds());
        }
    }

    public void excluir(Integer id) {
        removerProdutos(id);
        String sql = "DELETE FROM lote WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }

    public List<Lote> buscarPorOrgaoFiscalizador(Integer orgaoFiscalizadorId) {
        String sql = "SELECT l.id, l.data_entrega, l.observacao, l.orgao_fiscalizador_id, l.orgao_donatario_id, " +
                "of.nome as fiscalizador_nome, od.nome as donatario_nome " +
                "FROM lote l " +
                "LEFT JOIN orgao_fiscalizador of ON l.orgao_fiscalizador_id = of.id " +
                "LEFT JOIN orgao_donatario od ON l.orgao_donatario_id = od.id " +
                "WHERE l.orgao_fiscalizador_id = ? " +
                "ORDER BY l.id ASC";

        List<Lote> lotes = jdbcTemplate.query(sql, new LoteMapper(), orgaoFiscalizadorId);

        for (Lote lote : lotes) {
            lote.setProdutos(produtoDao.buscarPorLote(lote.getId()));
        }

        return lotes;
    }

    public List<Lote> buscarPorOrgaoDonatario(Integer orgaoDonatarioId) {
        String sql = "SELECT l.id, l.data_entrega, l.observacao, l.orgao_fiscalizador_id, l.orgao_donatario_id, " +
                "of.nome as fiscalizador_nome, od.nome as donatario_nome " +
                "FROM lote l " +
                "LEFT JOIN orgao_fiscalizador of ON l.orgao_fiscalizador_id = of.id " +
                "LEFT JOIN orgao_donatario od ON l.orgao_donatario_id = od.id " +
                "WHERE l.orgao_donatario_id = ? " +
                "ORDER BY l.id ASC";

        List<Lote> lotes = jdbcTemplate.query(sql, new LoteMapper(), orgaoDonatarioId);

        for (Lote lote : lotes) {
            lote.setProdutos(produtoDao.buscarPorLote(lote.getId()));
        }

        return lotes;
    }

    // Filtro combinado
    public List<Lote> buscarPorAmbosOrgaos(Integer orgaoFiscalizadorId, Integer orgaoDonatarioId) {
        String sql = "SELECT l.id, l.data_entrega, l.observacao, l.orgao_fiscalizador_id, l.orgao_donatario_id, " +
                "of.nome as fiscalizador_nome, od.nome as donatario_nome " +
                "FROM lote l " +
                "LEFT JOIN orgao_fiscalizador of ON l.orgao_fiscalizador_id = of.id " +
                "LEFT JOIN orgao_donatario od ON l.orgao_donatario_id = od.id " +
                "WHERE l.orgao_fiscalizador_id = ? AND l.orgao_donatario_id = ? " +
                "ORDER BY l.id ASC";

        List<Lote> lotes = jdbcTemplate.query(sql, new LoteMapper(), orgaoFiscalizadorId, orgaoDonatarioId);

        for (Lote lote : lotes) {
            lote.setProdutos(produtoDao.buscarPorLote(lote.getId()));
        }

        return lotes;
    }

    private void associarProdutos(Integer loteId, List<Integer> produtoIds) {
        String sql = "INSERT INTO lote_produto (lote_id, produto_codigo) VALUES (?, ?)";
        for (Integer produtoId : produtoIds) {
            jdbcTemplate.update(sql, loteId, produtoId);
        }
    }

    private void removerProdutos(Integer loteId) {
        String sql = "DELETE FROM lote_produto WHERE lote_id = ?";
        jdbcTemplate.update(sql, loteId);
    }

    private static class LoteMapper implements RowMapper<Lote> {
        @Override
        public Lote mapRow(ResultSet rs, int rowNum) throws SQLException {
            Lote lote = new Lote(
                    rs.getInt("id"),
                    rs.getDate("data_entrega") != null ? rs.getDate("data_entrega").toLocalDate() : null,
                    rs.getString("observacao"),
                    rs.getInt("orgao_fiscalizador_id"),
                    rs.getInt("orgao_donatario_id")
            );

            if (rs.getString("fiscalizador_nome") != null) {
                OrgaoFiscalizador fiscalizador = new OrgaoFiscalizador();
                fiscalizador.setId(rs.getInt("orgao_fiscalizador_id"));
                fiscalizador.setNome(rs.getString("fiscalizador_nome"));
                lote.setOrgaoFiscalizador(fiscalizador);
            }

            if (rs.getString("donatario_nome") != null) {
                OrgaoDonatario donatario = new OrgaoDonatario();
                donatario.setId(rs.getInt("orgao_donatario_id"));
                donatario.setNome(rs.getString("donatario_nome"));
                lote.setOrgaoDonatario(donatario);
            }

            return lote;
        }
    }
}
