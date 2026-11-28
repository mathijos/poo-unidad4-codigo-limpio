package uni1a;

public class Cortometraje extends ContenidoAudiovisual {
    private String director;

    public Cortometraje(String titulo, int duracionEnMinutos, String genero, String director) {
        super(titulo, duracionEnMinutos, genero);
        this.director = director;
    }

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    @Override
    public String obtenerDetalles() {
        return "=== Cortometraje ===\n"
             + formatearDetallesBase() + "\n"
             + "Director: " + director;
    }

    @Override
    public String aLineaCsv() {
        return String.join(";", "CORTOMETRAJE", getTitulo(),
                String.valueOf(getDuracionEnMinutos()), getGenero(), director, "");
    }
}