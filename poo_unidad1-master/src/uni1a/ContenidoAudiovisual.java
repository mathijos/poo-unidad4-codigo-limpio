package uni1a;

import persistence.CsvSerializable;

public abstract class ContenidoAudiovisual implements CsvSerializable {
    private static int contadorId = 1;
    private final int id;
    private String titulo;
    private int duracionEnMinutos;
    private String genero;

    protected ContenidoAudiovisual(String titulo, int duracionEnMinutos, String genero) {
        validarDatosBase(titulo, duracionEnMinutos, genero);
        this.id = contadorId++;
        this.titulo = titulo.trim();
        this.duracionEnMinutos = duracionEnMinutos;
        this.genero = genero.trim();
    }

    private void validarDatosBase(String titulo, int duracionEnMinutos, String genero) {
        if (titulo == null || titulo.isBlank()) {
            throw new IllegalArgumentException("El título no puede estar vacío.");
        }
        if (duracionEnMinutos <= 0) {
            throw new IllegalArgumentException("La duración debe ser mayor a cero.");
        }
        if (genero == null || genero.isBlank()) {
            throw new IllegalArgumentException("El género no puede estar vacío.");
        }
    }

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getDuracionEnMinutos() {
        return duracionEnMinutos;
    }

    public void setDuracionEnMinutos(int duracionEnMinutos) {
        this.duracionEnMinutos = duracionEnMinutos;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public static void reiniciarContador() {
        contadorId = 1;
    }

    protected String formatearDetallesBase() {
        return "ID: " + id + "\n"
             + "Título: " + titulo + "\n"
             + "Duración: " + duracionEnMinutos + " minutos\n"
             + "Género: " + genero;
    }

    public abstract String obtenerDetalles();
}