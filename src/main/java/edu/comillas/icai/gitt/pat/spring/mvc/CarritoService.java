package edu.comillas.icai.gitt.pat.spring.mvc;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class CarritoService {

    private final Map<Long, ModeloCarrito> carritos = new HashMap<>();
    private final Map<Long, List<LineaCarrito>> lineasCarrito = new HashMap<>();
    private Long contadorId = 1L;

    public List<ModeloCarrito> obtenerTodos() {
        return new ArrayList<>(carritos.values());
    }

    public Optional<ModeloCarrito> obtenerPorId(Long id) {
        return Optional.ofNullable(carritos.get(id));
    }

    public ModeloCarrito crear(ModeloCarrito carrito) {
        carrito.setIdCarrito(contadorId++);
        carritos.put(carrito.getIdCarrito(), carrito);
        lineasCarrito.put(carrito.getIdCarrito(), new ArrayList<>());
        return carrito;
    }

    public Optional<ModeloCarrito> actualizar(Long id, ModeloCarrito carritoActualizado) {
        if (!carritos.containsKey(id)) {
            return Optional.empty();
        }
        carritoActualizado.setIdCarrito(id);
        carritos.put(id, carritoActualizado);
        return Optional.of(carritoActualizado);
    }

    public boolean eliminar(Long id) {
        lineasCarrito.remove(id);
        return carritos.remove(id) != null;
    }

    public boolean agregarLinea(Long idCarrito, LineaCarrito linea) {
        List<LineaCarrito> lineas = lineasCarrito.get(idCarrito);
        if (lineas != null) {
            lineas.add(linea);
            return true;
        }
        return false;
    }

    public boolean borrarLinea(Long idCarrito, Long idArticulo) {
        List<LineaCarrito> lineas = lineasCarrito.get(idCarrito);
        if (lineas != null) {
            return lineas.removeIf(linea -> linea.getIdArticulo().equals(idArticulo));
        }
        return false;
    }
}
