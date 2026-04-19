package com.universidad.antipatrones;

import java.util.Optional;

public interface RegistroSociosService {
    void registrar(Socio socio);

    Optional<Socio> buscarPorId(String id);

    boolean existe(String id);

    int totalSocios();
}
