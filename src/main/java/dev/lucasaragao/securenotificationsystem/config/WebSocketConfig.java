package dev.lucasaragao.securenotificationsystem.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.messaging.simp.config.MessageBrokerRegistry;
import org.springframework.web.socket.config.annotation.EnableWebSocketMessageBroker;
import org.springframework.web.socket.config.annotation.StompEndpointRegistry;
import org.springframework.web.socket.config.annotation.WebSocketMessageBrokerConfigurer;

@Configuration
@EnableWebSocketMessageBroker
public class WebSocketConfig implements WebSocketMessageBrokerConfigurer {

    @Override
    public void configureMessageBroker(MessageBrokerRegistry config) {
        // Habilita um broker simples na memória
        // O cliente (React) vai se inscrever em rotas que começam com "/topic"
        config.enableSimpleBroker("/topic");

        // Prefixo para mensagens que saem do cliente para o servidor (se houver)
        config.setApplicationDestinationPrefixes("/app");
    }

    @Override
    public void registerStompEndpoints(StompEndpointRegistry registry) {
        // Define o endpoint de conexão (Handshake)
        // O React vai conectar em "http://localhost:8080/ws"
        registry.addEndpoint("/ws")
                .setAllowedOriginPatterns("*") // Permite conexão do React (CORS)
                .withSockJS(); // Habilita fallback para navegadores antigos
    }
}