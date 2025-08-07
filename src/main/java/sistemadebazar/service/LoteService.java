package sistemadebazar.service;

import sistemadebazar.dao.LoteDao;
import sistemadebazar.model.Lote;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LoteService {

    @Autowired
    private LoteDao dao;

    public void salvar(Lote lote) {
        dao.salvar(lote);
    }

    public List<Lote> buscarTodos() {
        return dao.buscarTodos();
    }

    public Lote buscarPorId(Integer id) {
        return dao.buscarPorId(id);
    }

    public void atualizar(Lote lote) {
        dao.atualizar(lote);
    }

    public void excluir(Integer id) {
        dao.excluir(id);
    }

    public List<Lote> buscarPorOrgaoFiscalizador(Integer orgaoFiscalizadorId) {
        return dao.buscarPorOrgaoFiscalizador(orgaoFiscalizadorId);
    }

    public List<Lote> buscarPorOrgaoDonatario(Integer orgaoDonatarioId) {
        return dao.buscarPorOrgaoDonatario(orgaoDonatarioId);
    }

    public List<Lote> buscarPorAmbosOrgaos(Integer orgaoFiscalizadorId, Integer orgaoDonatarioId) {
        return dao.buscarPorAmbosOrgaos(orgaoFiscalizadorId, orgaoDonatarioId);
    }
}