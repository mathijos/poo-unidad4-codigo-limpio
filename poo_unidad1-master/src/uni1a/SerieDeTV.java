package uni1a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class SerieDeTV extends ContenidoAudiovisual {
    private int cantidadTemporadas;
    private final List<Temporada> temporadas;

    public SerieDeTV(String titulo, int duracionEnMinutos, String genero, int cantidadTemporadas) {
        super(titulo, duracionEnMinutos, genero);
        this.cantidadTemporadas = cantidadTemporadas;
        this.temporadas = new ArrayList<>();
    }

    public int getCantidadTemporadas() {
        return cantidadTemporadas;
    }

    public void setCantidadTemporadas(int cantidadTemporadas) {
        this.cantidadTemporadas = cantidadTemporadas;
    }

    public void agregarTemporada(Temporada temporada) {
        if (temporada != null) {
            temporadas.add(temporada);
        }
    }

    public List<Temporada> getTemporadas() {
        return Collections.unmodifiableList(temporadas);
    }

    @Override
    public String obtenerDetalles() {
        String detalleTemporadas = temporadas.isEmpty()
                ? "Sin detalle de temporadas"
                : temporadas.stream().map(Temporada::toString).collect(Collectors.joining(", "));
        return "=== Serie de TV ===\n"
             + formatearDetallesBase() + "\n"
             + "Total de temporadas: " + cantidadTemporadas + "\n"
             + "Detalle: " + detalleTemporadas;
    }

    @Override
    public String aLineaCsv() {
        String temporadasSerializadas = temporadas.stream()
                .map(t -> t.getNumeroTemporada() + ":" + t.getEpisodios())
                .collect(Collectors.joining("|"));
        return String.join(";", "SERIE", getTitulo(), String.valueOf(getDuracionEnMinutos()),
                getGenero(), String.valueOf(cantidadTemporadas), temporadasSerializadas);
    }
}