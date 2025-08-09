package org.example.entities;

import javax.persistence.*;
import javax.validation.constraints.*;
import java.io.Serializable;

@Entity
@Table(name = "fornecedor")
public class Fornecedor implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "FOR_ID")
    private Long forId;

    @NotBlank(message = "Nome é obrigatório")
    @Size(max = 100, message = "Nome deve ter no máximo 100 caracteres")
    @Column(name = "FOR_NOME", nullable = false, length = 100)
    private String nome;

    @NotBlank(message = "CNPJ é obrigatório")
    @Size(max = 20, message = "CNPJ inválido")
    @Column(name = "FOR_CNPJ", nullable = false, unique = true, length = 20)
    private String cnpj;

    @Size(max = 20)
    @Column(name = "FOR_TELEFONE", length = 20)
    private String telefone;

    @Email(message = "E-mail inválido")
    @Size(max = 100)
    @Column(name = "FOR_EMAIL", length = 100)
    private String email;

    @Size(max = 150)
    @Column(name = "FOR_RUA", length = 150)
    private String rua;

    @Column(name = "FOR_NUMERO")
    private Integer numero;

    @Size(max = 100)
    @Column(name = "FOR_BAIRRO", length = 100)
    private String bairro;

    @Size(max = 100)
    @Column(name = "FOR_CIDADE", length = 100)
    private String cidade;

    @Size(max = 2)
    @Column(name = "FOR_ESTADO", length = 2)
    private String estado;

    @Size(max = 10)
    @Column(name = "FOR_CEP", length = 10)
    private String cep;

    @Size(max = 100)
    @Column(name = "FOR_CONTATO_PRINCIPAL", length = 100)
    private String contatoPrincipal;

    @Size(max = 20)
    @Column(name = "FOR_TELEFONE_CONTATO", length = 20)
    private String telefoneContato;

    @Column(name = "FOR_OBSERVACOES", columnDefinition = "TEXT")
    private String observacoes;

    @Column(name = "FOR_STATUS")
    private Boolean status = false;

    @Column(name = "FOR_DESCRICAO")
    private String forDescricao;

    @Size(max = 100)
    @Column(name = "FOR_OUTRA_CIDADE", length = 100)
    private String outraCidade;

    @Size(max = 150)
    @Column(name = "FOR_COMPLEMENTO", length = 150)
    private String complemento;

    public Fornecedor() {
    }

    public Fornecedor(Long forId, String nome, String cnpj,
                      String telefone, String email, String rua, Integer numero,
                      String bairro, String cidade, String estado, String cep,
                      String contatoPrincipal, String telefoneContato, String observacoes,
                      Boolean status, String forDescricao, String outraCidade, String complemento) {
        this.forId = forId;
        this.nome = nome;
        this.cnpj = cnpj;
        this.telefone = telefone;
        this.email = email;
        this.rua = rua;
        this.numero = numero;
        this.bairro = bairro;
        this.cidade = cidade;
        this.estado = estado;
        this.cep = cep;
        this.contatoPrincipal = contatoPrincipal;
        this.telefoneContato = telefoneContato;
        this.observacoes = observacoes;
        this.status = status;
        this.forDescricao = forDescricao;
        this.outraCidade = outraCidade;
        this.complemento = complemento;
    }

    // Getters e Setters
    public Long getForId() {
        return forId;
    }

    public void setForId(Long forId) {
        this.forId = forId;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCnpj() {
        return cnpj;
    }

    public void setCnpj(String cnpj) {
        this.cnpj = cnpj;
    }


    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getContatoPrincipal() {
        return contatoPrincipal;
    }

    public void setContatoPrincipal(String contatoPrincipal) {
        this.contatoPrincipal = contatoPrincipal;
    }

    public String getTelefoneContato() {
        return telefoneContato;
    }

    public void setTelefoneContato(String telefoneContato) {
        this.telefoneContato = telefoneContato;
    }

    public String getObservacoes() {
        return observacoes;
    }

    public void setObservacoes(String observacoes) {
        this.observacoes = observacoes;
    }

    public Boolean getStatus() {
        return status;
    }

    public void setStatus(Boolean status) {
        this.status = status;
    }

    public String getForDescricao() {
        return forDescricao;
    }

    public void setForDescricao(String forDescricao) {
        this.forDescricao = forDescricao;
    }

    public String getOutraCidade() {
        return outraCidade;
    }

    public void setOutraCidade(String outraCidade) {
        this.outraCidade = outraCidade;
    }

    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }
}
