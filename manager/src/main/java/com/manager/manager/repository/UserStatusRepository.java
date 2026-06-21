package com.manager.manager.repository;
import com.manager.manager.model.UserStatus;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface UserStatusRepository extends MongoRepository<UserStatus, String> {
    Optional<UserStatus> findByCode(String code);
}
