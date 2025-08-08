package org.example.dto;

public class FornecedorDto {

    private Long forId;
    private String forNome;
    private String forCnpj;

    // Endereço
    private String forRua;
    private String forNumero;
    private String forBairro;
    private String forCidade;
    private String forCep;
    private String forEstado;

    // Contato
    private String forCelular;
    private String forEmail;

    public FornecedorDto() {
    }

    public Long getForId() {
        return forId;
    }

    public void setForId(Long forId) {
        this.forId = forId;
    }

    public String getForNome() {
        return forNome;
    }

    public void setForNome(String forNome) {
        this.forNome = forNome;
    }

    public String getForCnpj() {
        return forCnpj;
    }

    public void setForCnpj(String forCnpj) {
        this.forCnpj = forCnpj;
    }

    public String getForRua() {
        return forRua;
    }

    public void setForRua(String forRua) {
        this.forRua = forRua;
    }

    public String getForNumero() {
        return forNumero;
    }

    public void setForNumero(String forNumero) {
        this.forNumero = forNumero;
    }

    public String getForBairro() {
        return forBairro;
    }

    public void setForBairro(String forBairro) {
        this.forBairro = forBairro;
    }

    public String getForCidade() {
        return forCidade;
    }

    public void setForCidade(String forCidade) {
        this.forCidade = forCidade;
    }

    public String getForCep() {
        return forCep;
    }

    public void setForCep(String forCep) {
        this.forCep = forCep;
    }

    public String getForEstado() {
        return forEstado;
    }

    public void setForEstado(String forEstado) {
        this.forEstado = forEstado;
    }

    public String getForCelular() {
        return forCelular;
    }

    public void setForCelular(String forCelular) {
        this.forCelular = forCelular;
    }

    public String getForEmail() {
        return forEmail;
    }

    public void setForEmail(String forEmail) {
        this.forEmail = forEmail;
    }
}