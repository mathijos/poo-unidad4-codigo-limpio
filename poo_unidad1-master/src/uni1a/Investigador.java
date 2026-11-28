package uni1a;

import persistence.CsvSerializable;

public class Investigador implements CsvSerializable {
    private String nombre;
    private String especialidad;

    public Investigador(String nombre, String especialidad) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del investigador no puede estar vacío.");
        }
        this.nombre = nombre.trim();
        this.especialidad = especialidad != null ? especialidad.trim() : "General";
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecialidad() {
        return especialidad;
    }

    public void setEspecialidad(String especialidad) {
        this.especialidad = especialidad;
    }

    @Override
    public String aLineaCsv() {
        return "INVESTIGADOR;" + nombre + ";" + especialidad;
    }

    @Override
    public String toString() {
        return nombre + " - Especialidad: " + especialidad;
    }
}