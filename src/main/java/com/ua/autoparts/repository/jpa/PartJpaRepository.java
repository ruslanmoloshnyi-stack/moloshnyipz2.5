package com.ua.autoparts.repository.jpa;
import com.ua.autoparts.domain.Part;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
public interface PartJpaRepository extends JpaRepository<Part, Long> {
    org.springframework.data.domain.Page<Part> findByCategoryIgnoreCase(String category, org.springframework.data.domain.Pageable pageable);
    List<Part> findByCategoryIgnoreCase(String category);
    @Query(value = "SELECT * FROM parts WHERE search_vector @@ plainto_tsquery('simple', :q) ORDER BY ts_rank(search_vector, plainto_tsquery('simple', :q)) DESC, id", nativeQuery = true)
    List<Part> search(@Param("q") String q);
}
