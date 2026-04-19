package com.universidad.antipatrones;

public class GeneradorReportes implements ReportesService {
    private final CatalogoLibrosService catalogo;
    private final RegistroSociosService registro;
    private final PrestamosService prestamos;

    public GeneradorReportes(CatalogoLibrosService catalogo, RegistroSociosService registro, PrestamosService prestamos) {
        this.catalogo = catalogo;
        this.registro = registro;
        this.prestamos = prestamos;
    }

    @Override
    public void imprimirReporteCompleto() {
        System.out.println("=== REPORTE BIBLIOTECA ===");
        System.out.println("Libros registrados : " + catalogo.totalLibros());
        System.out.println("Libros disponibles : " + catalogo.listarDisponibles().size());
        System.out.println("Socios registrados : " + registro.totalSocios());
        System.out.println("Prestamos activos  : " + prestamos.totalPrestamosActivos());
        System.out.println("==========================");
    }
}
