package uni1a;

import persistence.CsvSerializable;

public class Temporada implements CsvSerializable {
    private int numeroTemporada;
    private int episodios;

    public Temporada(int numeroTemporada, int episodios) {
        if (numeroTemporada <= 0 || episodios <= 0) {
            throw new IllegalArgumentException("El número de temporada y episodios deben ser mayores a cero.");
        }
        this.numeroTemporada = numeroTemporada;
        this.episodios = episodios;
    }

    public int getNumeroTemporada() {
        return numeroTemporada;
    }

    public void setNumeroTemporada(int numeroTemporada) {
        this.numeroTemporada = numeroTemporada;
    }

    public int getEpisodios() {
        return episodios;
    }

    public void setEpisodios(int episodios) {
        this.episodios = episodios;
    }

    @Override
    public String aLineaCsv() {
        return "TEMPORADA;" + numeroTemporada + ";" + episodios;
    }

    @Override
    public String toString() {
        return "Temporada " + numeroTemporada + " (" + episodios + " episodios)";
    }
}