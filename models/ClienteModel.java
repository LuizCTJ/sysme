package models;

public class ClienteModel {

    private int id;
    private String nome;
    private String cpfCnpj;
    private String email;
    private String cep;
    private String endereco;
    private String telefone;

    public ClienteModel() {
    	this.id = 0;
        this.nome = "";
        this.cpfCnpj = "";
        this.email = "";
        this.cep = "";
        this.endereco = "";
        this.telefone = "";
    }

    public ClienteModel(int id, String nome, String cpfCnpj, String email, String cep, String endereco, String telefone) {
        this.id = id;
        this.nome = nome;
        this.cpfCnpj = cpfCnpj;
        this.email = email;
        this.cep = cep;
        this.endereco = endereco;
        this.telefone = telefone;
    }

    // Getters e Setters

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpfCnpj() {
        return cpfCnpj;
    }

    public void setCpfCnpj(String cpfCnpj) {
        this.cpfCnpj = cpfCnpj;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }
}