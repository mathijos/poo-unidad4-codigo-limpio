import controller.ControladorContenido;
import java.nio.file.Path;
import persistence.RepositorioContenido;
import persistence.RepositorioCsvContenido;
import view.VistaConsola;

public class Main {
    public static void main(String[] args) {
        RepositorioContenido repositorio = new RepositorioCsvContenido(Path.of("data", "contenidos.csv"));
        VistaConsola vista = new VistaConsola();
        ControladorContenido controlador = new ControladorContenido(repositorio, vista);
        controlador.iniciar();
    }
}