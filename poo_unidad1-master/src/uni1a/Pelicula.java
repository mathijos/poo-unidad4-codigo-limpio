package uni1a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Pelicula extends ContenidoAudiovisual {
    private String estudio;
    private final List<Actor> actores;

    public Pelicula(String titulo, int duracionEnMinutos, String genero, String estudio) {
        super(titulo, duracionEnMinutos, genero);
        this.estudio = estudio;
        this.actores = new ArrayList<>();
    }

    public String getEstudio() {
        return estudio;
    }

    public void setEstudio(String estudio) {
        this.estudio = estudio;
    }

    public void agregarActor(Actor actor) {
        if (actor != null) {
            actores.add(actor);
        }
    }

    public List<Actor> getActores() {
        return Collections.unmodifiableList(actores);
    }

    @Override
    public String obtenerDetalles() {
        String listaActores = actores.isEmpty()
                ? "Sin actores registrados"
                : actores.stream().map(Actor::toString).collect(Collectors.joining(", "));
        return "=== Película ===\n"
             + formatearDetallesBase() + "\n"
             + "Estudio: " + estudio + "\n"
             + "Actores: " + listaActores;
    }

    @Override
    public String aLineaCsv() {
        String actoresSerializados = actores.stream()
                .map(a -> a.getNombre() + ":" + a.getEdad())
                .collect(Collectors.joining("|"));
        return String.join(";", "PELICULA", getTitulo(), String.valueOf(getDuracionEnMinutos()),
                getGenero(), estudio, actoresSerializados);
    }
}