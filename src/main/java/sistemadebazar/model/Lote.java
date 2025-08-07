package sistemadebazar.model;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public class Lote {
    private Integer id;
    private LocalDate dataEntrega;
    private String observacao;
    private Integer orgaoFiscalizadorId;
    private Integer orgaoDonatarioId;

    // Objetos relacionados
    private OrgaoFiscalizador orgaoFiscalizador;
    private OrgaoDonatario orgaoDonatario;

    // Lista de produtos associados ao lote
    private List<Produto> produtos = new ArrayList<>();

    // Lista de IDs dos produtos (para formularios)
    private List<Integer> produtoIds = new ArrayList<>();

    public Lote() {}

    public Lote(LocalDate dataEntrega, String observacao, Integer orgaoFiscalizadorId, Integer orgaoDonatarioId) {
        this.dataEntrega = dataEntrega;
        this.observacao = observacao;
        this.orgaoFiscalizadorId = orgaoFiscalizadorId;
        this.orgaoDonatarioId = orgaoDonatarioId;
    }

    public Lote(Integer id, LocalDate dataEntrega, String observacao, Integer orgaoFiscalizadorId, Integer orgaoDonatarioId) {
        this.id = id;
        this.dataEntrega = dataEntrega;
        this.observacao = observacao;
        this.orgaoFiscalizadorId = orgaoFiscalizadorId;
        this.orgaoDonatarioId = orgaoDonatarioId;
    }

    // Getters e Setters
    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public LocalDate getDataEntrega() { return dataEntrega; }
    public void setDataEntrega(LocalDate dataEntrega) { this.dataEntrega = dataEntrega; }
    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }
    public Integer getOrgaoFiscalizadorId() { return orgaoFiscalizadorId; }
    public void setOrgaoFiscalizadorId(Integer orgaoFiscalizadorId) { this.orgaoFiscalizadorId = orgaoFiscalizadorId; }
    public Integer getOrgaoDonatarioId() { return orgaoDonatarioId; }
    public void setOrgaoDonatarioId(Integer orgaoDonatarioId) { this.orgaoDonatarioId = orgaoDonatarioId; }
    public OrgaoFiscalizador getOrgaoFiscalizador() { return orgaoFiscalizador; }
    public void setOrgaoFiscalizador(OrgaoFiscalizador orgaoFiscalizador) { this.orgaoFiscalizador = orgaoFiscalizador; }
    public OrgaoDonatario getOrgaoDonatario() { return orgaoDonatario; }
    public void setOrgaoDonatario(OrgaoDonatario orgaoDonatario) { this.orgaoDonatario = orgaoDonatario; }

    // Novos getters/setters para produtos
    public List<Produto> getProdutos() { return produtos; }
    public void setProdutos(List<Produto> produtos) { this.produtos = produtos; }
    public List<Integer> getProdutoIds() { return produtoIds; }
    public void setProdutoIds(List<Integer> produtoIds) { this.produtoIds = produtoIds; }
}