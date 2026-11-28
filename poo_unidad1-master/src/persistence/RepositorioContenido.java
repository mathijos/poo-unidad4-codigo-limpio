package persistence;

import java.io.IOException;
import java.util.List;
import uni1a.ContenidoAudiovisual;

public interface RepositorioContenido {
    List<ContenidoAudiovisual> cargarContenidos() throws IOException;
    void guardarContenidos(List<ContenidoAudiovisual> contenidos) throws IOException;
}