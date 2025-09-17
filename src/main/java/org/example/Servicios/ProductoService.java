package org.example.Servicios;

import org.example.Entidades.Producto;
import org.example.Respositorios.ProductoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProductoService {

    private final ProductoRepository repo;

    public ProductoService(ProductoRepository repo) {
        this.repo = repo;
    }

    public List<Producto> listar()                  { return repo.findAll(); }
    public Producto buscar(Long id)                 { return repo.findById(id).orElse(null); }
    public Producto crearOActualizar(Producto p)    { return repo.save(p); }
    public void eliminar(Long id)                   { repo.deleteById(id); }
}
