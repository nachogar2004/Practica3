package edu.comillas.icai.gitt.pat.spring.mvc;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class MvcApplicationTests {

	@Test
	void contextLoads() {
		// Test básico: la aplicación arranca correctamente
	}

	@Test
	void testCarritoService() {
		CarritoService service = new CarritoService();
		ModeloCarrito carrito = new ModeloCarrito(1L, 1L, "Test", 2, 20.0);
		ModeloCarrito creado = service.crear(carrito);
		assert creado.getIdCarrito() != null;
		assert service.obtenerPorId(creado.getIdCarrito()).isPresent();
		assert service.eliminar(creado.getIdCarrito());
		assert service.obtenerPorId(creado.getIdCarrito()).isEmpty();
	}

}
