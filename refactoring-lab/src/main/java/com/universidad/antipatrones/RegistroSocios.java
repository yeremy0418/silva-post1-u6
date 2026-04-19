package com.universidad.antipatrones;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RegistroSocios implements RegistroSociosService {
    private final List<Socio> socios = new ArrayList<>();

    @Override
    public void registrar(Socio socio) {
        if (!socio.getEmail().contains("@")) {
            throw new IllegalArgumentException("Email invalido: " + socio.getEmail());
        }
        socios.add(socio);
        System.out.println("Socio registrado: " + socio.getNombre());
    }

    @Override
    public Optional<Socio> buscarPorId(String id) {
        return socios.stream().filter(s -> s.getId().equals(id)).findFirst();
    }

    @Override
    public boolean existe(String id) {
        return buscarPorId(id).isPresent();
    }

    @Override
    public int totalSocios() {
        return socios.size();
    }
}
