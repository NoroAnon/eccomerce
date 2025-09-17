package org.example.Controllers;

import jakarta.validation.Valid;
import org.example.Entidades.Producto;
import org.example.Servicios.ProductoService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    private final ProductoService service;

    public ProductoController(ProductoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Producto> listar() {
        return service.listar();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtener(@PathVariable Long id) {
        Producto p = service.buscar(id);
        return (p == null) ? ResponseEntity.notFound().build() : ResponseEntity.ok(p);
    }

    @PostMapping
    public ResponseEntity<Producto> crear(@Valid @RequestBody Producto nuevo) {
        Producto guardado = service.crearOActualizar(nuevo);
        return ResponseEntity.created(URI.create("/api/productos/" + guardado.getId())).body(guardado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Producto> actualizar(@PathVariable Long id, @Valid @RequestBody Producto cambios) {
        Producto existente = service.buscar(id);
        if (existente == null) return ResponseEntity.notFound().build();
        existente.setNombre(cambios.getNombre());
        existente.setPrecio(cambios.getPrecio());
        existente.setStock(cambios.getStock());
        return ResponseEntity.ok(service.crearOActualizar(existente));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Producto existente = service.buscar(id);
        if (existente == null) return ResponseEntity.notFound().build();
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }
}
