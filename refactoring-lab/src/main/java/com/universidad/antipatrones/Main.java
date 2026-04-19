package com.universidad.antipatrones;

public class Main {
    public static void main(String[] args) {
        CatalogoLibrosService catalogo = new CatalogoLibros();
        RegistroSociosService registro = new RegistroSocios();
        PrestamosService prestamos = new ServicioPrestamos(catalogo, registro);
        ReportesService reportes = new GeneradorReportes(catalogo, registro, prestamos);

        catalogo.agregar(new Libro("L01", "Clean Code", "Robert Martin"));
        catalogo.agregar(new Libro("L02", "Design Patterns", "Gang of Four"));
        registro.registrar(new Socio("S01", "Ana Torres", "ana@uni.edu"));
        prestamos.prestar("L01", "S01");
        reportes.imprimirReporteCompleto();
        prestamos.devolver("L01");
        reportes.imprimirReporteCompleto();
    }
}
