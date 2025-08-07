package sistemadebazar.service;

import sistemadebazar.dao.OrgaoFiscalizadorDao;
import sistemadebazar.model.OrgaoFiscalizador;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrgaoFiscalizadorService {

    @Autowired
    private OrgaoFiscalizadorDao dao;

    public void salvar(OrgaoFiscalizador orgao) {
        dao.salvar(orgao);
    }

    public List<OrgaoFiscalizador> buscarTodos() {
        return dao.buscarTodos();
    }

    public OrgaoFiscalizador buscarPorId(Integer id) {
        return dao.buscarPorId(id);
    }

    public void atualizar(OrgaoFiscalizador orgao) {
        dao.atualizar(orgao);
    }

    public void excluir(Integer id) {
        dao.excluir(id);
    }
}