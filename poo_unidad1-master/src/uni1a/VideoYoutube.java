package uni1a;

public class VideoYoutube extends ContenidoAudiovisual {
    private String canal;

    public VideoYoutube(String titulo, int duracionEnMinutos, String genero, String canal) {
        super(titulo, duracionEnMinutos, genero);
        this.canal = canal;
    }

    public String getCanal() {
        return canal;
    }

    public void setCanal(String canal) {
        this.canal = canal;
    }

    @Override
    public String obtenerDetalles() {
        return "=== Video de YouTube ===\n"
             + formatearDetallesBase() + "\n"
             + "Canal: " + canal;
    }

    @Override
    public String aLineaCsv() {
        return String.join(";", "VIDEO_YOUTUBE", getTitulo(),
                String.valueOf(getDuracionEnMinutos()), getGenero(), canal, "");
    }
}