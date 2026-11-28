package persistence;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import uni1a.*;

public class RepositorioCsvContenido implements RepositorioContenido {
    private final Path rutaArchivo;

    public RepositorioCsvContenido(Path rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    @Override
    public List<ContenidoAudiovisual> cargarContenidos() throws IOException {
        List<ContenidoAudiovisual> contenidos = new ArrayList<>();
        if (!Files.exists(rutaArchivo)) {
            return contenidos;
        }

        try (BufferedReader lector = Files.newBufferedReader(rutaArchivo, StandardCharsets.UTF_8)) {
            String linea;
            int numeroLinea = 0;
            while ((linea = lector.readLine()) != null) {
                numeroLinea++;
                if (linea.isBlank() || linea.startsWith("TIPO;")) {
                    continue;
                }
                contenidos.add(parsearLinea(linea, numeroLinea));
            }
        }
        return contenidos;
    }

    @Override
    public void guardarContenidos(List<ContenidoAudiovisual> contenidos) throws IOException {
        if (rutaArchivo.getParent() != null) {
            Files.createDirectories(rutaArchivo.getParent());
        }

        try (BufferedWriter escritor = Files.newBufferedWriter(rutaArchivo, StandardCharsets.UTF_8)) {
            escritor.write("TIPO;TITULO;DURACION;GENERO;ATRIBUTO_EXTRA;RELACIONES");
            escritor.newLine();
            for (ContenidoAudiovisual contenido : contenidos) {
                escritor.write(contenido.aLineaCsv());
                escritor.newLine();
            }
        }
    }

    private ContenidoAudiovisual parsearLinea(String linea, int numeroLinea) {
        String[] columnas = linea.split(";", -1);
        if (columnas.length < 5) {
            throw new IllegalArgumentException("Formato CSV inválido en la línea " + numeroLinea + ": " + linea);
        }

        String tipo = columnas[0].trim().toUpperCase();
        String titulo = columnas[1].trim();
        int duracion = Integer.parseInt(columnas[2].trim());
        String genero = columnas[3].trim();
        String extra = columnas[4].trim();
        String relaciones = columnas.length > 5 ? columnas[5].trim() : "";

        return switch (tipo) {
            case "PELICULA" -> construirPelicula(titulo, duracion, genero, extra, relaciones);
            case "SERIE" -> construirSerie(titulo, duracion, genero, extra, relaciones);
            case "DOCUMENTAL" -> construirDocumental(titulo, duracion, genero, extra, relaciones);
            case "CORTOMETRAJE" -> new Cortometraje(titulo, duracion, genero, extra);
            case "VIDEO_YOUTUBE" -> new VideoYoutube(titulo, duracion, genero, extra);
            default -> throw new IllegalArgumentException("Tipo de contenido desconocido en línea " + numeroLinea + ": " + tipo);
        };
    }

    private Pelicula construirPelicula(String titulo, int duracion, String genero, String estudio, String relaciones) {
        Pelicula pelicula = new Pelicula(titulo, duracion, genero, estudio);
        if (!relaciones.isBlank()) {
            for (String item : relaciones.split("\\|")) {
                String[] datos = item.split(":");
                if (datos.length == 2) {
                    pelicula.agregarActor(new Actor(datos[0], Integer.parseInt(datos[1])));
                }
            }
        }
        return pelicula;
    }

    private SerieDeTV construirSerie(String titulo, int duracion, String genero, String totalTemporadas, String relaciones) {
        SerieDeTV serie = new SerieDeTV(titulo, duracion, genero, Integer.parseInt(totalTemporadas));
        if (!relaciones.isBlank()) {
            for (String item : relaciones.split("\\|")) {
                String[] datos = item.split(":");
                if (datos.length == 2) {
                    serie.agregarTemporada(new Temporada(Integer.parseInt(datos[0]), Integer.parseInt(datos[1])));
                }
            }
        }
        return serie;
    }

    private Documental construirDocumental(String titulo, int duracion, String genero, String tema, String relaciones) {
        Documental documental = new Documental(titulo, duracion, genero, tema);
        if (!relaciones.isBlank()) {
            for (String item : relaciones.split("\\|")) {
                String[] datos = item.split(":");
                if (datos.length == 2) {
                    documental.agregarInvestigador(new Investigador(datos[0], datos[1]));
                }
            }
        }
        return documental;
    }
}