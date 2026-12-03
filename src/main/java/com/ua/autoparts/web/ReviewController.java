package com.ua.autoparts.web;
import com.ua.autoparts.domain.Review;
import com.ua.autoparts.service.ReviewService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/parts/{partId}/reviews")
public class ReviewController {
    private final ReviewService service;
    public ReviewController(ReviewService service) { this.service = service; }
    @GetMapping
    public List<Review> getAll(@PathVariable Long partId) { return service.findAll(partId); }
    @GetMapping("/{id}")
    public Review getOne(@PathVariable Long partId, @PathVariable String id) { return service.findOne(partId, id); }
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Review create(@PathVariable Long partId, @Valid @RequestBody ReviewRequest request) { return service.create(partId, request); }
    @PutMapping("/{id}")
    public Review update(@PathVariable Long partId, @PathVariable String id, @Valid @RequestBody ReviewRequest request) { return service.update(partId, id, request); }
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long partId, @PathVariable String id) { service.delete(partId, id); }
}
