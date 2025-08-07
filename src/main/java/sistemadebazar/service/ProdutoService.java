package sistemadebazar.service;

import sistemadebazar.dao.ProdutoDao;
import sistemadebazar.model.Produto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoDao dao;

    public void salvar(Produto produto) {
        dao.salvar(produto);
    }

    public List<Produto> buscarTodos() {
        return dao.buscarTodos();
    }

    public Produto buscarPorId(Integer codigo) {
        return dao.buscarPorId(codigo);
    }

    public void atualizar(Produto produto) {
        dao.atualizar(produto);
    }

    public void excluir(Integer codigo) {
        dao.excluir(codigo);
    }

    public List<Produto> buscarPorLote(Integer loteId) {
        return dao.buscarPorLote(loteId);
    }
}