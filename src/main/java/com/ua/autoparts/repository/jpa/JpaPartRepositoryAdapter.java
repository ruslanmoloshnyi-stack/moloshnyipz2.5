package com.ua.autoparts.repository.jpa;
import com.ua.autoparts.domain.Part;
import com.ua.autoparts.repository.PartRepository;
import org.springframework.stereotype.Repository;
import org.springframework.context.annotation.Profile;
import org.springframework.context.annotation.Primary;
import java.util.*;
@Repository
@Primary
public class JpaPartRepositoryAdapter implements PartRepository {
    private final PartJpaRepository jpa;
    public JpaPartRepositoryAdapter(PartJpaRepository jpa) { this.jpa = jpa; }
    public org.springframework.data.domain.Page<Part> findPage(org.springframework.data.domain.Pageable pageable) { return jpa.findAll(pageable); }
    public List<Part> findByCategory(String category) { return jpa.findByCategoryIgnoreCase(category); }
    public org.springframework.data.domain.Page<Part> findPageByCategory(String category, org.springframework.data.domain.Pageable pageable) { return jpa.findByCategoryIgnoreCase(category, pageable); }
    public List<Part> search(String q) { return jpa.search(q); }
    public List<Part> findAll() { return jpa.findAll(); }
    public Optional<Part> findById(Long id) { return jpa.findById(id); }
    public Part save(Part part) { return jpa.save(part); }
    public void deleteById(Long id) { jpa.deleteById(id); }
    public void deleteAll() { jpa.deleteAll(); }
}
