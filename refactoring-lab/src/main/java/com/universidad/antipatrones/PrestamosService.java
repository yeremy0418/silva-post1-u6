package com.universidad.antipatrones;

public interface PrestamosService {
    void prestar(String libroId, String socioId);

    void devolver(String libroId);

    int totalPrestamosActivos();
}
