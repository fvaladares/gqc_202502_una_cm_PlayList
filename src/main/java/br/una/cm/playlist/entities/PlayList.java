package br.una.cm.playlist.entities;

import java.util.ArrayList;

public class PlayList {

    private final ArrayList<Musica> musicas;

    public PlayList() {
        this.musicas = new ArrayList<>();
    }

    public void adicionarMusica(Musica musica) {
        this.musicas.add(musica);
    }

    public void removerMusica(String tituloMusica) {
        Musica musica;

        musica = buscarMusicaPorTitulo(tituloMusica);

        if (musica != null) {
            musicas.remove(musica);
            System.out.println("Música " + tituloMusica + " removida da playlist.");
        } else {
            System.out.printf("Música %s não está na playlist.\n", tituloMusica);
        }
    }

    private Musica buscarMusicaPorTitulo(String tituloMusica) {
        if (!this.musicas.isEmpty()) {
            for (Musica musica : musicas) {
                if (musica.getTitulo().equalsIgnoreCase(tituloMusica)) {
                    return musica;
                }
            }
        }
        return null;
    }

    public Musica[] listarMusicas() {
        if (this.musicas.isEmpty()) {
            return null;
        } else {
            return this.musicas.toArray(new Musica[0]);
        }
    }

    public double duracaoTotal() {

        return calcularDuracaoTotal();
    }

    private double calcularDuracaoTotal() {
        double tempoTotal = 0;
        for (Musica musica : musicas) {
            tempoTotal += musica.getDuracao();
        }
        return tempoTotal;
    }
}
