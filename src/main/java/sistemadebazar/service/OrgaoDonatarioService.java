package sistemadebazar.service;

import sistemadebazar.dao.OrgaoDonatarioDao;
import sistemadebazar.model.OrgaoDonatario;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrgaoDonatarioService {

    @Autowired
    private OrgaoDonatarioDao dao;

    public void salvar(OrgaoDonatario orgao) {
        dao.salvar(orgao);
    }

    public List<OrgaoDonatario> buscarTodos() {
        return dao.buscarTodos();
    }

    public OrgaoDonatario buscarPorId(Integer id) {
        return dao.buscarPorId(id);
    }

    public void atualizar(OrgaoDonatario orgao) {
        dao.atualizar(orgao);
    }

    public void excluir(Integer id) {
        dao.excluir(id);
    }
}