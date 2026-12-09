package br.com.senai.reservas.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "categoria")
public class Chamado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "titulo", nullable = false)
    private String titulo;

    @Column(name = "descricao", nullable = false)
    private String descricao;

    @Column(name = "local", nullable = false)
    private String local;

    @Column(name = "prioridade", nullable = false)
    private String prioridade;

    public Long getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getLocal() {
        return local;
    }

    public String getPrioridade() {
        return prioridade;
    }

    public String setTitulo(String titulo) {
        return this.titulo = titulo;
    }

    public String setDescricao(String descricao) {
        return this.descricao = descricao;
    }

    public String setLocal(String local) {
        return this.local = local;
    }

    public String setPrioridade(String prioridade) {
        return this.prioridade = prioridade;
    }
}