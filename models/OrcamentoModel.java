package models;

import java.math.BigDecimal;

public class OrcamentoModel {

    private int id;
    private BigDecimal valor;
    private String descricao;
    private int clienteId;
    private int duracao;
    private String status;     // Pendente, Aprovado, Cancelado
    private String cliente;

    public OrcamentoModel() {}

    public OrcamentoModel(int id, BigDecimal valor, String descricao, int clienteId, int duracao, String status, String cliente) {
        this.id = id;
        this.valor = valor;
        this.descricao = descricao;
        this.clienteId = clienteId;
        this.duracao = duracao;
        this.status = status;
        this.cliente = cliente;
    }
    
    public OrcamentoModel(int id, BigDecimal valor, String descricao, int clienteId, int duracao, String status) {
        this.id = id;
        this.valor = valor;
        this.descricao = descricao;
        this.clienteId = clienteId;
        this.duracao = duracao;
        this.status = status;
    }

    // Getters e Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public BigDecimal getValor() {
        return valor != null? valor : new BigDecimal("0");
    }

    public void setValor(BigDecimal valor) {
        this.valor = valor;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public int getClienteId() {
        return clienteId;
    }

    public void setClienteId(int clienteId) {
        this.clienteId = clienteId;
    }
    
    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}