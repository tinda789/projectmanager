package com.manager.manager.repository;
import com.manager.manager.model.Position;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface PositionRepository extends MongoRepository<Position, String> {
    boolean existsByPositionCode(String positionCode);
}
