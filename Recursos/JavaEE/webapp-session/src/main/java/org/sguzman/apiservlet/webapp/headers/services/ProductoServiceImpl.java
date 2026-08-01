package org.sguzman.apiservlet.webapp.headers.services;

import org.sguzman.apiservlet.webapp.headers.models.Producto;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class ProductoServiceImpl implements ProductoService {
    @Override
    public List<Producto> listar() {
        return Arrays.asList(new Producto(1L, "notebook","computacion", 175000), new Producto(2L, "mesa escritorio", "oficina", 1000000), new Producto(3L,"teclado mecanico","computacion", 25000));
    }

    @Override
    public Optional<Producto> porId(Long id) {
        return Optional.empty();
    }


}
