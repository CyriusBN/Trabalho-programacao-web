package br.edu.fatec.devstart.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

@Entity
@Table(name = "historico_pesquisa")
public class HistoricoPesquisa {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "termo_busca", nullable = false, length = 150)
    private String termoBusca;

    @Column(name = "quantidade_resultados", nullable = false)
    private Integer quantidadeResultados;

    @Column(name = "data_hora", nullable = false)
    private LocalDateTime dataHora;

    public HistoricoPesquisa() {
    }

    public HistoricoPesquisa(String termoBusca, Integer quantidadeResultados, LocalDateTime dataHora) {
        this.termoBusca = termoBusca;
        this.quantidadeResultados = quantidadeResultados;
        this.dataHora = dataHora;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTermoBusca() {
        return termoBusca;
    }

    public void setTermoBusca(String termoBusca) {
        this.termoBusca = termoBusca;
    }

    public Integer getQuantidadeResultados() {
        return quantidadeResultados;
    }

    public void setQuantidadeResultados(Integer quantidadeResultados) {
        this.quantidadeResultados = quantidadeResultados;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }
}