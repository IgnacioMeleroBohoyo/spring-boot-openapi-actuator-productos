package es.ignacio.productos;
import org.junit.jupiter.api.Test; import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest; import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@SpringBootTest @AutoConfigureMockMvc class ProductoControllerTest {
    @Autowired MockMvc mvc;
    @Test void listaProductosIniciales() throws Exception {
        mvc.perform(get("/api/productos")).andExpect(status().isOk()).andExpect(jsonPath("$[0].nombre").value("Teclado mecánico"));
    }
    @Test void creaYValida() throws Exception {
        mvc.perform(post("/api/productos").contentType(MediaType.APPLICATION_JSON)
            .content("{\"nombre\":\"Monitor 24\\\"\",\"precio\":149.99,\"stock\":5}"))
            .andExpect(status().isCreated()).andExpect(jsonPath("$.id").exists());
        mvc.perform(post("/api/productos").contentType(MediaType.APPLICATION_JSON)
            .content("{\"nombre\":\"\",\"precio\":-1,\"stock\":-2}"))
            .andExpect(status().isBadRequest());
    }
    @Test void openApiYActuatorResponden() throws Exception {
        mvc.perform(get("/v3/api-docs")).andExpect(status().isOk()).andExpect(jsonPath("$.info.title").value("API de productos"));
        mvc.perform(get("/actuator/health")).andExpect(status().isOk()).andExpect(jsonPath("$.status").value("UP"));
        mvc.perform(get("/actuator/info")).andExpect(status().isOk());
    }
}
