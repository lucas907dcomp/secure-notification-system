package dev.lucasaragao.securenotificationsystem.repository;

import dev.lucasaragao.securenotificationsystem.domain.Notification;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface NotificationRepository extends MongoRepository<Notification, String> {


    List<Notification> findBySenderUsername(String senderUsername);
}