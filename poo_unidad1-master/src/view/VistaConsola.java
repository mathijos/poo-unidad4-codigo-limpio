package view;

import java.util.List;
import java.util.Scanner;
import uni1a.ContenidoAudiovisual;

public class VistaConsola {
    private final Scanner scanner;

    public VistaConsola() {
        this.scanner = new Scanner(System.in);
    }

    public int mostrarMenuPrincipal() {
        System.out.println("\n==========================================");
        System.out.println("   SISTEMA DE CONTENIDO AUDIOVISUAL");
        System.out.println("==========================================");
        System.out.println("1. Listar todos los contenidos");
        System.out.println("2. Agregar Película");
        System.out.println("3. Agregar Serie de TV");
        System.out.println("4. Agregar Documental");
        System.out.println("5. Buscar contenido por título");
        System.out.println("6. Guardar cambios en CSV");
        System.out.println("7. Recargar desde CSV");
        System.out.println("0. Salir");
        System.out.print("Seleccione una opción: ");

        String entrada = scanner.nextLine().trim();
        try {
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public String leerTexto(String etiqueta) {
        System.out.print(etiqueta + ": ");
        return scanner.nextLine().trim();
    }

    public int leerEntero(String etiqueta) {
        while (true) {
            System.out.print(etiqueta + ": ");
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, ingrese un número entero válido.");
            }
        }
    }

    public void mostrarContenidos(List<ContenidoAudiovisual> contenidos) {
        if (contenidos.isEmpty()) {
            System.out.println("No hay contenidos audiovisuales registrados.");
            return;
        }
        System.out.println("\n--- LISTADO DE CONTENIDOS (" + contenidos.size() + ") ---");
        for (ContenidoAudiovisual contenido : contenidos) {
            System.out.println(contenido.obtenerDetalles());
            System.out.println("------------------------------------------");
        }
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }
}