package com.universidad.antipatrones;

import java.util.List;
import java.util.Optional;

/*
 * Analisis del God Object (Paso 3):
 * - Responsabilidad 1: Gestion del catalogo de libros (agregar, buscar, listar)
 * - Responsabilidad 2: Gestion de socios (registrar, validar, buscar)
 * - Responsabilidad 3: Gestion de prestamos (prestar, devolver)
 * - Responsabilidad 4: Generacion de reportes del sistema
 */
public class GestorBiblioteca {
    private final CatalogoLibrosService catalogo;
    private final RegistroSociosService registro;
    private final PrestamosService prestamos;
    private final ReportesService reportes;

    public GestorBiblioteca() {
        this.catalogo = new CatalogoLibros();
        this.registro = new RegistroSocios();
        this.prestamos = new ServicioPrestamos(catalogo, registro);
        this.reportes = new GeneradorReportes(catalogo, registro, prestamos);
    }

    // ---- Responsabilidad 1: Gestion de libros ----
    public void agregarLibro(String id, String titulo, String autor) {
        catalogo.agregar(new Libro(id, titulo, autor));
    }

    public Optional<Libro> buscarLibro(String id) {
        return catalogo.buscarPorId(id);
    }

    public List<Libro> listarLibrosDisponibles() {
        return catalogo.listarDisponibles();
    }

    // ---- Responsabilidad 2: Gestion de socios ----
    public void registrarSocio(String id, String nombre, String email) {
        registro.registrar(new Socio(id, nombre, email));
    }

    public boolean socioExiste(String id) {
        return registro.existe(id);
    }

    // ---- Responsabilidad 3: Gestion de prestamos ----
    public void realizarPrestamo(String libroId, String socioId) {
        prestamos.prestar(libroId, socioId);
    }

    public void devolverLibro(String libroId) {
        prestamos.devolver(libroId);
    }

    // ---- Responsabilidad 4: Reportes ----
    public void imprimirReporteCompleto() {
        reportes.imprimirReporteCompleto();
    }
}
