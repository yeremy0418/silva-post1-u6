package com.universidad.antipatrones;

import java.util.List;
import java.util.Optional;

public interface CatalogoLibrosService {
    void agregar(Libro libro);

    Optional<Libro> buscarPorId(String id);

    List<Libro> listarDisponibles();

    int totalLibros();
}
