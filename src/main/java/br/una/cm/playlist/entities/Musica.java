package br.una.cm.playlist.entities;

public class Musica {
    private final String titulo;
    private final String artista;
    private final double duracao;

    public Musica(String titulo,
                  String artista,
                  double duracao) {
        this.titulo = titulo;
        this.artista = artista;
        this.duracao = duracao;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getArtista() {
        return artista;
    }

    public double getDuracao() {
        return duracao;
    }

    @Override
    public String toString() {
        return "Musica [" + titulo + " -- " + artista + " -- " + duracao + "minutos.]";
    }
}
