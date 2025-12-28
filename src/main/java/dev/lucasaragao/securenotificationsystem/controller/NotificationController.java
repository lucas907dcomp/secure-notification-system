package dev.lucasaragao.securenotificationsystem.controller;

import dev.lucasaragao.securenotificationsystem.domain.Notification;
import dev.lucasaragao.securenotificationsystem.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final SimpMessagingTemplate messagingTemplate; // O carteiro do WebSocket
    private final NotificationRepository repository;

    @PostMapping("/send")
    public void sendNotification(@RequestBody String message, @AuthenticationPrincipal UserDetails userDetails) {
        // 1. Cria e salva a notificação no Mongo
        Notification notif = Notification.builder()
                .message(message)
                .senderUsername(userDetails.getUsername())
                .timestamp(LocalDateTime.now())
                .build();

        repository.save(notif);

        // 2. Envia para todos inscritos no tópico "/topic/alerts"
        // O React vai estar ouvindo exatamente esse endereço
        messagingTemplate.convertAndSend("/topic/alerts", notif);

        System.out.println("Notificação enviada em tempo real: " + message);
    }
}