package com.ua.autoparts.service;
import com.ua.autoparts.domain.Part;
import com.ua.autoparts.repository.PartRepository;
import com.ua.autoparts.web.PartRequest;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class PartService {
    private final PartRepository repository;
    public PartService(PartRepository repository) { this.repository = repository; }
    public org.springframework.data.domain.Page<Part> findPage(org.springframework.data.domain.Pageable pageable) { return repository.findPage(pageable); }
    public org.springframework.data.domain.Page<Part> findPage(String category, org.springframework.data.domain.Pageable pageable) {
        return category == null ? repository.findPage(pageable) : repository.findPageByCategory(category, pageable);
    }
    public List<Part> search(String q) { return repository.search(q); }
    public List<Part> findAll(String category) {
        return category == null ? repository.findAll() : repository.findByCategory(category);
    }
    public Part findById(Long id) {
        return repository.findById(id).orElseThrow(() -> new PartNotFoundException(id));
    }
    public Part create(PartRequest request) { return repository.save(toPart(null, request)); }
    public Part update(Long id, PartRequest request) {
        findById(id);
        return repository.save(toPart(id, request));
    }
    public void delete(Long id) { findById(id); repository.deleteById(id); }
    private Part toPart(Long id, PartRequest r) {
        return new Part(id, r.name(), r.brand(), r.category(), r.partNumber(),
                r.price(), r.stock(), r.description());
    }
}
