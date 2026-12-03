package com.ua.autoparts.web;
import com.ua.autoparts.domain.Part;
import com.ua.autoparts.service.*;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import java.math.BigDecimal;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@WebMvcTest(PartController.class)
class PartControllerTest {
    @Autowired MockMvc mockMvc;
    @MockBean PartService service;
    @Test
    void getPart() throws Exception {
        when(service.findById(1L)).thenReturn(new Part(1L, "Filter", "Mann", "Filters", "A1", BigDecimal.TEN, 2, "Filter"));
        mockMvc.perform(get("/api/parts/1")).andExpect(status().isOk()).andExpect(jsonPath("$.id").value(1));
    }
    @Test
    void notFound() throws Exception {
        when(service.findById(999L)).thenThrow(new PartNotFoundException(999L));
        mockMvc.perform(get("/api/parts/999")).andExpect(status().isNotFound()).andExpect(jsonPath("$.status").value(404));
    }
    @Test
    void badRequest() throws Exception {
        mockMvc.perform(post("/api/parts").contentType("application/json").content("{}"))
                .andExpect(status().isBadRequest()).andExpect(jsonPath("$.details.name").exists());
    }
}
