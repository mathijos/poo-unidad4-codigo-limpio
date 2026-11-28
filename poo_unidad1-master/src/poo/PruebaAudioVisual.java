package poo;

import uni1a.*;

public class PruebaAudioVisual {
    public static void main(String[] args) {
        System.out.println("--- PRUEBA DE CONTENIDOS AUDIOVISUALES ---");

        ContenidoAudiovisual[] contenidos = new ContenidoAudiovisual[5];
        contenidos[0] = new Pelicula("Avatar", 125, "Accion", "Estudio");
        contenidos[1] = new SerieDeTV("Game of Thrones", 60, "Fantasia", 8);
        contenidos[2] = new Documental("Cosmos", 45, "Science", "Astronomia");
        contenidos[3] = new VideoYoutube("Curso de Java", 15, "Educación", "Programación Fácil");
        contenidos[4] = new Cortometraje("El Sueño", 20, "Drama", "Director");

        for (ContenidoAudiovisual contenido : contenidos) {
            System.out.println(contenido.obtenerDetalles());
        }
    }
}