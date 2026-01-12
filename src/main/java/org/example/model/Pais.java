package org.example.model;
import java.util.List;

public class Pais {
    private String nome;
    private String organizacion;
    private List<String> partidos;
    private Object idPresidente; // Referencia (ObjectId ou String)

    public Pais(String nome, String organizacion, List<String> partidos, Object idPresidente) {
        this.nome = nome;
        this.organizacion = organizacion;
        this.partidos = partidos;
        this.idPresidente = idPresidente;
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public String getOrganizacion() { return organizacion; }
    public List<String> getPartidos() { return partidos; }
    public Object getIdPresidente() { return idPresidente; }
}