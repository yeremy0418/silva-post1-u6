package com.universidad.antipatrones;

import java.util.ArrayList;
import java.util.List;

public class ServicioPrestamos implements PrestamosService {
    private final CatalogoLibrosService catalogo;
    private final RegistroSociosService registro;
    private final List<String[]> prestamosActivos = new ArrayList<>();

    public ServicioPrestamos(CatalogoLibrosService catalogo, RegistroSociosService registro) {
        this.catalogo = catalogo;
        this.registro = registro;
    }

    @Override
    public void prestar(String libroId, String socioId) {
        Libro libro = catalogo.buscarPorId(libroId)
                .orElseThrow(() -> new IllegalArgumentException("Libro no encontrado: " + libroId));

        if (!libro.isDisponible()) {
            throw new IllegalStateException("Libro no disponible: " + libro.getTitulo());
        }

        if (!registro.existe(socioId)) {
            throw new IllegalArgumentException("Socio no registrado: " + socioId);
        }

        libro.setDisponible(false);
        prestamosActivos.add(new String[]{libroId, socioId});
        System.out.println("Prestamo realizado: " + libro.getTitulo() + " -> socio " + socioId);
    }

    @Override
    public void devolver(String libroId) {
        catalogo.buscarPorId(libroId).ifPresent(l -> {
            l.setDisponible(true);
            prestamosActivos.removeIf(p -> p[0].equals(libroId));
            System.out.println("Libro devuelto: " + l.getTitulo());
        });
    }

    @Override
    public int totalPrestamosActivos() {
        return prestamosActivos.size();
    }
}
