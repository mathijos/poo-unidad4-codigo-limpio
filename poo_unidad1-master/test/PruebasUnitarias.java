import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import persistence.RepositorioCsvContenido;
import uni1a.*;

public class PruebasUnitarias {

    public static void main(String[] args) throws IOException {
        ContenidoAudiovisual.reiniciarContador();
        probarCreacionYRelaciones();
        probarPersistenciaCsv();
        probarCasosLimiteYExcepciones();
        System.out.println("TODAS LAS PRUEBAS UNITARIAS PASARON CORRECTAMENTE.");
    }

    private static void probarCreacionYRelaciones() {
        Pelicula pelicula = new Pelicula("Inception", 148, "Ciencia Ficción", "Warner Bros");
        pelicula.agregarActor(new Actor("Leonardo DiCaprio", 50));
        assert pelicula.getTitulo().equals("Inception");
        assert pelicula.getActores().size() == 1;
        assert pelicula.obtenerDetalles().contains("Leonardo DiCaprio");

        SerieDeTV serie = new SerieDeTV("Breaking Bad", 50, "Drama", 5);
        serie.agregarTemporada(new Temporada(1, 7));
        assert serie.aLineaCsv().equals("SERIE;Breaking Bad;50;Drama;5;1:7");

        Documental doc = new Documental("Planeta Tierra", 60, "Naturaleza", "Biodiversidad");
        doc.agregarInvestigador(new Investigador("David Attenborough", "Biología"));
        assert doc.getInvestigadores().size() == 1;
        assert doc.obtenerDetalles().contains("David Attenborough");
    }

    private static void probarPersistenciaCsv() throws IOException {
        Path tempDir = Files.createTempDirectory("pruebas_csv_");
        Path archivoCsv = tempDir.resolve("test_contenidos.csv");
        RepositorioCsvContenido repo = new RepositorioCsvContenido(archivoCsv);

        Pelicula pelicula = new Pelicula("Interstellar", 169, "Ciencia Ficción", "Paramount");
        pelicula.agregarActor(new Actor("Matthew McConaughey", 55));
        repo.guardarContenidos(List.of(pelicula));

        List<ContenidoAudiovisual> cargados = repo.cargarContenidos();
        assert cargados.size() == 1;
        assert cargados.get(0) instanceof Pelicula;
        assert cargados.get(0).getTitulo().equals("Interstellar");

        Files.deleteIfExists(archivoCsv);
        Files.deleteIfExists(tempDir);
    }

    private static void probarCasosLimiteYExcepciones() throws IOException {
        Path tempDir = Files.createTempDirectory("pruebas_limites_");
        RepositorioCsvContenido repoVacio = new RepositorioCsvContenido(tempDir.resolve("no_existe.csv"));
        assert repoVacio.cargarContenidos().isEmpty();

        boolean lanzoExcepcionTitulo = false;
        try {
            new Pelicula("", 120, "Acción", "Fox");
        } catch (IllegalArgumentException e) {
            lanzoExcepcionTitulo = true;
        }
        assert lanzoExcepcionTitulo;

        boolean lanzoExcepcionDuracion = false;
        try {
            new Pelicula("Matrix", 0, "Acción", "Warner");
        } catch (IllegalArgumentException e) {
            lanzoExcepcionDuracion = true;
        }
        assert lanzoExcepcionDuracion;

        Files.deleteIfExists(tempDir);
    }
}