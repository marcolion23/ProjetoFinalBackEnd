package org.example.entities;

import org.hibernate.validator.constraints.br.CPF;

import javax.persistence.*;
import javax.validation.constraints.*;
import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cliente")
public class Cliente implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "CLI_ID")
    private Long cliId;

    @OneToMany(mappedBy = "endCliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Endereco> enderecos = new ArrayList<>();

    @OneToMany(mappedBy = "conCliente", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Contato> contatos = new ArrayList<>();

    @NotBlank(message = "Nome é obrigatório")
    @Size(max = 100, message = "Nome deve ter no máximo 100 caracteres")
    @Column(name = "CLI_NOME", nullable = false, length = 100)
    private String cliNome;

    @NotBlank(message = "CPF é obrigatório")
    @CPF(message = "CPF inválido")
    @Column(name = "CLI_CPF", length = 20, nullable = false)
    private String cliCpf;

    @NotNull(message = "Data de nascimento é obrigatória")
    @Column(name = "CLI_DATA_NASCIMENTO", nullable = false)
    private LocalDate cliDataNascimento;

    @NotBlank(message = "Rua é obrigatória")
    @Size(max = 150)
    @Column(name = "CLI_RUA", nullable = false, length = 150)
    private String cliRua;

    @NotBlank(message = "Número é obrigatório")
    @Size(max = 20)
    @Column(name = "CLI_NUMERO", nullable = false, length = 20)
    private String cliNumero;

    @NotBlank(message = "Bairro é obrigatório")
    @Size(max = 100)
    @Column(name = "CLI_BAIRRO", nullable = false, length = 100)
    private String cliBairro;

    @NotBlank(message = "Cidade é obrigatória")
    @Size(max = 100)
    @Column(name = "CLI_CIDADE", nullable = false, length = 100)
    private String cliCidade;

    @NotBlank(message = "CEP é obrigatório")
    @Size(max = 15)
    @Column(name = "CLI_CEP", nullable = false, length = 15)
    private String cliCep;

    @NotBlank(message = "Estado é obrigatório")
    @Size(max = 2)
    @Column(name = "CLI_ESTADO", nullable = false, length = 2)
    private String cliEstado;

    // Contato - no DTO, tem telefone e email
    @NotBlank(message = "Celular é obrigatório")
    @Size(max = 20)
    @Column(name = "CLI_TELEFONE", nullable = false, length = 20)
    private String cliTelefone;

    @Email(message = "Email inválido")
    @Size(max = 100)
    @Column(name = "CLI_EMAIL", length = 100)
    private String cliEmail;

    @NotBlank(message = "Data Cadastro é obrigatória")
    @Column(name = "CLI_DATA_CADASTRO", nullable = false, length = 30)
    private String cliDataCadastro;

    // Construtor com parâmetros usados no fromDTO
    public Cliente(Long cliId, String cliNome, String cliCpf, LocalDate cliDataNascimento) {
        this.cliId = cliId;
        this.cliNome = cliNome;
        this.cliCpf = cliCpf;
        this.cliDataNascimento = cliDataNascimento;
    }


    // === Getters e Setters ===

    public Long getCliId() {
        return cliId;
    }

    public void setCliId(Long cliId) {
        this.cliId = cliId;
    }

    public List<Endereco> getEnderecos() {
        return enderecos;
    }

    public void setEnderecos(List<Endereco> enderecos) {
        this.enderecos = enderecos;
    }

    public List<Contato> getContatos() {
        return contatos;
    }

    public void setContatos(List<Contato> contatos) {
        this.contatos = contatos;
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
