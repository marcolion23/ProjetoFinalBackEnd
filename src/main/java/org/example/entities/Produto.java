package org.example.entities;

import com.fasterxml.jackson.annotation.JsonBackReference;

import javax.persistence.*;
import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Size;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
public class Produto implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "PRO_ID")
    private Long proId;

    @NotBlank(message = "Nome é obrigatório")
    @Size(max = 100, message = "Nome inválido, máximo 100 caracterias")
    @Column(name = "PRO_NOME", nullable = false, length = 100)
    private String proNome;


    @NotBlank(message = "Descrição é obrigatório")
    @Size(max = 500, message = "Descrição inválido, máximo 100 caracterias")
    @Column(name = "PRO_DESCRICAO", length = 500, nullable = false)
    private String proDescricao;

    @NotBlank(message = "Preço de custo é obrigatório")
    @Size(message = "Inválido")
    @Column(name = "PRO_PRECO_CUSTO", precision = 10, scale = 2)
    private BigDecimal proPrecoCusto;

    @NotBlank(message = "Preço de venda é obrigatório")
    @Size(message = "Inválido")
    @Column(name = "PRO_PRECO_VENDA", precision = 10, scale = 2, nullable = false)
    private BigDecimal proPrecoVenda;

    @NotBlank(message = "Quantidade Estoque é obrigatório")
    @Size(message = "Inválido")
    @Column(name = "PRO_QUANTIDADE_ESTOQUE", nullable = false)
    private Integer proQuantidadeEstoque;

    @NotBlank(message = "Categoria é obrigatório")
    @Size(max = 50, message = "Categoria inválida, máximo de 50 caracterias")
    @Column(name = "PRO_CATEGORIA", nullable = false, length = 50)
    private String proCategoria;

    @NotBlank(message = "Código de barras é obrigatório")
    @Size(message = "Inválido")
    @Column(name = "PRO_CODIGO_BARRAS", nullable = false)
    private String proCodigoBarras;

    @NotBlank(message = "Marca é obrigatório")
    @Size(max = 100, message = "Marca inválido, deve ter no máximo 100 caracteres")
    @Column(name = "PRO_MARCA", nullable = false, length = 100)
    private String proMarca;

    @NotBlank(message = "Data de cadastro é obrigatório")
    @Size(max = 10, message = "Data de cadastro inválido, deve ter no máximo 10 caracteres")
    @Column(name = "PRO_DATA_CADASTRO", nullable = false, length = 10)
    private LocalDateTime proDataCadastro;

    @ManyToOne
    @JoinColumn(name = "FOR_ID")
    @JsonBackReference
    private Fornecedor forId;

    // --- Novos campos ---
    @Column(name = "PRO_MARCA_PERSONALIZADA", length = 100)
    private String proMarcaPersonalizada;

    @Transient
    private String proPrecoCustoFormatado;

    @Transient
    private String proPrecoVendaFormatado;


    public Produto(Long proId, String proNome, String proDescricao,
                   BigDecimal proPrecoCusto, BigDecimal proPrecoVenda,
                   Integer proQuantidadeEstoque, String proCategoria, String proCodigoBarras,
                   String proMarca, LocalDateTime proDataCadastro, Fornecedor forId, String proMarcaPersonalizada,
                   String proPrecoCustoFormatado, String proPrecoVendaFormatado) {
        this.proId = proId;
        this.proNome = proNome;
        this.proDescricao = proDescricao;
        this.proPrecoCusto = proPrecoCusto;
        this.proPrecoVenda = proPrecoVenda;
        this.proQuantidadeEstoque = proQuantidadeEstoque;
        this.proCategoria = proCategoria;
        this.proCodigoBarras = proCodigoBarras;
        this.proMarca = proMarca;
        this.proDataCadastro = proDataCadastro;
        this.forId = forId;
        this.proMarcaPersonalizada = proMarcaPersonalizada;
        this.proPrecoCustoFormatado = proPrecoCustoFormatado;
        this.proPrecoVendaFormatado = proPrecoVendaFormatado;
    }

    public Long getProId() {
        return proId;
    }

    public void setProId(Long proId) {
        this.proId = proId;
    }

    public String getProNome() {
        return proNome;
    }

    public void setProNome(String proNome) {
        this.proNome = proNome;
    }

    public String getProDescricao() {
        return proDescricao;
    }

    public void setProDescricao(String proDescricao) {
        this.proDescricao = proDescricao;
    }

    public BigDecimal getProPrecoCusto() {
        return proPrecoCusto;
    }

    public void setProPrecoCusto(BigDecimal proPrecoCusto) {
        this.proPrecoCusto = proPrecoCusto;
    }

    public BigDecimal getProPrecoVenda() {
        return proPrecoVenda;
    }

    public void setProPrecoVenda(BigDecimal proPrecoVenda) {
        this.proPrecoVenda = proPrecoVenda;
    }

    public Integer getProQuantidadeEstoque() {
        return proQuantidadeEstoque;
    }

    public void setProQuantidadeEstoque(Integer proQuantidadeEstoque) {
        this.proQuantidadeEstoque = proQuantidadeEstoque;
    }

    public String getProCategoria() {
        return proCategoria;
    }

    public void setProCategoria(String proCategoria) {
        this.proCategoria = proCategoria;
    }

    public String getProCodigoBarras() {
        return proCodigoBarras;
    }

    public void setProCodigoBarras(String proCodigoBarras) {
        this.proCodigoBarras = proCodigoBarras;
    }

    public String getProMarca() {
        return proMarca;
    }

    public void setProMarca(String proMarca) {
        this.proMarca = proMarca;
    }

    public LocalDateTime getProDataCadastro() {
        return proDataCadastro;
    }

    public void setProDataCadastro(LocalDateTime proDataCadastro) {
        this.proDataCadastro = proDataCadastro;
    }

    public Fornecedor getForId() {
        return forId;
    }

    public void setForId(Fornecedor forId) {
        this.forId = forId;
    }

    public String getProMarcaPersonalizada() {
        return proMarcaPersonalizada;
    }

    public void setProMarcaPersonalizada(String proMarcaPersonalizada) {
        this.proMarcaPersonalizada = proMarcaPersonalizada;
    }

    public String getProPrecoCustoFormatado() {
        return proPrecoCustoFormatado;
    }

    public void setProPrecoCustoFormatado(String proPrecoCustoFormatado) {
        this.proPrecoCustoFormatado = proPrecoCustoFormatado;
    }

    public String getProPrecoVendaFormatado() {
        return proPrecoVendaFormatado;
    }

    public void setProPrecoVendaFormatado(String proPrecoVendaFormatado) {
        this.proPrecoVendaFormatado = proPrecoVendaFormatado;
    }
}