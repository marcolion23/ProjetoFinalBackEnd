package org.example.dto;

import org.hibernate.validator.constraints.br.CPF;

import javax.validation.constraints.*;
import java.time.LocalDate;

public class ClienteDto {

    // cliente
    private Long cliId;

    @NotBlank(message = "Nome é obrigatório")
    private String cliNome;

    @CPF(message = "CPF inválido")
    @NotBlank(message = "CPF é obrigatório")
    private String cliCpf;

    @Email(message = "Email inválido")
    private String cliEmail;
    // contato
    @NotBlank(message = "Celular é obrigatório")
    private String cliTelefone;

    @NotNull(message = "Data de nascimento é obrigatória")
    private LocalDate cliDataNascimento;

    // endereço
    @NotBlank(message = "Rua é obrigatória")
    private String cliRua;

    @NotBlank(message = "Número é obrigatório")
    private String cliNumero;

    @NotBlank(message = "Bairro é obrigatório")
    private String cliBairro;

    @NotBlank(message = "Cidade é obrigatória")
    private String cliCidade;



    @NotBlank(message = "Estado é obrigatório")
    private String cliEstado;

    @NotBlank(message = "CEP é obrigatório")
    private String cliCep;



    @NotBlank(message = "Data Cadastro é obrigatorio")
    private String cliDataCadastro;

    public Long getCliId() {
        return cliId;
    }

    public void setCliId(Long cliId) {
        this.cliId = cliId;
    }

    public String getCliNome() {
        return cliNome;
    }

    public void setCliNome(String cliNome) {
        this.cliNome = cliNome;
    }

    public String getCliCpf() {
        return cliCpf;
    }

    public void setCliCpf(String cliCpf) {
        this.cliCpf = cliCpf;
    }

    public LocalDate getCliDataNascimento() {
        return cliDataNascimento;
    }

    public void setCliDataNascimento(LocalDate cliDataNascimento) {
        this.cliDataNascimento = cliDataNascimento;
    }

    public String getCliRua() {
        return cliRua;
    }

    public void setCliRua(String cliRua) {
        this.cliRua = cliRua;
    }

    public String getCliNumero() {
        return cliNumero;
    }

    public void setCliNumero(String cliNumero) {
        this.cliNumero = cliNumero;
    }

    public String getCliBairro() {
        return cliBairro;
    }

    public void setCliBairro(String cliBairro) {
        this.cliBairro = cliBairro;
    }

    public String getCliCidade() {
        return cliCidade;
    }

    public void setCliCidade(String cliCidade) {
        this.cliCidade = cliCidade;
    }

    public String getCliCep() {
        return cliCep;
    }

    public void setCliCep(String cliCep) {
        this.cliCep = cliCep;
    }

    public String getCliEstado() {
        return cliEstado;
    }

    public void setCliEstado(String cliEstado) {
        this.cliEstado = cliEstado;
    }

    public String getCliTelefone() {
        return cliTelefone;
    }

    public void setCliTelefone(String cliTelefone) {
        this.cliTelefone = cliTelefone;
    }

    public String getCliEmail() {
        return cliEmail;
    }

    public void setCliEmail(String cliEmail) {
        this.cliEmail = cliEmail;
    }

    public String getCliDataCadastro() {
        return cliDataCadastro;
    }

    public void setCliDataCadastro(String cliDataCadastro) {
        this.cliDataCadastro = cliDataCadastro;
    }
}
