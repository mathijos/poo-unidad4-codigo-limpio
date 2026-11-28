package uni1a;

import persistence.CsvSerializable;

public class Actor implements CsvSerializable {
    private String nombre;
    private int edad;

    public Actor(String nombre, int edad) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del actor no puede estar vacío.");
        }
        if (edad < 0) {
            throw new IllegalArgumentException("La edad del actor no puede ser negativa.");
        }
        this.nombre = nombre.trim();
        this.edad = edad;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    @Override
    public String aLineaCsv() {
        return "ACTOR;" + nombre + ";" + edad;
    }

    @Override
    public String toString() {
        return nombre + " (" + edad + " años)";
    }
}