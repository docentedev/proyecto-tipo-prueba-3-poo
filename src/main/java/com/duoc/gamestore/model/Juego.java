package com.duoc.gamestore.model;

public abstract class Juego {
    private long id;
    private String titulo;
    private double nota;

    @Override
    public String toString() {
        return "Juego{" +
                "id=" + id +
                ", titulo='" + titulo + '\'' +
                ", nota=" + nota +
                '}';
    }

    public Juego(long id, String titulo, double nota) {
        this.id = id;
        this.titulo = titulo;
        this.nota = nota;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public double getNota() {
        return nota;
    }

    public void setNota(double nota) {
        this.nota = nota;
    }
}
