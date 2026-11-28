package uni1a;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Documental extends ContenidoAudiovisual {
    private String tema;
    private final List<Investigador> investigadores;

    public Documental(String titulo, int duracionEnMinutos, String genero, String tema) {
        super(titulo, duracionEnMinutos, genero);
        this.tema = tema;
        this.investigadores = new ArrayList<>();
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public void agregarInvestigador(Investigador investigador) {
        if (investigador != null) {
            investigadores.add(investigador);
        }
    }

    public List<Investigador> getInvestigadores() {
        return Collections.unmodifiableList(investigadores);
    }

    @Override
    public String obtenerDetalles() {
        String listaInvestigadores = investigadores.isEmpty()
                ? "Sin investigadores registrados"
                : investigadores.stream().map(Investigador::toString).collect(Collectors.joining(", "));
        return "=== Documental ===\n"
             + formatearDetallesBase() + "\n"
             + "Tema: " + tema + "\n"
             + "Investigadores: " + listaInvestigadores;
    }

    @Override
    public String aLineaCsv() {
        String investigadoresSerializados = investigadores.stream()
                .map(i -> i.getNombre() + ":" + i.getEspecialidad())
                .collect(Collectors.joining("|"));
        return String.join(";", "DOCUMENTAL", getTitulo(), String.valueOf(getDuracionEnMinutos()),
                getGenero(), tema, investigadoresSerializados);
    }
}