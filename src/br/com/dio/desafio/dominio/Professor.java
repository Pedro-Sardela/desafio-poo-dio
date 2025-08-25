package br.com.dio.desafio.dominio;

import java.util.LinkedHashSet;
import java.util.Set;

public class Professor {
    private String nome;
    private Set<Conteudo> competencias = new LinkedHashSet<>();

    public Professor(String nome) {
        this.nome = nome;
    }

    public void addCompetencias(Set<Conteudo> competencia){
        this.competencias.addAll(competencia);
    }

    public Set<Conteudo> getCompetencias() {
        return competencias;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
