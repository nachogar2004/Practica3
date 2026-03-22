package edu.comillas.icai.gitt.pat.spring.mvc;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/carritos")
public class ControladorRest {

    private final CarritoService carritoService;

    public ControladorRest(CarritoService carritoService) {
        this.carritoService = carritoService;
    }

    @GetMapping
    public List<ModeloCarrito> obtenerTodos() {
        return carritoService.obtenerTodos();
    }

    @GetMapping("/{id}")
    public ResponseEntity<ModeloCarrito> obtenerPorId(@PathVariable Long id) {
        return carritoService.obtenerPorId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<ModeloCarrito> crear(@RequestBody ModeloCarrito carrito) {
        ModeloCarrito nuevo = carritoService.crear(carrito);
        return ResponseEntity.status(201).body(nuevo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ModeloCarrito> actualizar(@PathVariable Long id,
                                              @RequestBody ModeloCarrito carrito) {
        return carritoService.actualizar(id, carrito)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (carritoService.eliminar(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping("/{idCarrito}/linea")
    public ResponseEntity<Void> agregarLinea(@PathVariable Long idCarrito, @RequestBody LineaCarrito linea) {
        boolean added = carritoService.agregarLinea(idCarrito, linea);
        if (added) {
            return ResponseEntity.status(201).build();
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{idCarrito}/linea/{idArticulo}")
    public ResponseEntity<Void> borrarLinea(@PathVariable Long idCarrito, @PathVariable Long idArticulo) {
        boolean removed = carritoService.borrarLinea(idCarrito, idArticulo);
        if (removed) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
