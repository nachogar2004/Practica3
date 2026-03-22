package edu.comillas.icai.gitt.pat.spring.mvc;

import java.util.Locale;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import tools.jackson.databind.ObjectMapper;

@SpringBootTest
@AutoConfigureMockMvc
class ControladorRestTests {

    private final ObjectMapper mapper = new ObjectMapper();

    private static final String JSON_CARRITO = "{" +
            "\"idArticulo\":1," +
            "\"descripcion\":\"Producto Test\"," +
            "\"unidades\":2," +
            "\"precioFinal\":20.0" +
            "}";

    private static final String JSON_LINEA_BASE = "{" +
            "\"idCarrito\":%d," +
            "\"idArticulo\":%d," +
            "\"precioUnitario\":%.2f," +
            "\"numeroUnidades\":%d," +
            "\"costeLineaArticulo\":%.2f" +
            "}";

    @Autowired
    private MockMvc mockMvc;

    // Método auxiliar para no repetir código de creación
    private Long crearCarritoYObtenerId() throws Exception {
        MvcResult result = mockMvc.perform(post("/api/carritos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(JSON_CARRITO))
                .andExpect(status().isCreated())
                .andReturn();
        
        String content = result.getResponse().getContentAsString();
        return mapper.readTree(content).get("idCarrito").asLong();
    }

    @Test
    void testCrearCarrito() throws Exception {
        mockMvc.perform(post("/api/carritos")
                .contentType(MediaType.APPLICATION_JSON)
                .content(JSON_CARRITO))
                .andExpect(status().isCreated());
    }

    @Test
    void testObtenerTodosCarritos() throws Exception {
        mockMvc.perform(get("/api/carritos"))
                .andExpect(status().isOk());
    }

    @Test
    void testActualizarCarrito() throws Exception {
        // Creamos uno primero para asegurar que el ID existe
        Long id = crearCarritoYObtenerId();

        mockMvc.perform(put("/api/carritos/" + id)
                .contentType(MediaType.APPLICATION_JSON)
                .content("{" +
                        "\"idArticulo\":1," +
                        "\"descripcion\":\"Producto Actualizado\"," +
                        "\"unidades\":3," +
                        "\"precioFinal\":30.0" +
                        "}"))
                .andExpect(status().isOk());
    }

    @Test
    void testEliminarCarrito() throws Exception {
        Long id = crearCarritoYObtenerId();

        mockMvc.perform(delete("/api/carritos/" + id))
                .andExpect(status().isNoContent());
    }

    @Test
    void testAgregarLineaCarrito() throws Exception {
        Long idCarrito = crearCarritoYObtenerId();

        // Usamos Locale.US para asegurar que el decimal sea "." y no ","
        String jsonLinea = String.format(Locale.US, JSON_LINEA_BASE, idCarrito, 2, 10.0, 1, 10.0);
        
        mockMvc.perform(post("/api/carritos/" + idCarrito + "/linea")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonLinea))
                .andExpect(status().isCreated());
    }

    @Test
    void testBorrarLineaCarrito() throws Exception {
        Long idCarrito = crearCarritoYObtenerId();

        // Añadimos la línea que vamos a borrar
        String jsonLinea = String.format(Locale.US, JSON_LINEA_BASE, idCarrito, 2, 10.0, 1, 10.0);
        mockMvc.perform(post("/api/carritos/" + idCarrito + "/linea")
                .contentType(MediaType.APPLICATION_JSON)
                .content(jsonLinea));

        // Borramos la línea del artículo 2
        mockMvc.perform(delete("/api/carritos/" + idCarrito + "/linea/2"))
                .andExpect(status().isNoContent());
    }
}