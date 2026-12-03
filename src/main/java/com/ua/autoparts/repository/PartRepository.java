package com.ua.autoparts.repository;
import com.ua.autoparts.domain.Part;
import java.util.*;
public interface PartRepository {
    List<Part> findAll();
    List<Part> findByCategory(String category);
    org.springframework.data.domain.Page<Part> findPageByCategory(String category, org.springframework.data.domain.Pageable pageable);
    List<Part> search(String q);
    org.springframework.data.domain.Page<Part> findPage(org.springframework.data.domain.Pageable pageable);
    Optional<Part> findById(Long id);
    Part save(Part part);
    void deleteById(Long id);
    void deleteAll();
}
