package dev.lucasaragao.securenotificationsystem.auth;

import dev.lucasaragao.securenotificationsystem.domain.Role;
import dev.lucasaragao.securenotificationsystem.domain.User;
import dev.lucasaragao.securenotificationsystem.repository.UserRepository;
import dev.lucasaragao.securenotificationsystem.security.TokenService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthenticationService {

    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final TokenService tokenService;
    private final AuthenticationManager authenticationManager;

    public AuthenticationResponse register(RegisterRequest request) {
        var user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword())) // 🔒 Criptografa antes de salvar!
                .role(request.getRole() != null ? request.getRole() : Role.ROLE_USER)
                .build();

        repository.save(user);

        var jwtToken = tokenService.generateToken(user);
        return AuthenticationResponse.builder()
                .token(jwtToken)
                .build();
    }

    public AuthenticationResponse authenticate(AuthenticationRequest request) {
        // O Spring Security faz a mágica de validar a senha aqui:
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        // Se chegou aqui, é porque a senha está correta
        var user = repository.findByUsername(request.getUsername())
                .orElseThrow();

        var jwtToken = tokenService.generateToken(user);
        return AuthenticationResponse.builder()
                .token(jwtToken)
                .build();
    }
}