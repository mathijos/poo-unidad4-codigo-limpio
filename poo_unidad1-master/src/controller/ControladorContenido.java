package controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import persistence.RepositorioContenido;
import uni1a.*;
import view.VistaConsola;

public class ControladorContenido {
    private final RepositorioContenido repositorio;
    private final VistaConsola vista;
    private final List<ContenidoAudiovisual> contenidos;

    public ControladorContenido(RepositorioContenido repositorio, VistaConsola vista) {
        this.repositorio = repositorio;
        this.vista = vista;
        this.contenidos = new ArrayList<>();
    }

    public void iniciar() {
        cargarDesdeRepositorio();
        if (contenidos.isEmpty()) {
            inicializarDatosPorDefecto();
        }

        boolean ejecutando = true;
        while (ejecutando) {
            int opcion = vista.mostrarMenuPrincipal();
            switch (opcion) {
                case 1 -> vista.mostrarContenidos(contenidos);
                case 2 -> registrarPelicula();
                case 3 -> registrarSerie();
                case 4 -> registrarDocumental();
                case 5 -> buscarPorTitulo();
                case 6 -> guardarEnRepositorio();
                case 7 -> cargarDesdeRepositorio();
                case 0 -> {
                    guardarEnRepositorio();
                    vista.mostrarMensaje("Saliendo del sistema...");
                    ejecutando = false;
                }
                default -> vista.mostrarMensaje("Opción inválida. Intente nuevamente.");
            }
        }
    }

    public void cargarDesdeRepositorio() {
        try {
            List<ContenidoAudiovisual> cargados = repositorio.cargarContenidos();
            contenidos.clear();
            contenidos.addAll(cargados);
            vista.mostrarMensaje("Se cargaron " + contenidos.size() + " contenidos desde el archivo.");
        } catch (IOException | IllegalArgumentException e) {
            vista.mostrarMensaje("Error al cargar datos: " + e.getMessage());
        }
    }

    public void guardarEnRepositorio() {
        try {
            repositorio.guardarContenidos(contenidos);
            vista.mostrarMensaje("Datos guardados correctamente.");
        } catch (IOException e) {
            vista.mostrarMensaje("Error al guardar datos: " + e.getMessage());
        }
    }

    public void agregarContenido(ContenidoAudiovisual contenido) {
        if (contenido != null) {
            contenidos.add(contenido);
        }
    }

    public List<ContenidoAudiovisual> buscarPorTitulo(String texto) {
        String filtro = texto.toLowerCase();
        return contenidos.stream()
                .filter(c -> c.getTitulo().toLowerCase().contains(filtro))
                .collect(Collectors.toList());
    }

    public List<ContenidoAudiovisual> getContenidos() {
        return List.copyOf(contenidos);
    }

    private void registrarPelicula() {
        try {
            String titulo = vista.leerTexto("Título");
            int duracion = vista.leerEntero("Duración (minutos)");
            String genero = vista.leerTexto("Género");
            String estudio = vista.leerTexto("Estudio");

            Pelicula pelicula = new Pelicula(titulo, duracion, genero, estudio);
            String nombreActor = vista.leerTexto("Nombre del actor principal (Enter para omitir)");
            if (!nombreActor.isBlank()) {
                int edadActor = vista.leerEntero("Edad del actor");
                pelicula.agregarActor(new Actor(nombreActor, edadActor));
            }
            agregarContenido(pelicula);
            vista.mostrarMensaje("Película agregada con éxito.");
        } catch (IllegalArgumentException e) {
            vista.mostrarMensaje("Datos inválidos: " + e.getMessage());
        }
    }

    private void registrarSerie() {
        try {
            String titulo = vista.leerTexto("Título");
            int duracion = vista.leerEntero("Duración promedio por episodio (minutos)");
            String genero = vista.leerTexto("Género");
            int totalTemporadas = vista.leerEntero("Cantidad de temporadas");

            SerieDeTV serie = new SerieDeTV(titulo, duracion, genero, totalTemporadas);
            int episodiosT1 = vista.leerEntero("Episodios de la Temporada 1 (0 para omitir)");
            if (episodiosT1 > 0) {
                serie.agregarTemporada(new Temporada(1, episodiosT1));
            }
            agregarContenido(serie);
            vista.mostrarMensaje("Serie de TV agregada con éxito.");
        } catch (IllegalArgumentException e) {
            vista.mostrarMensaje("Datos inválidos: " + e.getMessage());
        }
    }

    private void registrarDocumental() {
        try {
            String titulo = vista.leerTexto("Título");
            int duracion = vista.leerEntero("Duración (minutos)");
            String genero = vista.leerTexto("Género");
            String tema = vista.leerTexto("Tema");

            Documental documental = new Documental(titulo, duracion, genero, tema);
            String nombreInv = vista.leerTexto("Nombre del investigador (Enter para omitir)");
            if (!nombreInv.isBlank()) {
                String especialidad = vista.leerTexto("Especialidad del investigador");
                documental.agregarInvestigador(new Investigador(nombreInv, especialidad));
            }
            agregarContenido(documental);
            vista.mostrarMensaje("Documental agregado con éxito.");
        } catch (IllegalArgumentException e) {
            vista.mostrarMensaje("Datos inválidos: " + e.getMessage());
        }
    }

    private void buscarPorTitulo() {
        String consulta = vista.leerTexto("Ingrese parte del título a buscar");
        vista.mostrarContenidos(buscarPorTitulo(consulta));
    }

    private void inicializarDatosPorDefecto() {
        Pelicula avatar = new Pelicula("Avatar", 162, "Ciencia Ficción", "20th Century Fox");
        avatar.agregarActor(new Actor("Sam Worthington", 48));

        SerieDeTV got = new SerieDeTV("Game of Thrones", 60, "Fantasía", 8);
        got.agregarTemporada(new Temporada(1, 10));

        Documental cosmos = new Documental("Cosmos", 45, "Ciencia", "Astronomía");
        cosmos.agregarInvestigador(new Investigador("Carl Sagan", "Astrofísica"));

        agregarContenido(avatar);
        agregarContenido(got);
        agregarContenido(cosmos);
    }
}