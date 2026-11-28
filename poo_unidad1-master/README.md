# Sistema de Contenido Audiovisual — Unidad 4 (Programación Limpia y SOLID)

Proyecto refactorizado en Java aplicando principios de **Código Limpio**, **SOLID**, arquitectura **MVC**, persistencia en archivos **CSV** y **pruebas unitarias**.

## Cambios Realizados
- **Manejo de Archivos (CSV):** Persistencia en `data/contenidos.csv` mediante `RepositorioContenido`, `RepositorioCsvContenido` y `CsvSerializable`, soportando `Pelicula`, `SerieDeTV`, `Documental`, `Cortometraje`, `VideoYoutube` y sus relaciones (`Actor`, `Temporada`, `Investigador`).
- **Código Limpio:** Nombres descriptivos, métodos modulares, validaciones de entrada y eliminación de acoplamiento directo a consola en el modelo.
- **Principios SOLID:** Separación de responsabilidades (SRP), extensibilidad por herencia/interfaces (OCP/ISP), sustitución de subclases (LSP) e inyección de dependencias mediante `RepositorioContenido` (DIP).
- **Patrón MVC:** Organización en modelo (`src/uni1a` y `src/persistence`), vista (`src/view/VistaConsola.java`) y controlador (`src/controller/ControladorContenido.java`), iniciados desde `src/Main.java`.
- **Pruebas Unitarias:** Pruebas en `test/PruebasUnitarias.java` cubriendo casos normales, casos límite y excepciones.

## Estructura del Proyecto
```text
poo_unidad1-master/
├── data/
│   └── contenidos.csv
├── src/
│   ├── controller/
│   │   └── ControladorContenido.java
│   ├── persistence/
│   │   ├── CsvSerializable.java
│   │   ├── RepositorioContenido.java
│   │   └── RepositorioCsvContenido.java
│   ├── uni1a/
│   │   ├── Actor.java
│   │   ├── ContenidoAudiovisual.java
│   │   ├── Cortometraje.java
│   │   ├── Documental.java
│   │   ├── Investigador.java
│   │   ├── Pelicula.java
│   │   ├── SerieDeTV.java
│   │   ├── Temporada.java
│   │   └── VideoYoutube.java
│   ├── view/
│   │   └── VistaConsola.java
│   └── Main.java
├── test/
│   └── PruebasUnitarias.java
├── diagrama_clases.puml
└── README.md
