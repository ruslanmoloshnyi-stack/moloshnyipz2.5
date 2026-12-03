package com.ua.autoparts;
import com.ua.autoparts.repository.PartRepository;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.test.web.servlet.MockMvc;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
@org.springframework.context.annotation.Import(TestcontainersConfiguration.class)
@SpringBootTest
@AutoConfigureMockMvc
class PartApiIntegrationTest {
    @Autowired com.ua.autoparts.repository.mongo.ReviewRepository reviews;
    @Autowired MockMvc mockMvc;
    @Autowired PartRepository repository;
    @Autowired ObjectMapper mapper;
    @BeforeEach
    void clearState() { reviews.deleteAll(); repository.deleteAll(); }
    private long givenPart() throws Exception {
        String json = """
                {"name":"Filter","brand":"Mann","category":"Filters","partNumber":"A1","price":100,"stock":2,"description":"Filter"}
                """;
        String result = mockMvc.perform(post("/api/parts").contentType("application/json").content(json))
                .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        return mapper.readTree(result).get("id").asLong();
    }
    @Test
    void search() throws Exception {
        givenPart();
        mockMvc.perform(get("/api/parts/search").param("q", "Filter"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(1));
        mockMvc.perform(get("/api/parts/search").param("q", "Filt"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(0));
    }
    @Test
    void reviewCrud() throws Exception {
        long partId = givenPart();
        String url = "/api/parts/" + partId + "/reviews";
        String body = "{\"author\":\"Ivan\",\"rating\":5,\"text\":\"Good\"}";
        String result = mockMvc.perform(post(url).contentType("application/json").content(body))
                .andExpect(status().isCreated()).andReturn().getResponse().getContentAsString();
        String id = mapper.readTree(result).get("id").asText();
        mockMvc.perform(get(url)).andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(1));
        mockMvc.perform(put(url + "/" + id).contentType("application/json").content(body.replace("Good", "Updated")))
                .andExpect(status().isOk()).andExpect(jsonPath("$.text").value("Updated"));
        mockMvc.perform(delete(url + "/" + id)).andExpect(status().isNoContent());
        mockMvc.perform(get(url + "/" + id)).andExpect(status().isNotFound());
    }
    @Test
    void page() throws Exception {
        givenPart();
        givenPart();
        mockMvc.perform(get("/api/parts/page").param("size", "1").param("sort", "price,desc"))
                .andExpect(status().isOk()).andExpect(jsonPath("$.content.length()").value(1))
                .andExpect(jsonPath("$.totalElements").value(2));
    }
    @Test
    void getAll() throws Exception {
        givenPart();
        givenPart();
        mockMvc.perform(get("/api/parts")).andExpect(status().isOk()).andExpect(jsonPath("$.length()").value(2));
    }
    @Test
    void getOne() throws Exception {
        long id = givenPart();
        mockMvc.perform(get("/api/parts/" + id)).andExpect(status().isOk()).andExpect(jsonPath("$.name").value("Filter"));
    }
    @Test
    void deletePart() throws Exception {
        long id = givenPart();
        mockMvc.perform(delete("/api/parts/" + id)).andExpect(status().isNoContent());
        mockMvc.perform(get("/api/parts/" + id)).andExpect(status().isNotFound()).andExpect(jsonPath("$.status").value(404));
    }
    @Test
    void badRequest() throws Exception {
        mockMvc.perform(post("/api/parts").contentType("application/json").content("{}"))
                .andExpect(status().isBadRequest()).andExpect(jsonPath("$.details.name").exists());
    }
}
