package com.ua.autoparts.repository.mongo;
import com.ua.autoparts.domain.Review;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;
import java.util.Optional;
public interface ReviewRepository extends MongoRepository<Review, String> {
    List<Review> findByPartIdOrderByCreatedAtDesc(Long partId);
    Optional<Review> findByIdAndPartId(String id, Long partId);
}
