package com.ua.autoparts.repository;
import com.ua.autoparts.domain.Part;
import com.ua.autoparts.repository.jpa.PartJpaRepository;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.data.domain.*;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.*;
import java.math.BigDecimal;
import static org.assertj.core.api.Assertions.assertThat;
@DataJpaTest
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
@Testcontainers
class PartRepositoryDataJpaTest {
    @Container
    @ServiceConnection
    static PostgreSQLContainer<?> db = new PostgreSQLContainer<>("postgres:16-alpine");
    @Autowired PartJpaRepository repository;
    @BeforeEach
    void clear() { repository.deleteAllInBatch(); }
    private Part add(String name, String category, int price, String description) {
        return repository.saveAndFlush(new Part(null, name, "Bosch", category, name, BigDecimal.valueOf(price), 5, description));
    }
    @Test
    void pageAndSort() {
        add("Filter", "Filters", 100, "Oil");
        add("Disc", "Brakes", 300, "Brake");
        add("Pad", "Brakes", 200, "Brake");
        var page = repository.findAll(PageRequest.of(0, 2, Sort.by("price").descending()));
        assertThat(page.getContent()).extracting(Part::name).containsExactly("Disc", "Pad");
        assertThat(page.getTotalElements()).isEqualTo(3);
        assertThat(page.getTotalPages()).isEqualTo(2);
        assertThat(repository.findAll(PageRequest.of(1, 2, Sort.by("price").descending())).getContent()).extracting(Part::name).containsExactly("Filter");
    }
    @Test
    void searchByWord() {
        add("Oil filter", "Filters", 100, "Engine");
        add("Air filter", "Filters", 200, "Air");
        assertThat(repository.search("filter")).hasSize(2);
        assertThat(repository.search("filt")).isEmpty();
        assertThat(repository.search("filter oil")).extracting(Part::name).containsExactly("Oil filter");
    }
    @Test
    void filterByCategory() {
        add("Filter", "Filters", 100, "Oil");
        add("Disc", "Brakes", 300, "Brake");
        assertThat(repository.findByCategoryIgnoreCase("brakes", PageRequest.of(0, 10)).getContent()).extracting(Part::name).containsExactly("Disc");
    }
    @Test
    void searchRank() {
        add("Filter", "Filters", 100, "Engine");
        add("Oil filter", "Filters", 200, "filter filter filter");
        assertThat(repository.search("filter")).extracting(Part::name).containsExactly("Oil filter", "Filter");
    }
    @Test
    void searchAfterUpdate() {
        Part part = add("Filter", "Filters", 100, "Oil");
        repository.saveAndFlush(new Part(part.id(), "Disc", "Bosch", "Brakes", "D1", BigDecimal.TEN, 5, "Brake"));
        assertThat(repository.search("filter")).isEmpty();
        assertThat(repository.search("disc")).hasSize(1);
    }
}
