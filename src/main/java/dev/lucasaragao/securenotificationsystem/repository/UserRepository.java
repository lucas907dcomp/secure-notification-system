package dev.lucasaragao.securenotificationsystem.repository;

import dev.lucasaragao.securenotificationsystem.domain.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface UserRepository extends MongoRepository<User, String> {
    Optional<User> findByUsername(String username);
}