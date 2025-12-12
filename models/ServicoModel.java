package models;

import java.math.BigDecimal;
import java.sql.Date;

public class ServicoModel {

    private int id;
    private int clienteId;         
    private int o​rcamentoId;        
    private Date dataInicio;
    private Date dataFim;     
    private Date dataFimPrevista;
    private String status;          // Executando, Finalizado, Cancelado
    private String cliente;
    private String orcamento;

    public ServicoModel() {}

    public ServicoModel(int id, int clienteId, int orcamentoId,
                   Date dataInicio, Date dataFim,
                   Date dataFimPrevista, String status) {

        this.id = id;
        this.clienteId = clienteId;
        this.o​rcamentoId = orcamentoId;
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
        this.dataFimPrevista = dataFimPrevista;
        this.status = status;
    }
    
    public ServicoModel(int id, int clienteId, int orcamentoId,
            Date dataInicio, Date dataFim,
            Date dataFimPrevista, String status, String cliente, String orcamento) {

 this.id = id;
 this.clienteId = clienteId;
 this.o​rcamentoId = orcamentoId;
 this.dataInicio = dataInicio;
 this.dataFim = dataFim;
 this.dataFimPrevista = dataFimPrevista;
 this.status = status;
 this.cliente = cliente;
 this.orcamento = orcamento;
}

    // Getters e setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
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
    
    public String getOrcamento() {
        return orcamento;
    }

    public void setOrcamento(String orcamento) {
        this.orcamento = orcamento;
    }

    public int getOrcamentoId() {
        return o​rcamentoId;
    }

    public void setOrcamentoId(int orcamentoId) {
        this.o​rcamentoId = orcamentoId;
    }

    public Date getDataInicio() {
        return dataInicio != null? dataInicio : new Date(2025 - 1900 ,11,11);
    }

    public void setDataInicio(Date dataInicio) {
        this.dataInicio = dataInicio;
    }

    public Date getDataFim() {
        return dataFim != null? dataFim : new Date(2025 - 1900 ,11,11);
    }

    public void setDataFim(Date dataFim) {
        this.dataFim = dataFim;
    }

    public Date getDataFimPrevista() {
    	return dataFimPrevista != null? dataFimPrevista : new Date(2025 - 1900 ,11,11);
    }

    public void setDataFimPrevista(Date dataFimPrevista) {
        this.dataFimPrevista = dataFimPrevista;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}