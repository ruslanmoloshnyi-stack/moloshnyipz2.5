package com.ua.autoparts.service;
import com.ua.autoparts.domain.Review;
import com.ua.autoparts.repository.mongo.ReviewRepository;
import com.ua.autoparts.web.ReviewRequest;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;
import java.time.Instant;
import java.util.List;
@Service
public class ReviewService {
    private final ReviewRepository repository;
    private final PartService parts;
    public ReviewService(ReviewRepository repository, PartService parts) {
        this.repository = repository;
        this.parts = parts;
    }
    public List<Review> findAll(Long partId) {
        parts.findById(partId);
        return repository.findByPartIdOrderByCreatedAtDesc(partId);
    }
    public Review findOne(Long partId, String id) {
        parts.findById(partId);
        return repository.findByIdAndPartId(id, partId).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
    }
    public Review create(Long partId, ReviewRequest r) {
        parts.findById(partId);
        return repository.save(new Review(null, partId, r.author(), r.rating(), r.text(), Instant.now()));
    }
    public Review update(Long partId, String id, ReviewRequest r) {
        Review old = findOne(partId, id);
        return repository.save(new Review(id, partId, r.author(), r.rating(), r.text(), old.createdAt()));
    }
    public void delete(Long partId, String id) {
        repository.delete(findOne(partId, id));
    }
}
